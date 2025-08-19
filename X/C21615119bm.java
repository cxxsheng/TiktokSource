package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.adviewcontroller.IAdViewControllerDelegateService;
import com.ss.android.ugc.aweme.commercialize.service.AdViewControllerDelegateServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.19bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21615119bm implements InterfaceC21615519bq {
    public final InterfaceC21615519bq LIZ;

    @Override // X.InterfaceC21615419bp
    public final void LJFF() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJFF();
    }

    @Override // X.InterfaceC21615319bo
    public final void LJI() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJI();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
    public final void LJIIJ() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIIJ();
    }

    @Override // X.InterfaceC21615419bp
    public final void LJIIJJI() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIIJJI();
    }

    @Override // X.InterfaceC21615419bp
    public final void LJIILL() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIILL();
    }

    @Override // X.InterfaceC21615319bo
    public final void LLLJL() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LLLJL();
    }

    @Override // X.InterfaceC21615219bn
    public final void clear() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.clear();
    }

    @Override // X.InterfaceC21615219bn
    public final boolean hasAdPhone() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.hasAdPhone();
    }

    @Override // X.InterfaceC21615219bn
    public final boolean hasLandPage() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.hasLandPage();
    }

    @Override // X.InterfaceC21615219bn
    public final boolean hasOpenUrl() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.hasOpenUrl();
    }

    @Override // X.InterfaceC21615219bn
    public final boolean isAd() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.isAd();
    }

    @Override // X.InterfaceC21615219bn
    public final boolean isDownloadMode() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.isDownloadMode();
    }

    @Override // X.InterfaceC21615219bn
    public final boolean isRealAuthor() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.isRealAuthor();
    }

    @Override // X.InterfaceC21615419bp
    public final void onEnd() {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.onEnd();
    }

    public C21615119bm() {
        IAdViewControllerDelegateService iAdViewControllerDelegateServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdViewControllerDelegateService.class, false);
        if (serviceFromMap != null) {
            iAdViewControllerDelegateServiceLIZIZ = (IAdViewControllerDelegateService) serviceFromMap;
        } else {
            iAdViewControllerDelegateServiceLIZIZ = AdViewControllerDelegateServiceImpl.LIZIZ();
        }
        if (iAdViewControllerDelegateServiceLIZIZ != null) {
            this.LIZ = iAdViewControllerDelegateServiceLIZIZ.LIZ();
        }
    }

    @Override // X.InterfaceC21615319bo
    public final boolean LIZ(int i) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return false;
        }
        return interfaceC21615519bq.LIZ(i);
    }

    @Override // X.InterfaceC21615219bn
    public final void LIZIZ(IFeedViewHolder iFeedViewHolder) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LIZIZ(iFeedViewHolder);
    }

    @Override // X.InterfaceC21615319bo
    public final void LJIIIZ(String str) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIIIZ(str);
    }

    @Override // X.InterfaceC21615219bn
    public final void LJIILIIL(FragmentActivity fragmentActivity) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIILIIL(fragmentActivity);
    }

    @Override // X.InterfaceC21615219bn
    public final void LIZJ(Context context, Aweme aweme) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LIZJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
    public final void LIZLLL(int i, long j) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LIZLLL(i, j);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
    public final void LJII(int i, int i2) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJII(i, i2);
    }

    @Override // X.InterfaceC21615319bo
    public final void LJIILJJIL(String str, boolean z) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIILJJIL(str, z);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
    public final void LJ(int i, long j, String str) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJ(i, j, str);
    }

    @Override // X.InterfaceC21615219bn
    public final void LJIIIIZZ(Context context, Aweme aweme, String str) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIIIIZZ(context, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.adviewcontroller.BaseListFragmentPanelAdInterface
    public final void LJIIL(String str, int i, long j, Aweme aweme) {
        InterfaceC21615519bq interfaceC21615519bq = this.LIZ;
        if (interfaceC21615519bq == null) {
            return;
        }
        interfaceC21615519bq.LJIIL(str, i, j, aweme);
    }
}
