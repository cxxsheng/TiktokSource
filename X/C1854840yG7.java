package X;

import com.ss.android.ugc.aweme.R;
import kotlin.Pair;

/* renamed from: X.0yG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854840yG7 extends AbstractC1854900yGD {
    public static final C1854840yG7 LIZ = new C1854840yG7();

    @Override // X.InterfaceC1854850yG8
    public final String LIZ() {
        return "actived";
    }

    @Override // X.InterfaceC1854850yG8
    public final String getText() {
        return null;
    }

    @Override // X.InterfaceC1854850yG8
    public final Pair<String, Integer> LIZIZ() {
        String strLJIIIZ;
        C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
        if (uIConfig != null) {
            strLJIIIZ = uIConfig.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        return new Pair<>(strLJIIIZ, Integer.valueOf(R.drawable.im_ic_incentive_name_side_active));
    }

    @Override // X.InterfaceC1854850yG8
    public final Pair<String, Integer> LIZJ() {
        String strLJIILJJIL;
        C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
        if (uIConfig != null) {
            strLJIILJJIL = uIConfig.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        return new Pair<>(strLJIILJJIL, Integer.valueOf(R.drawable.im_ic_incentive_red_packet_active_share_pannel));
    }
}
