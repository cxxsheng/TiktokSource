package X;

import com.bytedance.common.jato.Jato;
import com.ss.android.ugc.aweme.experiment.JatoDisableClassVerifyExperiment;
import com.ss.android.ugc.aweme.experiment.JatoGlobalDisableNonVerifyReset;

/* renamed from: X.0zs7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916840zs7 {
    public static void LIZ() {
        if (((Boolean) JatoDisableClassVerifyExperiment.LIZ.getValue()).booleanValue()) {
            C1917110zsY.LIZ();
            Jato.disableClassVerify();
        }
    }

    public static void LIZIZ() {
        if (((Boolean) JatoGlobalDisableNonVerifyReset.LIZ.getValue()).booleanValue()) {
            C1917110zsY.LIZ();
            Jato.enableClassVerify();
        }
    }
}
