package X;

import Y.ARunnableS38S0101000_23;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0cU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017840cU7 extends AbstractC1017850cU8 implements C0XH9<SearchAwemeFeed>, InterfaceC869940Xxl<AbstractC874350YBq>, InterfaceC1023630cdS, C0Z31 {
    public C1017860cU9 k;
    public InterfaceC1017820cU5 l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC872300Y3t f2808m;
    public final String n;
    public boolean o;
    public int p;
    public SearchResultParam q;
    public C882720YdH r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final C0YWK f2809t;
    public boolean u;

    @Override // X.AbstractC1979207iN
    public final void initPanel() {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.AbstractC1017850cU8
    public final RecyclerView.LayoutManager getLayoutManager() {
        return new WrapGridLayoutManager(getContext(), 2, 0);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            LLIIIL(true);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.r.showLoadMoreLoading();
    }

    @Override // X.AbstractC1017850cU8
    public final RecyclerView LLFZ() {
        if (C882750YdK.LIZIZ.LIZ() != C882750YdK.LIZ.LIZ()) {
            RecyclerView recyclerView = this.f;
            C1315180kDh.LIZIZ(recyclerView, this.b, 2, false);
            return recyclerView;
        }
        return super.LLFZ();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStop() {
        C1332540kfh c1332540kfh;
        super.onStop();
        if (getUserVisibleHint() && (c1332540kfh = this.c) != null) {
            c1332540kfh.LIZIZ();
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        this.e.setVisibility(0);
        this.e.showEmpty();
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        if (isViewValid() && !this.o) {
            this.k.setRefreshing(true);
        }
    }

    @Override // X.AbstractC1017850cU8
    public final InterfaceC1017870cUA LLI() {
        int i;
        C882720YdH c882720YdH = this.r;
        if (c882720YdH != null) {
            return c882720YdH;
        }
        if (this.p == 7) {
            i = 1;
        } else {
            i = 0;
        }
        return new C891390YrG(this, this.n, this.a, this, i, this.p, this.f2808m, this.q, this.f2809t);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        if (this.r.getItemCount() == 0) {
            this.k.setRefreshing(false);
            DmtStatusView dmtStatusView = this.e;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(0);
                this.e.showLoading();
                return;
            }
            return;
        }
        this.k.setRefreshing(true);
    }

    @Override // X.AbstractC1017850cU8
    public final RecyclerView.ItemDecoration LLIFFJFJJ() {
        if (this.p == 9) {
            if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) == 5) {
                return new C1017810cU4(8);
            }
            if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) != 3) {
                return new C1017810cU4(1);
            }
        }
        return new C1017890cUC((int) UIUtils.dip2Px(getContext(), 1.0f));
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
        this.o = z;
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    public final void LLIIIL(boolean z) {
        C882720YdH c882720YdH = this.r;
        if (c882720YdH != null) {
            c882720YdH.getClass();
        }
        C1332540kfh c1332540kfh = this.c;
        if (c1332540kfh != null) {
            c1332540kfh.LIZ(false, z);
        }
    }

    @Override // X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C882720YdH c882720YdH = this.r;
        if (c882720YdH != null) {
            c882720YdH.LLLZIL(z);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.r.showLoadMoreError();
    }

    @Subscribe
    public void onDynamicEvent(C10T4 c10t4) {
        if (c10t4.LIZ == 0) {
            LLIIIL(true);
            return;
        }
        C1332540kfh c1332540kfh = this.c;
        if (c1332540kfh == null) {
            return;
        }
        c1332540kfh.LIZIZ();
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        if (!this.o) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f11540b).show();
        }
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (isViewValid()) {
            this.r.notifyItemRemoved(i);
            if (i != 0) {
                C882720YdH c882720YdH = this.r;
                Boolean bool = Boolean.FALSE;
                c882720YdH.notifyItemChanged(i, bool);
                this.r.notifyItemChanged(i + 1, bool);
                this.r.notifyItemChanged(i + 2, bool);
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        if (!this.u) {
            this.e.setVisibility(0);
            this.e.showError();
        } else {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8 A[Catch: JSONException -> 0x010d, TryCatch #5 {JSONException -> 0x010d, blocks: (B:32:0x0085, B:34:0x00c8, B:35:0x00d5, B:37:0x00db, B:38:0x00ff, B:31:0x0082), top: B:82:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db A[Catch: JSONException -> 0x010d, TryCatch #5 {JSONException -> 0x010d, blocks: (B:32:0x0085, B:34:0x00c8, B:35:0x00d5, B:37:0x00db, B:38:0x00ff, B:31:0x0082), top: B:82:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020b  */
    @Override // X.InterfaceC869940Xxl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(androidx.recyclerview.widget.RecyclerView.ViewHolder r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1017840cU7.LJFF(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // X.AbstractC1017850cU8
    public final void LLII(int i, final C21629419e5 c21629419e5) {
        super.LLII(i, c21629419e5);
        C882720YdH c882720YdH = this.r;
        c882720YdH.getClass();
        TimonTransmit.android_view_View_postDelayed(c882720YdH.L.f, new RunnableC882790YdO(c882720YdH, i, 0, new Consumer<RecyclerView.ViewHolder>() { // from class: X.0YPx
            @Override // androidx.core.util.Consumer
            public final void accept(RecyclerView.ViewHolder viewHolder) {
                RecyclerView.ViewHolder viewHolder2 = viewHolder;
                long jCurrentTimeMillis = System.currentTimeMillis() - c21629419e5.LJFF;
                if (viewHolder2 instanceof C0YBY) {
                    ((C0YBY) viewHolder2).F2(jCurrentTimeMillis);
                }
            }
        }), 0);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<SearchAwemeFeed> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        this.r.LLLLZI(list);
        LLIIIL(true);
        if (z) {
            this.r.resetLoadMoreState();
        } else {
            this.r.LLLLLLLLLL();
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<SearchAwemeFeed> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.e.reset();
        this.e.setVisibility(8);
        this.k.setRefreshing(false);
        this.u = true;
        this.r.setShowFooter(true);
        this.r.setData(list);
        if (z) {
            this.r.resetLoadMoreState();
        } else {
            this.r.LLLLLLLLLL();
        }
        InterfaceC1017820cU5 interfaceC1017820cU5 = this.l;
        if (interfaceC1017820cU5 != null) {
            interfaceC1017820cU5.LJJIIZ();
        }
        LLIIIL(true);
    }

    @Override // X.AbstractC1017850cU8, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.k = new C1017860cU9((DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73));
        this.r = (C882720YdH) this.g;
        C884720YgV c884720YgV = new C884720YgV(SearchLoadMoreRemainsAB.LIZ(UGCMonitor.TYPE_VIDEO), this.f2809t, this.r);
        C884730YgW.LIZ(this.f, c884720YgV);
        C882720YdH c882720YdH = this.r;
        c882720YdH.S = c884720YgV;
        C882800YdP c882800YdP = c882720YdH.T;
        if (c882800YdP != null) {
            c882800YdP.LJIIIZ = c884720YgV;
        }
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<SearchAwemeFeed> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (!z && !this.o) {
            Activity activity = getActivity();
            if (getUserVisibleHint() && MainActivityTabServiceImpl.LJI().isUnderMainTab(activity)) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11226e).show();
                TimonTransmit.android_view_View_post(this.f, new ARunnableS38S0101000_23(this, 1));
            }
        } else {
            this.r.LLLLZ(list);
            if (!this.o && isActive()) {
                TimonTransmit.android_view_View_post(this.f, new ARunnableS38S0101000_23(this, 1));
                LLIIIL(true);
            }
        }
        this.k.setRefreshing(false);
    }

    public C1017840cU7(SearchResultParam searchResultParam, InterfaceC1477705jg interfaceC1477705jg, InterfaceC1017920cUF interfaceC1017920cUF, C0YWK c0ywk, int i, C898210Z5k c898210Z5k) {
        super(interfaceC1477705jg, c0ywk, interfaceC1017920cUF);
        this.s = "";
        this.n = "search_result";
        this.p = i;
        this.f2808m = c898210Z5k;
        this.q = searchResultParam;
        this.f2809t = c0ywk;
    }
}
