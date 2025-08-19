package X;

import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS21S0000100_16;

/* renamed from: X.0QN7, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class C0QN7 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Integer) obj).intValue();
        ((Integer) obj2).intValue();
        long jLongValue = ((Long) obj4).longValue();
        if (iIntValue != 0) {
            if (iIntValue != 3) {
                if (iIntValue != 120) {
                    if (iIntValue == 2147473566) {
                        PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(jLongValue, 5));
                        return null;
                    }
                    return null;
                }
                PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(jLongValue, 6));
                return null;
            }
            PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(jLongValue, 8));
            return null;
        }
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", new ALambdaS21S0000100_16(jLongValue, 7));
        return null;
    }
}
