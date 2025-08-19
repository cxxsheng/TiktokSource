package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kM1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320340kM1 extends AbstractC1319510kKg implements InterfaceC2238708j8<C21629419e5>, InterfaceC1969707gq {
    public C1093670eSQ a;

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        if (fragmentActivity != null) {
            C1093670eSQ c1093670eSQ = new C1093670eSQ("", 1, this);
            this.a = c1093670eSQ;
            c1093670eSQ.LIZIZ(fragmentActivity, hotSpotDetailPageContext.a);
            C1093670eSQ c1093670eSQ2 = this.a;
            if (c1093670eSQ2 != null) {
                c1093670eSQ2.LJFF();
            }
        }
    }
}
