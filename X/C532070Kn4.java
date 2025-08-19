package X;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Kn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532070Kn4 {
    @JvmStatic
    public static final boolean LIZ(Context context, String srcPath, String dstPath, String str) throws FileNotFoundException {
        String strRelease;
        String path;
        Uri uriLJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(dstPath, "dstPath");
        File file = new File(dstPath);
        String DIRECTORY_DCIM = Environment.DIRECTORY_DCIM;
        Intrinsics.checkNotNullExpressionValue(DIRECTORY_DCIM, "DIRECTORY_DCIM");
        if (StringsKt__StringsKt.contains$default((CharSequence) dstPath, (CharSequence) DIRECTORY_DCIM, false, 2, (Object) null)) {
            String DIRECTORY_DCIM2 = Environment.DIRECTORY_DCIM;
            Intrinsics.checkNotNullExpressionValue(DIRECTORY_DCIM2, "DIRECTORY_DCIM");
            strRelease = dstPath.substring(StringsKt__StringsKt.indexOf$default((CharSequence) dstPath, DIRECTORY_DCIM2, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
        } else if (!file.isAbsolute()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Environment.DIRECTORY_DCIM);
            sb.append(File.separator);
            sb.append(dstPath);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Environment.DIRECTORY_DCIM);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("Camera");
            sb2.append(str2);
            sb2.append(file.getName());
            strRelease = StringBuilderCache.release(sb2);
        }
        File file2 = new File(strRelease);
        String name = file2.getName();
        File parentFile = file2.getParentFile();
        if (parentFile == null || (path = parentFile.getPath()) == null) {
            path = "";
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.ui.we.med16", "cdcimuri", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "image", false, 2, null)) {
            uriLJ = BdMediaFileSystem.createImageUri(context, name, str, path);
        } else {
            if (StringsKt__StringsJVMKt.startsWith$default(str, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
                uriLJ = BdMediaFileSystem.LJ(context, name, str, path);
            }
            return false;
        }
        if (uriLJ != null) {
            try {
                OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriLJ);
                if (outputStreamOpenOutputStream != null) {
                    try {
                    } catch (Exception e2) {
                        e = e2;
                    }
                    try {
                        return FileUtils.copyStream(new FileInputStream(new File(srcPath)), outputStreamOpenOutputStream);
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.new3.ui.we.med16", "insint7dcim", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.new3.ui.we.med16", "insint7dcim", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        return false;
    }
}
