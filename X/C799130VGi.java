package X;

import com.ss.android.ugc.aweme.account.experiment.AccountOverseasEmailCodeLoginAbilityExperiment;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

/* renamed from: X.0VGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799130VGi {
    public static volatile C799140VGj LIZ;

    public static boolean LIZIZ() {
        C799140VGj c799140VGj = LIZ;
        if (c799140VGj != null && c799140VGj.LJ() == 1) {
            return true;
        }
        if (LIZ() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        C799140VGj c799140VGj = LIZ;
        if (c799140VGj != null && c799140VGj.LIZLLL() == 1 && ((Boolean) AccountOverseasEmailCodeLoginAbilityExperiment.LIZ.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }
}
