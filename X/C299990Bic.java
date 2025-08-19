package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Bic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299990Bic {
    @JvmStatic
    public static C299980Bib LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C0BS0.class);
        if (c1627510sLSLJFF instanceof C299980Bib) {
            return (C299980Bib) c1627510sLSLJFF;
        }
        return null;
    }

    public static C299410Bhg LIZIZ() {
        InterfaceC300000Bid interfaceC300000BidLIZJ = LIZJ();
        if (interfaceC300000BidLIZJ != null) {
            return interfaceC300000BidLIZJ.LJIJJLI();
        }
        return null;
    }

    public static InterfaceC300000Bid LIZJ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C299980Bib c299980BibLIZ = LIZ();
        if (c299980BibLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c299980BibLIZ.b.LIZ(c299980BibLIZ, C299980Bib.e[0])) != null) {
            return (InterfaceC300000Bid) interfaceC1702506eq.getValue();
        }
        return null;
    }

    public static boolean LIZLLL(boolean z) {
        C299410Bhg c299410BhgLIZIZ = LIZIZ();
        if (c299410BhgLIZIZ != null) {
            boolean z2 = c299410BhgLIZIZ.LIZIZ;
            if (z2 && z) {
                ToastUtil.centerToast(R.string.__res_0x7f119f79);
            }
            return z2;
        }
        return false;
    }
}
