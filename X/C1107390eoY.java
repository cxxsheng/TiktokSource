package X;

import bolts.Task;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107390eoY {
    public static volatile int LIZ;
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Map<String, Integer> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("get_coin_conf", 0), TuplesKt.to("kpro_activity_response", 1), TuplesKt.to("coin_conf_changed", 2), TuplesKt.to("ensure_lottie_resource", 3), TuplesKt.to("show_conditional_judgment", 4), TuplesKt.to("show_success", 5));

    public static void LIZ(final String step, final String enter) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(enter, "enter");
        Integer num = LIZJ.get(step);
        if (num == null || (iIntValue = num.intValue()) != LIZ) {
            return;
        }
        LIZ = iIntValue + 1;
        Task.callInBackground(new Callable() { // from class: X.0eoW
            /* JADX WARN: Can't wrap try/catch for region: R(54:4|(1:6)|7|(1:9)|10|(1:105)(1:14)|15|(1:17)|18|(1:20)|21|(1:104)(1:25)|26|(1:28)|29|(1:31)|32|(1:103)(1:36)|37|(1:39)|40|(1:42)|43|(1:45)(1:102)|46|(1:48)|49|(1:51)|52|(1:54)(1:101)|55|(1:57)|58|(1:60)|61|(1:63)(1:100)|64|(1:66)|67|(1:69)|70|(1:72)(1:99)|73|(1:75)|76|(1:78)|79|(1:81)(1:98)|82|(1:84)(2:86|(1:88)(2:89|(1:91)(2:92|(1:94)(2:95|(1:97)(5:106|123|107|(3:111|(1:117)(1:115)|116)|120)))))|85|123|107|(3:109|111|(4:113|117|116|120)(0))(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:118:0x026a, code lost:
            
                r11 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:119:0x026b, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, "c.s.a.u.cam.coi.ev.CoinShowFunnelEvent", "re", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.ss.android.agilelogger.ALog.i("CoinShowFunnelEvent", "pageInfo: " + r11);
             */
            /* JADX WARN: Removed duplicated region for block: B:111:0x0239 A[Catch: all -> 0x026a, PHI: r11
              0x0239: PHI (r11v5 android.app.Activity) = (r11v4 android.app.Activity), (r11v6 android.app.Activity) binds: [B:108:0x0231, B:110:0x0237] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x026a, blocks: (B:107:0x022b, B:109:0x0233, B:111:0x0239, B:113:0x023d, B:115:0x0241, B:116:0x024c), top: B:123:0x022b }] */
            /* JADX WARN: Removed duplicated region for block: B:117:0x0268  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 713
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1107370eoW.call():java.lang.Object");
            }
        });
    }
}
