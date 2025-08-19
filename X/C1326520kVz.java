package X;

import Y.ACListenerS65S0100000_28;
import Y.AObjectS34S0000000_26;
import Y.AObjectS505S0100000_26;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.collection.UserCollectionNewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.setting.CommonThemeServiceImpl;
import com.ss.android.ugc.aweme.setting.ResetAppThemeSetting;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0kVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1326520kVz extends AbstractC19287710Rc implements C0XH9, InterfaceC1023630cdS, InterfaceC869940Xxl, InterfaceC1017920cUF, InterfaceC632602Sb, InterfaceC1512505pI {
    public static final /* synthetic */ int y = 0;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f3182m;
    public C20800316Kw n;
    public C1326530kW0 o;
    public String p;
    public String q;
    public final boolean r = true;
    public boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3183t = true;
    public DmtStatusView.Builder u;
    public boolean v;
    public boolean w;
    public String x;

    @Override // X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/collection/ProfileCollectionTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileCollectionTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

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

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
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
    public final boolean hasMore() {
        return this.f3183t;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        return UnitUtils.dp2px(124.0d);
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.l;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.v) {
            refreshData();
            this.v = false;
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.n.showLoadMoreLoading();
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C20800316Kw c20800316Kw;
        if (isViewValid() && (c20800316Kw = this.n) != null && c20800316Kw.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1326530kW0 c1326530kW0 = this.o;
        if (c1326530kW0 != null) {
            c1326530kW0.sendRequest(4);
        }
    }

    public final void refreshData() {
        C1326530kW0 c1326530kW0 = this.o;
        if (c1326530kW0 != null) {
            c1326530kW0.sendRequest(1);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (isViewValid()) {
            this.f3182m.setVisibility(0);
            this.f3182m.showEmpty();
            this.l.setVisibility(8);
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (isViewValid()) {
            this.f3182m.setVisibility(0);
            this.f3182m.showLoading();
            this.l.setVisibility(8);
        }
    }

    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            if (!this.s) {
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
            this.f3182m.setVisibility(0);
            this.f3182m.showError(true);
            this.l.setVisibility(8);
            this.s = true;
            return false;
        }
        this.s = false;
        this.f3182m.setVisibility(0);
        this.f3182m.showLoading();
        boolean z = !isLoading();
        if (TextUtils.isEmpty(this.p)) {
            this.p = AccountProxyService.userService().getCurUserId();
        }
        if (!TextUtils.isEmpty(this.p)) {
            refreshData();
        }
        return z;
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    @Subscribe
    public void onMusicCollectEvent(C1335550kkY c1335550kkY) {
        this.v = true;
    }

    @Subscribe
    public void onPoiCollectEvent(C20744015zf c20744015zf) {
        this.v = true;
    }

    @Subscribe
    public void onReadAndCollectNovelCollectEvent(C08T4 c08t4) {
        this.v = true;
    }

    @Subscribe
    public void onUserCollectEvent(C1341480ku7 c1341480ku7) {
        this.v = true;
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.n.showLoadMoreError();
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            C20800316Kw c20800316Kw = this.n;
            c20800316Kw.o = null;
            c20800316Kw.setShowFooter(true);
            this.n.LLLLLJIL(R.string.__res_0x7f116317);
            this.n.LLLLLLLLLL();
        }
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        this.n.notifyItemRemoved(i);
        if (this.n.getBasicItemCount() == 0) {
            this.f3182m.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (isViewValid()) {
            this.f3182m.setVisibility(0);
            this.f3182m.showError();
            this.l.setVisibility(8);
            this.s = true;
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView recyclerView;
        super.setUserVisibleHint(z);
        if (this.v) {
            refreshData();
            this.v = false;
        }
        if (!z && isViewValid() && (recyclerView = this.l) != null && recyclerView.getChildCount() > 0) {
            this.l.scrollToPosition(0);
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
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0kW1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l.scrollToPosition(0);
                this.a.l.requestFocus();
            }
        });
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List list, boolean z) {
        if (isViewValid()) {
            this.n.resetLoadMoreState();
            this.n.LLLLZI(list);
            this.f3182m.setVisibility(8);
            if (this.l.getVisibility() == 8) {
                this.l.setVisibility(0);
            }
            this.f3183t = z;
            handleHasMore(z);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List list, boolean z) throws Throwable {
        if (!isViewValid()) {
            return;
        }
        C20800316Kw c20800316Kw = this.n;
        if (c20800316Kw != null && this.w) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2a46, this.l, false);
            c20800316Kw.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sem)).setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getString(R.string.__res_0x7f116dd9));
            this.n.z = true;
        }
        this.n.resetLoadMoreState();
        this.n.setData(list);
        this.f3183t = z;
        this.f3182m.setVisibility(8);
        if (this.l.getVisibility() == 8) {
            this.l.setVisibility(0);
        }
        handleHasMore(z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        super.onViewCreated(view, bundle);
        if (getView() != null && !TiktokSkinHelper.isNightMode()) {
            getView().setBackgroundResource(R.drawable.__res_0x7f084f67);
        }
        RecyclerView recyclerView = this.l;
        if (recyclerView != null && this.w) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            recyclerView.setPadding(0, 0, 0, C14HE.LJ(activity));
        }
        if (this.c) {
            tryRefreshList();
        }
        if (!this.w) {
            if (getActivity() != null && getActivity().getIntent() != null) {
                Intent intent = getActivity().getIntent();
                if (intent.hasExtra("enter_from")) {
                    stringExtra = intent.getStringExtra("enter_from");
                } else {
                    stringExtra = "h5";
                }
                if (intent.hasExtra("tab_name")) {
                    this.d = intent.getStringExtra("tab_name");
                }
                if (intent.hasExtra("enter_method")) {
                    stringExtra2 = intent.getStringExtra("enter_method");
                } else {
                    stringExtra2 = "click_h5";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (!TextUtils.isEmpty(stringExtra)) {
                    eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra);
                }
                if (!TextUtils.isEmpty(stringExtra2)) {
                    eventMapBuilderNewBuilder.appendParam("enter_method", stringExtra2);
                }
                if (intent.hasExtra("scene_id")) {
                    eventMapBuilderNewBuilder.appendParam("scene_id", intent.getIntExtra("scene_id", 0));
                }
                if (!TextUtils.isEmpty(stringExtra2)) {
                    eventMapBuilderNewBuilder.appendParam("enter_method", stringExtra2);
                }
                if (!TextUtils.isEmpty(this.d)) {
                    eventMapBuilderNewBuilder.appendParam("tab_name", this.d);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_favourite", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.ProfileCollectionTabFragment", "com.ss.android.ugc.aweme.collection.ProfileCollectionTabFragment", "initShowMobData", "()V", "0");
            }
            DmtStatusView.Builder builder = this.u;
            if (builder != null) {
                builder.setEmptyView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2a44, (ViewGroup) null));
                this.f3182m.setBuilder(this.u);
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 c10p5, boolean z, int i) {
        super.vV(c10p5, z, i);
        if (c10p5.LIZ) {
            if (z) {
                this.w = true;
            }
            this.d = c10p5.LIZLLL;
            this.c = c10p5.LJ;
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0kW0, X.1CmQ] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        DmtTextView dmtTextView;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2a45, (ViewGroup) null);
        this.l = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uwm);
        this.f3182m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d7w);
        if (this.u == null) {
            this.u = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Context context = getContext();
            if (((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0gdE
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CallScope callScope = (CallScope) obj;
                    ResetAppThemeSetting resetAppThemeSetting = ResetAppThemeSetting.INSTANCE;
                    Objects.requireNonNull(resetAppThemeSetting);
                    callScope.on(2, new AObjectS505S0100000_26(resetAppThemeSetting, 0));
                    return callScope.onDefault(new AObjectS34S0000000_26(0));
                }
            })).booleanValue()) {
                try {
                    dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.pro185", "cstatev", "java/lang/Exception", ProfileManager.VERSION);
                    ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, CommonThemeServiceImpl.createICommonThemeServicebyMonsterPlugin(false).getMainActivityTheme());
                    dmtTextView = new DmtTextView(new ContextThemeWrapper(contextThemeWrapper, R.style.__res_0x7f120720));
                    context = contextThemeWrapper;
                }
            } else {
                dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView.setText(R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS65S0100000_28(this, 11));
            this.u.setErrorView(dmtTextView);
            this.u.setEmptyView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2a43, (ViewGroup) null));
            this.f3182m.setBuilder(this.u);
        }
        this.p = AccountProxyService.userService().getCurUserId();
        this.q = AccountProxyService.userService().getCurSecUserId();
        if (this.w) {
            this.x = "personal_homepage";
        } else if (getActivity() != null && getActivity().getIntent() != null) {
            Intent intent = getActivity().getIntent();
            if (intent.hasExtra("enter_from")) {
                this.x = intent.getStringExtra("enter_from");
            } else {
                this.x = "h5";
            }
        }
        if (this.r) {
            C20800316Kw c20800316Kw = new C20800316Kw(new C562810LvY(this));
            this.n = c20800316Kw;
            c20800316Kw.A = this.x;
            this.l.setAdapter(c20800316Kw);
            this.l.setOverScrollMode(2);
            this.l.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        ?? r0 = new BaseListPresenter<UserCollectionNewModel>() { // from class: X.0kW0
            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                if (this.mModel != 0 && this.mView != 0) {
                    this.a.l.setVisibility(0);
                    this.a.f3182m.setVisibility(8);
                    this.a.n.setData((List) this.mModel.mData);
                    super.onSuccess();
                }
            }

            @Override // X.C2244551CmQ
            public final boolean sendRequest(Object... objArr) {
                return super.sendRequest(objArr);
            }

            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                this.a.f3182m.setVisibility(0);
                this.a.f3182m.showError();
                this.a.l.setVisibility(8);
                super.onFailed(exc);
            }
        };
        this.o = r0;
        r0.LJJ(this);
        LJJJJL(this);
        bindModel(new UserCollectionNewModel(this.x));
        T t2 = this.o.mModel;
        if (t2 != 0) {
            ((UserCollectionNewModel) t2).b = this;
        }
        return viewInflate;
    }
}
