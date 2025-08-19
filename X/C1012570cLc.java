package X;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondView;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0cLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012570cLc extends RecyclerView.OnScrollListener {
    public final NearbyDiamondView a;
    public final int b;
    public int c;
    public long d;

    public final void LLJJIJIL(List<NearbyDiamondCell> list) {
        NearbyDiamondView nearbyDiamondView = this.a;
        if (nearbyDiamondView != null) {
            boolean z = nearbyDiamondView.getContext() instanceof FragmentActivity;
            if (list != null && list.size() > 0) {
                this.a.setVisibility(0);
                this.a.setData(list);
            } else {
                MainPageExperimentServiceImpl.LJI().LJ();
                this.a.e.clear();
                this.a.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            NearbyDiamondView nearbyDiamondView = this.a;
            if (nearbyDiamondView.g && this.c < this.b) {
                nearbyDiamondView.LIZJ();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        NearbyDiamondView nearbyDiamondView = this.a;
        if (nearbyDiamondView == null || nearbyDiamondView.getVisibility() != 0 || i2 == 0) {
            return;
        }
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        this.c = iComputeVerticalScrollOffset;
        if (this.a.g && iComputeVerticalScrollOffset < this.b) {
            long jNanoTime = System.nanoTime() / 1000000;
            if (jNanoTime - this.d > 300) {
                this.d = jNanoTime;
                this.a.LIZJ();
            }
        }
        if (!this.a.g && this.c > this.b) {
            long jNanoTime2 = System.nanoTime() / 1000000;
            if (jNanoTime2 - this.d > 300) {
                this.d = jNanoTime2;
                NearbyDiamondView nearbyDiamondView2 = this.a;
                nearbyDiamondView2.g = true;
                Iterator<C1012580cLd> it = nearbyDiamondView2.d.iterator();
                while (it.hasNext()) {
                    it.next().E1();
                }
            }
        }
    }

    public C1012570cLc(ViewGroup viewGroup, ViewStub viewStub, InterfaceC1012660cLl interfaceC1012660cLl, RecyclerView recyclerView) throws Resources.NotFoundException {
        NearbyDiamondView nearbyDiamondView = (NearbyDiamondView) viewStub.inflate();
        this.a = nearbyDiamondView;
        int dimensionPixelSize = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
        this.b = dimensionPixelSize;
        if (nearbyDiamondView != null) {
            int statusBarHeight = dimensionPixelSize + StatusBarUtils.getStatusBarHeight(viewGroup.getContext());
            if (MainPageExperimentServiceImpl.LJI().LJFF()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, statusBarHeight, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            }
            ((ViewGroup.MarginLayoutParams) nearbyDiamondView.getLayoutParams()).setMargins(0, UnitUtils.dp2px(2.0d), 0, UnitUtils.dp2px(9.0d));
            nearbyDiamondView.setINearbyClickable(interfaceC1012660cLl);
            C0IED.LIZ(viewGroup.getContext(), 67);
            MainPageExperimentServiceImpl.LJI().LJFF();
        }
    }
}
