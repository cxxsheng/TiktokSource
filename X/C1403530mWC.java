package X;

import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import kotlin.Deprecated;

@Deprecated(message = "just use pageContext replace")
/* renamed from: X.0mWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403530mWC implements C0LZO {
    public InterfaceC1403230mVi LIZ;

    @Override // X.C0LZO
    public final String LLLZZIL() {
        MomentFeedPageParam momentFeedPageParamLJIIJ;
        String enterFrom;
        InterfaceC1403230mVi interfaceC1403230mVi = this.LIZ;
        if (interfaceC1403230mVi == null || (momentFeedPageParamLJIIJ = interfaceC1403230mVi.LJIIJ()) == null || (enterFrom = momentFeedPageParamLJIIJ.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    @Override // X.C0LZO
    public final boolean LLZ() {
        InterfaceC1403230mVi interfaceC1403230mVi = this.LIZ;
        if (interfaceC1403230mVi == null) {
            return false;
        }
        return interfaceC1403230mVi.LJIILJJIL().LIZIZ().LJFF(interfaceC1403230mVi);
    }
}
