package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0j85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273260j85 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        Context context;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        if ("slow_launch".length() != 0 && (context = SAppContext.LIZ.context()) != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            sb.append("/scalpel/probe/");
            sb.append((Object) "slow_launch");
            sb.append("/data");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static File LIZIZ(String parentFile) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(parentFile, "parentFile");
        try {
            File file = new File(parentFile);
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "file.name");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "trace", false, 2, (Object) null) && file2.exists()) {
                        return file2;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.ProbeLocalFileManager", "getProbeTraceFile", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
