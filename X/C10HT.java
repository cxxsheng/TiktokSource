package X;

import Y.ACListenerS75S0100000_38;
import Y.AObjectS175S0100000_38;
import Y.ASListenerS26S0100000_38;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.NestedScrollingChild;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.10HT, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10HT extends AbstractC19287710Rc implements C0XH9, InterfaceC1023630cdS, InterfaceC1017920cUF, C10OS {
    public static final /* synthetic */ int y = 0;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f3891m;
    public BaseAdapter n;
    public String o;
    public String p;
    public String q;
    public boolean r;
    public DmtStatusView.Builder u;
    public BaseListPresenter<AbstractC1023460cdB> v;
    public boolean w;
    public boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3892t = true;
    public int x = -1;

    public abstract void HV();

    public abstract BaseAdapter IV();

    public int JV() {
        return 10;
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void LJIJJ(Aweme aweme) {
    }

    public void PV(DmtStatusView.Builder builder) {
    }

    public Drawable getBackgroundDrawable(Context context) {
        return null;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/BaseCollectListFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseCollectListFragment";
    }

    public abstract void loadMore();

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List list, boolean z) {
    }

    public abstract void refreshData();

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC19280410Oh
    public /* synthetic */ void yf() {
    }

    public CollectionType KV() {
        return CollectionType.UnSupport;
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        tryRefreshList();
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.s;
    }

    @Override // X.InterfaceC1017920cUF
    public boolean hasMore() {
        return this.f3892t;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return LJJI();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.l;
    }

    public void initAdapter() {
        BaseAdapter baseAdapterIV = IV();
        this.n = baseAdapterIV;
        this.l.setAdapter(baseAdapterIV);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.s = true;
        this.u = null;
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.n.showLoadMoreLoading();
    }

    public final void MV() {
        this.f3891m.setVisibility(4);
        this.f3891m.reset(true);
        this.l.setVisibility(0);
    }

    public View createEmptyView() {
        return LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d446d, (ViewGroup) null);
    }

    public void initPresenter() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = new BaseListPresenter<>();
        this.v = baseListPresenter;
        baseListPresenter.LJJ(this);
        this.v.LJJJJL(this);
        HV();
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        BaseAdapter baseAdapter;
        if (isViewValid() && (baseAdapter = this.n) != null && baseAdapter.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        this.f3891m.setVisibility(0);
        this.f3891m.showEmpty();
        this.l.setVisibility(4);
    }

    @Override // X.C0XH9
    public void showLoading() {
        DmtStatusView dmtStatusView;
        if (!isViewValid() || (dmtStatusView = this.f3891m) == null) {
            return;
        }
        if (!this.w || dmtStatusView.isShowingEmpty() || this.f3891m.isShowingError()) {
            this.f3891m.showLoading();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        RecyclerView recyclerView;
        LinearLayoutManager linearLayoutManager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (getUserVisibleHint() && (recyclerView = this.l) != null && (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            for (int i = iFindFirstVisibleItemPosition; i <= iFindLastVisibleItemPosition; i++) {
                if (i >= 0 && i < linearLayoutManager.getItemCount() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.l, i - iFindFirstVisibleItemPosition)) != null && this.l.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (this.l.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) instanceof InterfaceC1031000cpL)) {
                    ((InterfaceC1031000cpL) this.l.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)).K1();
                }
            }
        }
    }

    public boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtStatusView dmtStatusView = this.f3891m;
            if (dmtStatusView != null) {
                dmtStatusView.showError(true);
            }
            this.s = true;
            return false;
        }
        this.s = false;
        this.f3891m.showLoading();
        boolean z = !this.v.isLoading();
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurUserId();
        }
        if (!TextUtils.isEmpty(this.o)) {
            refreshData();
        }
        return z;
    }

    public void NV(String str) {
        this.q = str;
    }

    public void OV(String str) {
        this.p = str;
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.f3891m.showError();
        this.s = true;
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.n.showLoadMoreError();
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        this.n.notifyItemRemoved(i);
        if (this.n.getBasicItemCount() == 0) {
            this.f3891m.showEmpty();
        }
    }

    @Override // X.InterfaceC1017920cUF
    public void handleHasMore(boolean z) {
        NestedScrollingChild nestedScrollingChild = this.l;
        if (nestedScrollingChild != null && (nestedScrollingChild instanceof C10HV)) {
            ((C10HV) nestedScrollingChild).setCanLoadMore(z);
        }
        if (!z) {
            this.n.LLLLLL(null);
            this.n.LLLLLJIL(R.string.__res_0x7f11226e);
            this.n.setShowFooter(true);
            this.n.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.w = getArguments().getBoolean("is_as_profile_sub_tab", false);
            this.r = getArguments().getBoolean("is_my_profile");
            OV(getArguments().getString("uid", ""));
            NV(getArguments().getString("sec_user_id"));
        }
    }

    public void initView(View view) {
        DmtStatusView dmtStatusView;
        ViewGroup.LayoutParams layoutParams;
        this.l = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6f);
        this.f3891m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.l.setOverScrollMode(2);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
        wrapLinearLayoutManager.setOrientation(1);
        this.l.setLayoutManager(wrapLinearLayoutManager);
        this.l.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0Ly8
            public final int a = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                rect.bottom = this.a;
            }
        });
        RecyclerView recyclerView = this.l;
        C1315180kDh.LIZIZ(recyclerView, this, JV(), true);
        this.l = recyclerView;
        if (this.u == null) {
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS75S0100000_38(this, 11));
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            builder.useDefaultLoadingView();
            builder.setEmptyView(createEmptyView());
            builder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
            this.u = builder;
            if (this.w) {
                builder.LJ(R.string.__res_0x7f115413, new ACListenerS75S0100000_38(this, 12));
            }
            PV(this.u);
            this.f3891m.setBuilder(this.u);
        }
        if (this.w && (dmtStatusView = this.f3891m) != null && (layoutParams = dmtStatusView.getLayoutParams()) != null) {
            layoutParams.height = C19270310Kk.LIZIZ.LJIILLIIL(210.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f3891m, layoutParams);
        }
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List list, int i) {
        if (!isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        if (this.n.getBasicItemCount() == 0) {
            this.n.setData(list);
            return;
        }
        this.n.notifyItemInserted(i);
        RecyclerView recyclerView = this.l;
        if (recyclerView == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.10HU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l.scrollToPosition(0);
                this.a.l.requestFocus();
            }
        });
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List list, boolean z) {
        if (isViewValid()) {
            this.n.resetLoadMoreState();
            this.n.LLLLZI(list);
            this.f3891m.setVisibility(4);
            if (this.l.getVisibility() == 4) {
                this.l.setVisibility(0);
            }
            this.f3892t = z;
            handleHasMore(z);
        }
    }

    @Override // X.C0XH9
    public void onRefreshResult(List list, boolean z) {
        if (isViewValid()) {
            this.n.resetLoadMoreState();
            this.n.setData(list);
            this.f3892t = z;
            this.f3891m.setVisibility(4);
            this.f3891m.reset(true);
            if (this.l.getVisibility() == 4) {
                this.l.setVisibility(0);
            }
            handleHasMore(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView(view);
        initAdapter();
        initPresenter();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS26S0100000_38(this, 2));
        }
        if (this.c) {
            tryRefreshList();
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && KV() != CollectionType.UnSupport) {
            ((C783810Ui8) ViewModelProviders.of(parentFragment).get(C783810Ui8.class)).a.observe(getViewLifecycleOwner(), new AObjectS175S0100000_38(this, 27));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d32bf, viewGroup, false);
    }
}
