package X;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HF5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HF5 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ() {
        String[] strArr = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNull(strArr);
        for (String str : strArr) {
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "64", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final long LIZ() {
        Application context = C1223300hpV.LIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / 1048576;
    }

    @JvmStatic
    public static final long LIZIZ() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 2048);
            String line = bufferedReader.readLine();
            Intrinsics.checkNotNull(line);
            Intrinsics.checkNotNullExpressionValue(line.substring(StringsKt__StringsKt.indexOf$default((CharSequence) line, "MemTotal:", 0, false, 6, (Object) null)), "substring(...)");
            bufferedReader.close();
            return Integer.parseInt(new Regex("\\D+").replace(r2, "")) * 1024;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.dev30", "getTotalMemorySize", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }
}
