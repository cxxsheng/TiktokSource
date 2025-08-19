package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.lab.IDouLabService;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853890XUy extends C852090XOa {
    public final IDouLabService q;
    public InterfaceC535510Ksc r;
    public C0XTP s;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        Boolean showDoulabEntrance = C01Z8.LIZIZ.LIZ.getShowDoulabEntrance();
        Intrinsics.checkNotNullExpressionValue(showDoulabEntrance, "getShowDoulabEntrance(...)");
        return showDoulabEntrance.booleanValue();
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C0XTP c0xtp = this.s;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIZ("slide_setting_more_func_dou_lab", c0xtp);
        this.s = null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XTP] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        C853780XUn c853780XUn;
        super.LJJIIZI();
        this.s = new InterfaceC854850XYq() { // from class: X.0XTP
            @Override // X.InterfaceC854850XYq
            public final boolean LJ() {
                return this.LIZ.LJJJLIIL();
            }

            @Override // X.InterfaceC854850XYq
            public final void LIZJ(C0XTT result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0XTQ.LIZ[result.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.LIZ.LJJJLZIJ(true);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LIZ.LJJJLZIJ(false);
            }
        };
        this.r = C19512111Fk.LIZIZ.getIProfileDotManager().LJJIJIIJIL("slide_setting_more_func_dou_lab", ProfileDotBusiness.DOU_LAB, this.s);
        if (this.q.LIZ(true)) {
            c853780XUn = new C853780XUn("point", 0, null, null, null, 62);
        } else {
            c853780XUn = null;
        }
        InterfaceC535510Ksc interfaceC535510Ksc = this.r;
        if (interfaceC535510Ksc != null) {
            interfaceC535510Ksc.LIZLLL(c853780XUn, "", this.q.LIZ(false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C853890XUy(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = C2397761Imx.LIZIZ.getDouLabService();
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.q.LIZJ(activity);
        }
        InterfaceC535510Ksc interfaceC535510Ksc = this.r;
        if (interfaceC535510Ksc != null) {
            interfaceC535510Ksc.LIZLLL(null, "", true);
        }
    }
}
