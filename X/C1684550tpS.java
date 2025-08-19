package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1684550tpS extends LandscapeFragmentBasePresenter {
    public InterfaceC1685090tqK u;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public void LLJJL() {
        super.LLJJL();
        InterfaceC1685090tqK interfaceC1685090tqK = this.u;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public void LLJL() {
        super.LLJL();
        InterfaceC1685090tqK interfaceC1685090tqK = this.u;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        InterfaceC1685090tqK interfaceC1685090tqK = this.u;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.release();
        }
    }

    public final String LLLIILIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LLJZ().p1);
        sb.append("_land");
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC1685090tqK LLLILZ() {
        boolean z;
        IPaymentService iPaymentServiceLJIILJJIL;
        Aweme aweme;
        Aweme aweme2;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme2 = landscapeFeedItem.getAweme()) != null && !C1693080u3D.LJIIJ(aweme2)) {
            z = true;
        } else {
            z = false;
        }
        String aid = null;
        if ((z && !LLLIL(null)) || (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) == null) {
            return null;
        }
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
            aid = aweme.getAid();
        }
        return iPaymentServiceLJIILJJIL.LJI(aid, LLLIILIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1684550tpS(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final boolean LLLIL(Aweme aweme) {
        if (aweme == null) {
            LandscapeFeedItem landscapeFeedItem = this.l;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
        }
        return C1693080u3D.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public void LLLFZ(View view, QModel qModel) {
        boolean z;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        InterfaceC1685090tqK interfaceC1685090tqK;
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        String aid;
        Aweme aweme2;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null && !C1693080u3D.LJIIJ(aweme3)) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL = null;
        if (z && !LLLIL(null)) {
            return;
        }
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            LandscapeFeedItem landscapeFeedItem3 = this.l;
            if (landscapeFeedItem3 != null && (aweme2 = landscapeFeedItem3.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, LLLIILIL());
        } else {
            interfaceC1685090tqKLJI = null;
        }
        this.u = interfaceC1685090tqKLJI;
        if (interfaceC1685090tqKLJI == null && (landscapeFeedItem = this.l) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme);
            if (c1695330u6qLIZLLL != null) {
                IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL2 != null) {
                    C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, LLLIILIL());
                    c1693280u3X.LIZJ = getQContext().context();
                    c1693280u3X.LJ = C778570UZg.LIZIZ.LIZ(aweme, LLJZ().g1, LLJZ().k4, LLJZ().P3, LLJZ().G2, true);
                    interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL2.LJIILIIL(c1693280u3X.LIZ());
                }
                this.u = interfaceC1685090tqKLJIILIIL;
            }
            InterfaceC1685090tqK interfaceC1685090tqK2 = this.u;
            if (interfaceC1685090tqK2 != null) {
                interfaceC1685090tqK2.LJIIJJI();
            }
        }
        if (!this.b || (interfaceC1685090tqK = this.u) == null) {
            return;
        }
        interfaceC1685090tqK.onShow();
    }
}
