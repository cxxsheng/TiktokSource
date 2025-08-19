package X;

import android.content.Context;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LAF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LAF {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(String str) {
        return FileUtils.LIZJ(str);
    }

    @JvmStatic
    public static final long LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return BdFileSystem.LJII(context);
    }

    @JvmStatic
    public static final long LIZIZ(String str) {
        File[] fileArrListFiles;
        long jLIZIZ;
        long j = 0;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti2.fil2", "gdirsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (FileUtils.LJIILL() && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jLIZIZ = file2.length();
                } else if (file2.isDirectory()) {
                    jLIZIZ = LIZIZ(file2.getAbsolutePath());
                }
                j += jLIZIZ;
            }
            return j;
        }
        return 0L;
    }

    @JvmStatic
    public static final boolean LIZLLL(Context context, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNull(packageName);
        return StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) packageName, false, 2, (Object) null);
    }
}
