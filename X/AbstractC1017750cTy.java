package X;

import Y.ARunnableS38S0101000_23;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.NearbyJankOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.panel.CellFeedFragmentPanel_ViewBinding;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0cTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1017750cTy extends AbstractC1017770cU0 implements C0XH9<Aweme>, InterfaceC869940Xxl<AbstractC874350YBq>, InterfaceC1023630cdS, C0Z31, InterfaceC202384140t {
    public FeedSwipeRefreshLayout j;
    public InterfaceC202449143g k;
    public C1018000cUN l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1017820cU5 f2805m;
    public boolean n;
    public final String o;
    public boolean p;
    public int q;
    public C1004220c89 r;
    public boolean s;

    public boolean LLIIIZ() {
        return false;
    }

    public void LLIL() {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    public /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    public final AbstractC1017700cTt LLIIJLIL() {
        AbstractC1017700cTt abstractC1017700cTt = this.f;
        if (abstractC1017700cTt == null) {
            return null;
        }
        return abstractC1017700cTt;
    }

    public void LLIILZL() {
        this.n = false;
        C1332540kfh c1332540kfh = this.c;
        if (c1332540kfh != null) {
            c1332540kfh.LIZIZ();
        }
    }

    @Override // X.AbstractC1017770cU0
    public RecyclerView.LayoutManager getLayoutManager() {
        return new WrapGridLayoutManager(getContext(), 2, 0);
    }

    @Override // X.AbstractC1979207iN
    public final void initPanel() {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.j;
        if (feedSwipeRefreshLayout instanceof FeedSwipeRefreshLayout) {
            feedSwipeRefreshLayout.setRecyclerView(this.e);
        }
    }

    public void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.f.showLoadMoreLoading();
    }

    @Override // X.AbstractC1017770cU0
    public RecyclerView.ItemDecoration LLIFFJFJJ() {
        if (this.q == 9) {
            return new C1017810cU4(1);
        }
        final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.0f);
        return new GridSpacingItemDecoration(iDip2Px) { // from class: X.0cU3
        };
    }

    public Aweme LLIIJI() {
        return this.f.LLLZLL(((LinearLayoutManager) this.e.getLayoutManager()).findFirstCompletelyVisibleItemPosition());
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onStop() {
        super.onStop();
        if (getUserVisibleHint()) {
            this.n = false;
            C1332540kfh c1332540kfh = this.c;
            if (c1332540kfh != null) {
                c1332540kfh.LIZIZ();
            }
        }
    }

    public void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        this.l.setRefreshing(false);
        this.d.setVisibility(0);
        this.d.showEmpty();
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        if (isViewValid() && !this.p) {
            this.l.setRefreshing(true);
        }
    }

    public final void LLIILII() throws JSONException {
        RecyclerView recyclerView;
        if (this.f != null && !this.n && (recyclerView = this.e) != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder childViewHolder = this.e.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i));
                if ((childViewHolder instanceof InterfaceC926540a6r) && (childViewHolder instanceof AbstractC874350YBq)) {
                    LJFF((AbstractC874350YBq) childViewHolder);
                }
            }
        }
    }

    public void handlePageResume() throws JSONException {
        AbstractC874350YBq abstractC874350YBq;
        if (isViewValid()) {
            int childCount = this.e.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder childViewHolder = this.e.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i));
                if ((childViewHolder instanceof InterfaceC926540a6r) && (childViewHolder instanceof AbstractC874350YBq) && (abstractC874350YBq = (AbstractC874350YBq) childViewHolder) != null && !abstractC874350YBq.t2()) {
                    abstractC874350YBq.q2();
                    abstractC874350YBq.u2();
                }
            }
        }
        LLILLIZIL(false);
        LLIILII();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onResume() throws JSONException {
        super.onResume();
        if (!getUserVisibleHint()) {
            return;
        }
        Activity activity = getActivity();
        MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
        if (mainActivityTabServiceLJI.isUnderMainTab(activity) || mainActivityTabServiceLJI.b0(activity)) {
            this.n = false;
            LLIILII();
            LLILLIZIL(true);
        }
    }

    public void showLoading() {
        if (!isViewValid()) {
            return;
        }
        if (this.f.getItemCount() == 0) {
            this.l.setRefreshing(false);
            DmtStatusView dmtStatusView = this.d;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(0);
                this.d.showLoading();
                return;
            }
            return;
        }
        this.l.setRefreshing(true);
    }

    public void LLILL(C1004220c89 c1004220c89) {
        this.r = c1004220c89;
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
        this.p = z;
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    public final void LLILLIZIL(boolean z) {
        C1332540kfh c1332540kfh = this.c;
        if (c1332540kfh != null) {
            c1332540kfh.LIZ(false, z);
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.k = interfaceC202449143g;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.j;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    public void handleHasMore(boolean z) {
        if (z) {
            this.f.resetLoadMoreState();
        } else {
            this.f.LLLLLLLLLL();
        }
    }

    public void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.f.showLoadMoreError();
    }

    @Subscribe
    public void onDynamicEvent(C10T4 c10t4) {
        if (c10t4.LIZ == 0) {
            LLILLIZIL(true);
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
        this.l.setRefreshing(false);
        if (!this.p) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f11540b).show();
        }
    }

    public void onItemDeleted(int i) {
        if (isViewValid()) {
            this.f.notifyItemRemoved(i);
            if (i != 0) {
                AbstractC1017700cTt abstractC1017700cTt = this.f;
                Boolean bool = Boolean.FALSE;
                abstractC1017700cTt.notifyItemChanged(i, bool);
                this.f.notifyItemChanged(i + 1, bool);
                this.f.notifyItemChanged(i + 2, bool);
            }
        }
    }

    public void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.l.setRefreshing(false);
        if (!this.s) {
            this.d.setVisibility(0);
            this.d.showError();
        } else {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC869940Xxl
    /* renamed from: LLILII, reason: merged with bridge method [inline-methods] */
    public void LJFF(AbstractC874350YBq abstractC874350YBq) throws JSONException {
        int i;
        if (abstractC874350YBq != null && isViewValid() && isResumed() && (i = this.q) != 9 && i != 15) {
            this.n = true;
            final Aweme aweme = (Aweme) abstractC874350YBq.a;
            final int adapterPosition = abstractC874350YBq.getAdapterPosition();
            final String strR2 = abstractC874350YBq.r2();
            final String strS2 = abstractC874350YBq.s2();
            final String strLJJIIZ = C16EO.LJJIIZ(this.q, aweme);
            final JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(this.q, aweme);
            if (NearbyJankOptAB.LIZJ) {
                MobClickHelper.getExecutorService().submit(new Runnable() { // from class: X.0cU1
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.a.LLIIZ(aweme, adapterPosition, strR2, strS2, strLJJIIZ, jSONObjectLIZ);
                    }
                });
            } else {
                LLIIZ(aweme, adapterPosition, strR2, strS2, strLJJIIZ, jSONObjectLIZ);
            }
        }
    }

    public AbstractC1017750cTy(InterfaceC1477705jg interfaceC1477705jg, InterfaceC1017920cUF interfaceC1017920cUF) {
        super(interfaceC1477705jg, interfaceC1017920cUF);
        this.n = true;
        this.o = "homepage_fresh";
        this.q = 7;
    }

    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.l.setRefreshing(false);
        this.f.LLLLZI(list);
        LLILLIZIL(true);
        handleHasMore(z);
    }

    @Override // X.AbstractC1017770cU0, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        new CellFeedFragmentPanel_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.j;
        this.l = new C1018000cUN(feedSwipeRefreshLayout);
        InterfaceC202449143g interfaceC202449143g = this.k;
        if (interfaceC202449143g != null && feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    public void onRefreshResult(List<Aweme> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.d.reset();
        this.d.setVisibility(8);
        this.l.setRefreshing(false);
        this.s = true;
        this.f.setShowFooter(true);
        this.f.setData(list);
        handleHasMore(z);
        InterfaceC1017820cU5 interfaceC1017820cU5 = this.f2805m;
        if (interfaceC1017820cU5 != null) {
            interfaceC1017820cU5.LJJIIZ();
        }
        LLILLIZIL(true);
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (!z && !this.p) {
            if (getUserVisibleHint() && getActivity() != null) {
                if (MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity())) {
                    DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11226e).show();
                    TimonTransmit.android_view_View_post(this.e, new ARunnableS38S0101000_23(this, 0));
                }
            }
        } else {
            this.f.LLLLZ(list);
            if (!this.p && isActive()) {
                TimonTransmit.android_view_View_post(this.e, new ARunnableS38S0101000_23(this, 0));
                LLILLIZIL(true);
            }
        }
        this.l.setRefreshing(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02d3 A[Catch: Exception -> 0x030b, TryCatch #2 {Exception -> 0x030b, blocks: (B:102:0x02bd, B:104:0x02d3, B:105:0x02e1, B:106:0x02e9, B:108:0x02ef, B:111:0x0303), top: B:174:0x02bd }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ef A[Catch: Exception -> 0x030b, TryCatch #2 {Exception -> 0x030b, blocks: (B:102:0x02bd, B:104:0x02d3, B:105:0x02e1, B:106:0x02e9, B:108:0x02ef, B:111:0x0303), top: B:174:0x02bd }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e A[Catch: JSONException -> 0x00d3, TryCatch #0 {JSONException -> 0x00d3, blocks: (B:24:0x0075, B:26:0x009e, B:27:0x00a7, B:29:0x00ad, B:30:0x00c9, B:23:0x0072), top: B:170:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad A[Catch: JSONException -> 0x00d3, TryCatch #0 {JSONException -> 0x00d3, blocks: (B:24:0x0075, B:26:0x009e, B:27:0x00a7, B:29:0x00ad, B:30:0x00c9, B:23:0x0072), top: B:170:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r31, int r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, org.json.JSONObject r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1017750cTy.LLIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, int, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }
}
