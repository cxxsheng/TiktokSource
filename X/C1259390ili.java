package X;

import com.ss.android.ugc.aweme.app.util.EnableSplashInRheaSetting;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ili, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259390ili {
    public static String LIZ = "disabled";

    public static boolean LIZ() {
        if (StringsKt__StringsJVMKt.equals("startupTest", LIZ, true) || StringsKt__StringsJVMKt.equals("MTraceStartupDiff", LIZ, true) || StringsKt__StringsJVMKt.equals("MTraceStartup", LIZ, true) || StringsKt__StringsJVMKt.equals("manuallyATrace", LIZ, true) || StringsKt__StringsJVMKt.equals("atrace", LIZ, true) || StringsKt__StringsJVMKt.equals("dominoMode", LIZ, true)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (StringsKt__StringsJVMKt.equals("startupTest", LIZ, true) || StringsKt__StringsJVMKt.equals("MTraceStartupDiff", LIZ, true) || StringsKt__StringsJVMKt.equals("manuallyMTrace", LIZ, true) || StringsKt__StringsJVMKt.equals("MTraceStartup", LIZ, true) || StringsKt__StringsJVMKt.equals("systrace", LIZ, true) || StringsKt__StringsJVMKt.equals("manuallyATrace", LIZ, true) || StringsKt__StringsJVMKt.equals("atrace", LIZ, true) || StringsKt__StringsJVMKt.equals("dominoMode", LIZ, true)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if ((StringsKt__StringsJVMKt.equals("startupTest", LIZ, true) || StringsKt__StringsJVMKt.equals("MTraceStartupDiff", LIZ, true) || StringsKt__StringsJVMKt.equals("manuallyMTrace", LIZ, true) || StringsKt__StringsJVMKt.equals("MTraceStartup", LIZ, true) || StringsKt__StringsJVMKt.equals("systrace", LIZ, true) || StringsKt__StringsJVMKt.equals("manuallyATrace", LIZ, true) || StringsKt__StringsJVMKt.equals("atrace", LIZ, true) || StringsKt__StringsJVMKt.equals("dominoMode", LIZ, true)) && !((Boolean) EnableSplashInRheaSetting.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
