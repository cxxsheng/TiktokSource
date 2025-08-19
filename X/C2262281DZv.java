package X;

import X.C2261551DXa;
import X.C2262281DZv;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS1S1000100_10;
import Y.ASListenerS34S0100000_48;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.privatedomain.PoiVisitStoreTabFragmentV2$initListView$1;
import com.ss.android.ugc.aweme.privatedomain.model.PoiVisitStoreAwemeListModel;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentImpl;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1DZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262281DZv extends AbstractC19287710Rc implements InterfaceC1017920cUF, InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC1334200kiN, InterfaceC1477705jg, InterfaceC2262801Dal, C10S6 {
    public String A;
    public String B;
    public String C;
    public int D;
    public RecyclerView E;
    public InterfaceC19288210Rh F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public PoiVisitStoreTabFragmentV2$initListView$1 f4736J;
    public boolean K;
    public DmtStatusView o;
    public DmtStatusView.Builder p;
    public boolean q;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final int f4738t;
    public final Set<String> u;
    public C2261551DXa v;
    public final C2262691Daa w;
    public C1332540kfh x;
    public User y;
    public String z;
    public final int l = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 124.0f);

    /* renamed from: m, reason: collision with root package name */
    public final int f4737m = 2;
    public boolean n = true;
    public boolean r = true;

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/privatedomain/PoiVisitStoreTabFragmentV2";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiVisitStoreTabFragmentV2";
    }

    @Override // X.AbstractC19287710Rc
    public final void hh() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void kc1() {
        this.c = true;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC2262801Dal
    public final void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC2262801Dal
    public final void onItemInserted(List<Aweme> list, int i) {
    }

    @Override // X.InterfaceC1334200kiN
    public final void ow(int i) {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.I;
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        return this.l - this.D;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        loadMore(3);
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore(1);
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.E;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        if (this.n && !this.K && !this.H) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2262801Dal
    public final void showLoadMoreLoading() {
        C2261551DXa c2261551DXa;
        if (isViewValid() && (c2261551DXa = this.v) != null) {
            c2261551DXa.showLoadMoreLoading();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C2261551DXa c2261551DXa;
        if (isViewValid() && (c2261551DXa = this.v) != null && c2261551DXa.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2262691Daa c2262691Daa = this.w;
        if (c2262691Daa != null) {
            c2262691Daa.b = null;
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = c2262691Daa.a;
            if (poiVisitStoreAwemeListModel != null) {
                poiVisitStoreAwemeListModel.clearNotifyListener(c2262691Daa);
            }
            c2262691Daa.a = null;
        }
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null) {
            c2261551DXa.clearData();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint() && !ABManager.getInstance().getBooleanValue(true, "stop_main_anim_when_invisible", 31744, false)) {
            S11(false, true);
        }
    }

    public final void showEmptyView() {
        DmtStatusView dmtStatusView = this.o;
        if (dmtStatusView == null) {
            return;
        }
        dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
        DmtStatusView dmtStatusView2 = this.o;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showEmpty();
        }
    }

    @Override // X.InterfaceC2262801Dal
    public final void showLoading() {
        DmtStatusView dmtStatusView;
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null && c2261551DXa.getItemCount() == 0 && (dmtStatusView = this.o) != null) {
            dmtStatusView.showLoading();
        }
    }

    public C2262281DZv() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "PoiVisitStoreTabFragmentV2_<init>_mHandlerVisitStore");
        this.f4738t = 22;
        this.u = new LinkedHashSet();
        this.w = new C2262691Daa();
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        DmtStatusView dmtStatusView;
        if (!isViewValid()) {
            return;
        }
        if (!this.H && !this.K) {
            if (this.o != null && this.G) {
                if (isViewValid() && (dmtStatusView = this.o) != null) {
                    dmtStatusView.setVisibility(4);
                    return;
                }
                return;
            }
            tryRefreshList();
            return;
        }
        showLoadEmpty();
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        if (!isViewValid()) {
            return;
        }
        if (getUserVisibleHint() && DynamicCoverSettings.shouldUseDynamicCover(getContext()) && NetworkStateManager.getInstance().LIZ()) {
            S11(false, false);
        } else {
            C1332540kfh c1332540kfh = this.x;
            if (c1332540kfh != null) {
                c1332540kfh.LIZIZ();
            }
        }
        if (getUserVisibleHint()) {
            C0XKT.LIZ.getClass();
        }
    }

    public final void initArguments() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("uid");
            string2 = arguments.getString("sec_user_id");
            this.q = arguments.getBoolean("should_refresh_on_init_data", false);
        } else {
            string = null;
            string2 = null;
        }
        getParentFragment();
        if (!TextUtils.isEmpty(string)) {
            this.z = string;
        }
        if (!TextUtils.isEmpty(string2)) {
            this.A = string2;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        try {
            C2261551DXa c2261551DXa = this.v;
            if (c2261551DXa != null) {
                c2261551DXa.notifyDataSetChanged();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri5.poi43", "ost", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "AwemeListFragment", e.getMessage());
        }
    }

    @Override // X.InterfaceC2262801Dal
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = this.w.a;
        if (poiVisitStoreAwemeListModel != null && poiVisitStoreAwemeListModel.isHasMore() && !this.K && !this.H) {
            loadMore(3);
        }
        DmtStatusView dmtStatusView = this.o;
        if (dmtStatusView != null) {
            dmtStatusView.setLoadSucceed();
        }
        if (poiVisitStoreAwemeListModel != null && !poiVisitStoreAwemeListModel.isHasMore()) {
            showEmptyView();
            C2261551DXa c2261551DXa = this.v;
            if (c2261551DXa != null) {
                c2261551DXa.setShowFooter(false);
            }
            C2261551DXa c2261551DXa2 = this.v;
            if (c2261551DXa2 != null) {
                c2261551DXa2.notifyDataSetChanged();
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.F;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(this.f4738t, 0, true);
            }
        }
    }

    @Override // X.C10S6
    public final boolean tryRefreshList() {
        boolean z;
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
                DmtStatusView dmtStatusView2 = this.o;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showError();
                }
            }
            this.n = true;
            return false;
        }
        showLoading();
        PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = this.w.a;
        if (poiVisitStoreAwemeListModel != null && poiVisitStoreAwemeListModel.isLoading()) {
            z = false;
        } else {
            z = true;
        }
        if (this.s) {
            if (TextUtils.isEmpty(this.z)) {
                this.z = AccountProxyService.userService().getCurUserId();
            }
            if (TextUtils.isEmpty(this.A)) {
                this.A = AccountProxyService.userService().getCurSecUserId();
            }
        }
        if (!TextUtils.isEmpty(this.z)) {
            this.w.LIZ(1);
            this.n = false;
        }
        return z;
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        this.G = z;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initArguments();
    }

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        showEmptyView();
    }

    @Override // X.AbstractC19287710Rc
    public final void FV(boolean z) {
        if (this.K == z) {
            return;
        }
        this.K = z;
        showEmptyView();
    }

    @Override // X.InterfaceC1334200kiN
    public final void loadMore(int i) {
        C2262691Daa c2262691Daa = this.w;
        if (c2262691Daa != null) {
            c2262691Daa.LIZ(4);
        }
    }

    @Subscribe
    public final void onFollowStatusUpdate(FollowStatus followStatus) {
        C2261551DXa c2261551DXa;
        if (isViewValid() && (c2261551DXa = this.v) != null) {
            c2261551DXa.LLLZIIL(followStatus);
        }
    }

    @Override // X.InterfaceC2262801Dal
    public final void onItemChanged(int i) {
        C2261551DXa c2261551DXa;
        if (isViewValid() && (c2261551DXa = this.v) != null) {
            c2261551DXa.notifyItemChanged(i);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            C2261551DXa c2261551DXa = this.v;
            if (c2261551DXa != null) {
                c2261551DXa.o = null;
                c2261551DXa.LLLLLLLLLL();
            }
            C2261551DXa c2261551DXa2 = this.v;
            if (c2261551DXa2 != null) {
                c2261551DXa2.setShowFooter(true);
                return;
            }
            return;
        }
        C2261551DXa c2261551DXa3 = this.v;
        if (c2261551DXa3 == null) {
            return;
        }
        c2261551DXa3.o = this;
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ProfileDependentComponentImpl.LJIJ().LJIIJJI(event.LIZ)) {
            EventBusWrapper.cancelEventDelivery(event);
            tryRefreshList();
        }
    }

    @Subscribe
    public final void onDynamicEvent(C10T4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0) {
            S11(true, false);
            return;
        }
        C1332540kfh c1332540kfh = this.x;
        if (c1332540kfh == null) {
            return;
        }
        c1332540kfh.LIZIZ();
    }

    @Override // X.InterfaceC2262801Dal
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView = this.o;
        if (dmtStatusView != null) {
            dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
            DmtStatusView dmtStatusView2 = this.o;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showError();
            }
        }
    }

    public final boolean HV(Aweme aweme) {
        List<Aweme> list;
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null) {
            list = c2261551DXa.mItems;
        } else {
            list = null;
        }
        if (list != null) {
            for (Aweme aweme2 : list) {
                if (aweme2 != null && TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC869940Xxl
    /* renamed from: IV, reason: merged with bridge method [inline-methods] */
    public final void LJFF(final AbstractC874340YBp holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0 && holder.a != 0) {
            if (this.r && this.x != null) {
                this.r = false;
                S11(false, false);
            }
            Worker.postMain(new Runnable() { // from class: X.1DZg
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    int i;
                    String str2;
                    int i2;
                    String str3;
                    C2262281DZv c2262281DZv = this.a;
                    if (c2262281DZv.s) {
                        str = "personal_homepage";
                        i = 1000;
                    } else {
                        str = "others_homepage";
                        i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                    }
                    int i3 = i + c2262281DZv.f4738t;
                    if (holder.getAdapterPosition() == -1) {
                        return;
                    }
                    try {
                        C0XKT c0xkt = C0XKT.LIZ;
                        View itemView = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c0xkt.getClass();
                        if (C0XKT.LIZIZ(itemView)) {
                            ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
                            showVideoMetricsEvent.LIZJ = str;
                            showVideoMetricsEvent.LJIJJLI(i3, (Aweme) holder.a);
                            C2262281DZv c2262281DZv2 = this.a;
                            showVideoMetricsEvent.LJJIZ = c2262281DZv2.d;
                            String str4 = c2262281DZv2.z;
                            if (str4 == null) {
                                str2 = "";
                            } else {
                                str2 = str4;
                            }
                            showVideoMetricsEvent.LJJJJJL = str2;
                            if (str4 == null) {
                                str4 = "";
                            }
                            showVideoMetricsEvent.LJJJJL = str4;
                            T t2 = holder.a;
                            if (((Aweme) t2) != null && RelationLabelHelper.LJFF(C21621719cq.LJFF(i3, (Aweme) t2))) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            showVideoMetricsEvent.LJJJI = i2;
                            if (((Aweme) holder.a).isStory()) {
                                if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(str)) {
                                    showVideoMetricsEvent.LJJIII = "diary_folder";
                                } else if (((Aweme) holder.a).getAwemeType() == 2) {
                                    showVideoMetricsEvent.LJJIII = "fast_photo";
                                } else if (((Aweme) holder.a).getAwemeType() == 0) {
                                    showVideoMetricsEvent.LJJIII = "fast_video";
                                }
                            }
                            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                            if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ((Aweme) holder.a)) {
                                str3 = ProfileManager.VERSION;
                            } else {
                                str3 = "0";
                            }
                            showVideoMetricsEvent.LJJJJI = str3;
                            showVideoMetricsEvent.LJJJJ = iNearbyServiceLIZIZ.getCurrentCityCode();
                            showVideoMetricsEvent.post();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri5.PoiVisitStoreTabFragmentV2$onViewAttachedToWindow$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(6, "AwemeListFragment", e.getMessage());
                    }
                }
            }, 300);
        }
    }

    @Override // X.InterfaceC2262801Dal
    public final void onItemDeleted(int i) {
        int itemCount;
        if (!isViewValid()) {
            return;
        }
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null) {
            itemCount = c2261551DXa.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i > itemCount && i != 0) {
            return;
        }
        C2261551DXa c2261551DXa2 = this.v;
        if (c2261551DXa2 != null) {
            c2261551DXa2.notifyItemRemoved(i);
        }
        C2261551DXa c2261551DXa3 = this.v;
        if (c2261551DXa3 != null && c2261551DXa3.getBasicItemCount() == 0) {
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(4);
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.F;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(this.f4738t, 0, true);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateWhoCanSeeMyLikeListModeEvent(C0W2J c0w2j) {
        if (this.s) {
            String str = this.d;
            C0XKT.LIZ.getClass();
            if (TextUtils.equals(str, "tandian")) {
                showEmptyView();
                C2261551DXa c2261551DXa = this.v;
                if (c2261551DXa != null && c2261551DXa.getItemCount() == 0) {
                    showEmptyView();
                    return;
                }
                DmtStatusView dmtStatusView = this.o;
                if (dmtStatusView != null) {
                    dmtStatusView.setVisibility(4);
                }
                DmtStatusView dmtStatusView2 = this.o;
                if (dmtStatusView2 == null) {
                    return;
                }
                dmtStatusView2.reset();
            }
        }
    }

    @Override // X.InterfaceC2262801Dal
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null && c2261551DXa.getItemCount() == 0) {
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.F;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(this.f4738t, 0, true);
            }
        }
        C2261551DXa c2261551DXa2 = this.v;
        if (c2261551DXa2 != null) {
            c2261551DXa2.LLLLLLZZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        List list;
        Aweme aweme;
        String authorUid;
        Aweme aweme2;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null && c2261551DXa.mItems != null) {
            if (c2261551DXa != null) {
                list = c2261551DXa.mItems;
                if (list != null) {
                    int iLIZ = event.LIZ();
                    String strLIZIZ = event.LIZIZ();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (list.get(i) != null && (aweme = (Aweme) list.get(i)) != null && aweme.getAuthor() != null) {
                            Aweme aweme3 = (Aweme) list.get(i);
                            if (aweme3 != null) {
                                authorUid = aweme3.getAuthorUid();
                            } else {
                                authorUid = null;
                            }
                            if (TextUtils.equals(authorUid, strLIZIZ) && (aweme2 = (Aweme) list.get(i)) != null && (author = aweme2.getAuthor()) != null) {
                                author.newFriendType = iLIZ;
                            }
                        }
                    }
                }
            } else {
                list = null;
            }
            C2261551DXa c2261551DXa2 = this.v;
            if (c2261551DXa2 != null) {
                c2261551DXa2.setData(list);
            }
        }
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        C2261551DXa c2261551DXa;
        List<T> list;
        String aid;
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        if (privateModelEvent.LIZIZ != null && (c2261551DXa = this.v) != null && (list = c2261551DXa.mItems) != 0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme = (Aweme) list.get(i);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, privateModelEvent.LIZIZ.getAid())) {
                    if (aweme != null) {
                        aweme.setStatus(privateModelEvent.LIZIZ.getStatus());
                    }
                    C2261551DXa c2261551DXa2 = this.v;
                    if (c2261551DXa2 != null) {
                        c2261551DXa2.notifyItemChanged(i);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        C2261551DXa c2261551DXa;
        super.setUserVisibleHint(z);
        initArguments();
        if (z) {
            if (isViewValid() && (recyclerView3 = this.E) != null && (c2261551DXa = this.v) != null && !c2261551DXa.E) {
                c2261551DXa.E = true;
                int childCount = recyclerView3.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    RecyclerView recyclerView4 = this.E;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (recyclerView4 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView4.findViewHolderForAdapterPosition(i);
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1DXW) {
                        C1DXW c1dxw = (C1DXW) viewHolderFindViewHolderForAdapterPosition;
                        if (c1dxw != null) {
                            c1dxw.p2();
                        }
                        AbstractC874340YBp abstractC874340YBp = (AbstractC874340YBp) viewHolderFindViewHolderForAdapterPosition;
                        if (abstractC874340YBp != null) {
                            LJFF(abstractC874340YBp);
                        }
                    }
                }
                return;
            }
            return;
        }
        C1332540kfh c1332540kfh = this.x;
        if (c1332540kfh != null) {
            c1332540kfh.LIZIZ();
        }
        if (isViewValid() && (recyclerView = this.E) != null && recyclerView.getChildCount() > 0 && (recyclerView2 = this.E) != null) {
            recyclerView2.scrollToPosition(0);
        }
    }

    @Override // X.InterfaceC2262801Dal
    public final void Ad(C408120Fsd c408120Fsd) {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        InterfaceC19288210Rh interfaceC19288210Rh;
        if (c408120Fsd != null && c408120Fsd.LIZ() != null) {
            List<Aweme> listLIZ = c408120Fsd.LIZ();
            boolean zLIZIZ = c408120Fsd.LIZIZ();
            if (isViewValid()) {
                C2261551DXa c2261551DXa = this.v;
                if (c2261551DXa != null) {
                    c2261551DXa.resetLoadMoreState();
                }
                C2261551DXa c2261551DXa2 = this.v;
                if (c2261551DXa2 != null) {
                    if (zLIZIZ && !c2261551DXa2.G) {
                        c2261551DXa2.G = zLIZIZ;
                        c2261551DXa2.notifyDataSetChanged();
                    } else {
                        c2261551DXa2.G = zLIZIZ;
                    }
                }
                C2261551DXa c2261551DXa3 = this.v;
                if (c2261551DXa3 != null && c2261551DXa3.getItemCount() == 0) {
                    if (!CollectionUtils.isEmpty(listLIZ)) {
                        InterfaceC19288210Rh interfaceC19288210Rh2 = this.F;
                        if (interfaceC19288210Rh2 != null) {
                            interfaceC19288210Rh2.LJ(this.f4738t, 0, false);
                        }
                    } else if (!zLIZIZ && (interfaceC19288210Rh = this.F) != null) {
                        interfaceC19288210Rh.LJ(this.f4738t, 0, true);
                    }
                }
                C2261551DXa c2261551DXa4 = this.v;
                if (c2261551DXa4 != null) {
                    c2261551DXa4.LLLLZI(listLIZ);
                }
                this.I = zLIZIZ;
                C2261551DXa c2261551DXa5 = this.v;
                if (c2261551DXa5 != null && c2261551DXa5.getBasicItemCount() == 0 && !zLIZIZ && (dmtStatusView2 = this.o) != null && dmtStatusView2.isLoading()) {
                    showEmptyView();
                } else if (CollectionUtils.isEmpty(listLIZ) && zLIZIZ) {
                    loadMore(3);
                } else if (!CollectionUtils.isEmpty(listLIZ) && (dmtStatusView = this.o) != null) {
                    dmtStatusView.reset(true);
                }
                handleHasMore(zLIZIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x015d A[PHI: r4
      0x015d: PHI (r4v5 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r4v3 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r4v3 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r4v6 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:73:0x0145, B:75:0x014b, B:80:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    @org.greenrobot.eventbus.Subscribe(sticky = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r13) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262281DZv.onVideoEvent(X.19e5):void");
    }

    public final void S11(final boolean z, final boolean z2) {
        Task.delay(100L).continueWith(new Continuation() { // from class: X.0l3L
            @Override // bolts.Continuation
            public final Object then(Task<Void> task) {
                C1332540kfh c1332540kfh;
                if (ViewUtils.LJII(this.a.getView()) && (c1332540kfh = this.a.x) != null) {
                    c1332540kfh.LIZ(z, z2);
                    return null;
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC2262801Dal
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        int size;
        InterfaceC19288210Rh interfaceC19288210Rh;
        String str;
        String tag;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C14F6.LIZJ(this.f4738t, this.s).LJII(size);
        C14F6.LJFF(this.f4738t, size, this.s);
        if (isViewValid()) {
            C20210913vs.LIZIZ(PageSessionHandleDelay.DEFAULT);
            if (getTag() != null && (str = this.z) != null && Intrinsics.areEqual(str, C1351660lAX.LIZIZ) && (tag = getTag()) != null) {
                String string = Integer.toString(0);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(tag, string, false, 2, null)) {
                    long j = C1351660lAX.LIZ;
                    if (j > 0) {
                        Task.callInBackground(new ACallableS1S1000100_10(C1351660lAX.LIZJ, j, 0));
                        C1351660lAX.LIZ = 0L;
                        C1351660lAX.LIZIZ = null;
                        C1351660lAX.LIZJ = "";
                    }
                }
            }
            this.r = true;
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.reset(true);
            }
            C2261551DXa c2261551DXa = this.v;
            if (c2261551DXa != null) {
                c2261551DXa.resetLoadMoreState();
            }
            C2261551DXa c2261551DXa2 = this.v;
            if (c2261551DXa2 != null) {
                if (z && !c2261551DXa2.G) {
                    c2261551DXa2.G = z;
                    c2261551DXa2.notifyDataSetChanged();
                } else {
                    c2261551DXa2.G = z;
                }
            }
            C2261551DXa c2261551DXa3 = this.v;
            if (c2261551DXa3 != null) {
                c2261551DXa3.setData(list);
            }
            if (list != null && (!list.isEmpty()) && (interfaceC19288210Rh = this.F) != null) {
                interfaceC19288210Rh.LJ(this.f4738t, 0, false);
            }
            this.I = z;
            handleHasMore(z);
        }
        if (!this.s) {
            VideoPlayOptKt.LIZJ(this.f4738t, new ALambdaS879S0100000_48(this, 449));
        }
        C20175513qA.LIZ().LIZIZ(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.privatedomain.PoiVisitStoreTabFragmentV2$initListView$1] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1332570kfk c1332570kfk;
        String str;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        boolean z = this.s;
        String curUserId = this.z;
        if (curUserId == null) {
            curUserId = AccountProxyService.userService().getCurUserId();
        }
        Intrinsics.checkNotNull(curUserId);
        String curSecUserId = this.A;
        if (curSecUserId == null) {
            curSecUserId = AccountProxyService.userService().getCurSecUserId();
        }
        Intrinsics.checkNotNull(curSecUserId);
        this.v = new C2261551DXa(activity, z, this, this, curUserId, curSecUserId);
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
        }
        final FragmentActivity activity2 = getActivity();
        final int i = this.f4737m;
        ?? r1 = new WrapGridLayoutManager(activity2, i) { // from class: com.ss.android.ugc.aweme.privatedomain.PoiVisitStoreTabFragmentV2$initListView$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                C2261551DXa c2261551DXa;
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                C2261551DXa c2261551DXa2 = this.c.v;
                if (c2261551DXa2 != null && c2261551DXa2.getBasicItemCount() > 0) {
                    C2262281DZv c2262281DZv = this.c;
                    if (c2262281DZv.I && (c2261551DXa = c2262281DZv.v) != null) {
                        c2261551DXa.LLLZIL();
                    }
                }
            }
        };
        this.f4736J = r1;
        RecyclerView recyclerView2 = this.E;
        if (recyclerView2 != 0) {
            recyclerView2.setLayoutManager(r1);
        }
        RecyclerView recyclerView3 = this.E;
        if (recyclerView3 != null) {
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.0f);
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.0Dwb
                public final int a;

                {
                    this.a = iDip2Px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    GridLayoutManager gridLayoutManager;
                    GridLayoutManager.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                            int spanCount = gridLayoutManager.getSpanCount();
                            if (1 == layoutParams.getSpanSize()) {
                                int spanIndex = layoutParams.getSpanIndex();
                                int i2 = this.a;
                                outRect.left = (spanIndex * i2) / spanCount;
                                outRect.right = i2 - (((spanIndex + 1) * i2) / spanCount);
                                outRect.top = i2;
                            }
                        }
                    }
                }
            });
        }
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            RecyclerView recyclerView4 = this.E;
            if (recyclerView4 != null) {
                recyclerView4.addOnScrollListener(c1332570kfk);
            }
        } else {
            c1332570kfk = null;
        }
        RecyclerView recyclerView5 = this.E;
        this.x = new C1332540kfh(recyclerView5, c1332570kfk);
        if (recyclerView5 != null) {
            this.E = ProfileDependentComponentImpl.LJIJ().LJIIIIZZ(recyclerView5, this);
        }
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        if (this.s) {
            str = "my_profile";
        } else {
            str = "user_profile";
        }
        companion.create(str).startRecyclerView(this.E);
        RecyclerView recyclerView6 = this.E;
        if (recyclerView6 != null) {
            recyclerView6.setAdapter(this.v);
        }
        RecyclerView recyclerView7 = this.E;
        if (recyclerView7 != null && (viewTreeObserver = recyclerView7.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.1DZs
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2;
                    C2262281DZv c2262281DZv = this.a;
                    C14F6.LIZJ(c2262281DZv.f4738t, c2262281DZv.s).LIZLLL();
                    RecyclerView recyclerView8 = this.a.E;
                    if (recyclerView8 != null && (viewTreeObserver2 = recyclerView8.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        RecyclerView recyclerView8 = this.E;
        if (recyclerView8 != null) {
            recyclerView8.setPadding(0, 0, 0, this.D);
        }
        this.w.b = this;
        if (this.q || this.c) {
            tryRefreshList();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        String str3;
        String str4;
        String str5;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        String str6 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        arguments.putString("uid", str3);
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        arguments.putString("sec_user_id", str4);
        try {
            setArguments(arguments);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri5.poi43", "sauid2bun", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "AwemeListFragment", e.getMessage());
        }
        if ((!TextUtils.equals(this.z, str) && !TextUtils.equals(this.A, str2)) || this.w.b == null) {
            this.n = true;
            C2262691Daa c2262691Daa = this.w;
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = c2262691Daa.a;
            if (poiVisitStoreAwemeListModel != null) {
                poiVisitStoreAwemeListModel.clearNotifyListener(c2262691Daa);
            }
            c2262691Daa.a = null;
            C2262691Daa c2262691Daa2 = this.w;
            boolean z = this.s;
            if (str == null) {
                str5 = "";
            } else {
                str5 = str;
            }
            if (str2 != null) {
                str6 = str2;
            }
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel2 = new PoiVisitStoreAwemeListModel(z, str5, str6);
            c2262691Daa2.a = poiVisitStoreAwemeListModel2;
            poiVisitStoreAwemeListModel2.addNotifyListener(c2262691Daa2);
            this.w.b = this;
        }
        this.z = str;
        this.A = str2;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        if (data.LIZ) {
            if (z) {
                C0XKT c0xkt = C0XKT.LIZ;
                String curUserId = AccountProxyService.userService().getCurUserId();
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                Bundle bundle = new Bundle();
                c0xkt.getClass();
                C0XKT.LIZJ(this, i, curUserId, curSecUserId, true, bundle);
                this.s = true;
                int i2 = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getActivity();
                c14he.getClass();
                this.D = C14HE.LJ(activity);
            }
            this.e = data.LJIIL;
            InterfaceC19288210Rh interfaceC19288210Rh = data.LJIJI;
            if (interfaceC19288210Rh != null) {
                this.F = interfaceC19288210Rh;
            }
            this.c = data.LJ;
            this.d = data.LIZLLL;
            this.C = data.LJIIIIZZ;
        } else if (z) {
            Bundle bundle2 = new Bundle();
            String str = data.LJIIIIZZ;
            if (str != null) {
                bundle2.putString("event_map_json", str);
            }
            C0XKT c0xkt2 = C0XKT.LIZ;
            String str2 = this.z;
            String str3 = this.A;
            c0xkt2.getClass();
            C0XKT.LIZJ(this, i, str2, str3, false, bundle2);
            this.s = false;
            this.D = 0;
            this.d = data.LIZLLL;
            this.C = data.LJIIIIZZ;
        }
        User user = data.LIZIZ;
        String secUid = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = data.LIZIZ;
        if (user2 != null) {
            secUid = user2.getSecUid();
        }
        qF0(uid, secUid);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RecyclerView.ItemAnimator itemAnimator;
        int i;
        RecyclerView recyclerView;
        RecyclerView.ItemAnimator itemAnimator2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d29dc, inflater, viewGroup);
        this.E = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ihw);
        this.p = DmtStatusView.Builder.createDefaultBuilder(getContext());
        RecyclerView recyclerView2 = this.E;
        if (recyclerView2 instanceof FpsRecyclerView) {
            Intrinsics.checkNotNull(recyclerView2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.FpsRecyclerView");
            ((FpsRecyclerView) recyclerView2).setLabel("profile_list");
        }
        RecyclerView recyclerView3 = this.E;
        if (recyclerView3 != null) {
            itemAnimator = recyclerView3.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        if (itemAnimator != null && (recyclerView = this.E) != null && (itemAnimator2 = recyclerView.getItemAnimator()) != null) {
            itemAnimator2.setAddDuration(0L);
        }
        this.o = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.uje);
        if (getContext() != null) {
            boolean z = this.H;
            boolean z2 = this.K;
            boolean z3 = this.s;
            if ((z || z2) && !z3) {
                if (z2) {
                    i = R.string.__res_0x7f110e28;
                } else {
                    i = 0;
                }
                if (z) {
                    i = R.string.__res_0x7f110e21;
                }
            } else if (z3) {
                if (C10W6.LJIIIZ()) {
                    i = R.string.__res_0x7f116132;
                } else {
                    Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
                    if (cache != null && cache.intValue() == 0) {
                        i = R.string.__res_0x7f1187bd;
                    } else {
                        i = R.string.__res_0x7f1187be;
                    }
                }
            } else {
                i = R.string.__res_0x7f11b63c;
            }
            this.p = DmtStatusView.Builder.createDefaultBuilder(getContext());
            C0XKT c0xkt = C0XKT.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            c0xkt.getClass();
            DmtTextView dmtTextViewLIZ = C0XKT.LIZ(context, R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ, new ACListenerS40S0100000_2(this, 3462));
            DmtStatusView.Builder builder = this.p;
            if (builder != null) {
                builder.setErrorView(dmtTextViewLIZ);
            }
            try {
                DmtStatusView.Builder builder2 = this.p;
                if (builder2 != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNull(context2);
                    builder2.setEmptyView(C0XKT.LIZ(context2, i));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri5.poi43", "sesta", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "AwemeListFragment", e.getMessage());
            }
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.o;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.p);
            }
        }
        RecyclerView recyclerView4 = this.E;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS34S0100000_48(this, 2));
        }
        this.y = AccountProxyService.userService().getCurUser();
        this.z = AccountProxyService.userService().getCurUserId();
        this.A = AccountProxyService.userService().getCurSecUserId();
        return viewLIZJ;
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String imprId;
        String str2;
        User user;
        long followerCount;
        C408120Fsd data;
        LogPbBean logPbBeanLIZJ;
        if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && getActivity() != null) {
            PoiVisitStoreAwemeListModel poiVisitStoreAwemeListModel = this.w.a;
            String string = null;
            if (!(poiVisitStoreAwemeListModel instanceof PoiVisitStoreAwemeListModel)) {
                poiVisitStoreAwemeListModel = null;
            }
            C562600LvD.LIZ = poiVisitStoreAwemeListModel;
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            if (aweme.isStory() && TextUtils.equals(str, "personal_homepage")) {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().LJ();
            }
            String str3 = this.B;
            int i = 0;
            if (str3 == null || str3.length() == 0) {
                this.B = "tandian_tab";
            }
            DetailFeedParam detailFeedParam = new DetailFeedParam();
            detailFeedParam.setAid(aweme.getAid());
            detailFeedParam.setFrom("from_profile_visit_store");
            detailFeedParam.setVideoType(this.f4738t);
            detailFeedParam.setUid(this.z);
            detailFeedParam.setSecUid(this.A);
            detailFeedParam.setEnterMethodValue(this.B);
            detailFeedParam.setEventRefer(str);
            detailFeedParam.setPreviousPage(this.e);
            detailFeedParam.setPreviousPagePosition(null);
            detailFeedParam.setTabName(this.d);
            detailFeedParam.setToUserId(this.z);
            detailFeedParam.setImToUserId(this.z);
            detailFeedParam.setProfileEventMapJson(this.C);
            detailFeedParam.setFromPostList(false);
            if (poiVisitStoreAwemeListModel == null || (data = poiVisitStoreAwemeListModel.getData()) == null || (logPbBeanLIZJ = data.LIZJ()) == null || (imprId = logPbBeanLIZJ.getImprId()) == null) {
                imprId = "";
            }
            detailFeedParam.setmImprId(imprId);
            Bundle bundle = new Bundle();
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putString("id", aweme.getAid());
            if (this.s) {
                str2 = "from_profile_self";
            } else {
                str2 = "from_profile_other";
            }
            bundle.putString("video_from", str2);
            bundle.putString(Scene.SCENE_SERVICE, "");
            if (getArguments() != null) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    i = arguments.getInt("impl_order_from_recommend_card", -1);
                }
                bundle.putInt("impl_order_from_recommend_card", i);
                User user2 = this.y;
                if (user2 == null) {
                    followerCount = 0;
                } else {
                    followerCount = user2.getFollowerCount();
                }
                bundle.putLong("fans_count_from_recommend_card", followerCount);
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    string = arguments2.getString("previous_recommend_reason");
                }
                bundle.putString("previous_recommend_reason", string);
            }
            ProfileToFeedDetailParam profileToFeedDetailParam = new ProfileToFeedDetailParam();
            if (!this.s && (user = this.y) != null) {
                profileToFeedDetailParam.setUserRecommendReasonRelation(C19294910Tw.LJFF(user));
            }
            detailFeedParam.setProfileToFeedDetailParam(profileToFeedDetailParam);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            DetailFeedManager.LIZJ(activity);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!this.s) {
                linkedHashMap.put("is_guest", 1);
            }
            if (view == null) {
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(activity2);
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.addDetailPageReporter(str, detailFeedParam.getFrom(), linkedHashMap);
                detailFeedRouterBuildRoute.withParam(bundle);
                detailFeedRouterBuildRoute.open();
            } else {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                DetailFeedRouter.Companion companion2 = DetailFeedRouter.Companion;
                FragmentActivity activity3 = getActivity();
                Intrinsics.checkNotNull(activity3);
                DetailFeedRouter detailFeedRouterBuildRoute2 = companion2.buildRoute(activity3);
                detailFeedRouterBuildRoute2.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute2.addDetailPageReporter(str, detailFeedParam.getFrom(), linkedHashMap);
                detailFeedRouterBuildRoute2.withParam(bundle);
                detailFeedRouterBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                detailFeedRouterBuildRoute2.open();
            }
            if (C011K.LIZ && !this.s) {
                int i2 = this.f4738t;
                Lazy lazy = VideoPlayOptKt.LIZ;
                if (C168500e0.LIZ) {
                    Video video = aweme.getVideo();
                    if (video != null) {
                        video.setRationAndSourceId(aweme.getAid());
                        C13U1.LIZ().cancelAll();
                        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                        C20073313Zg c20073313Zg = new C20073313Zg();
                        c20073313Zg.LIZJ(aweme.getAid());
                        c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(video);
                        c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
                        boolean zLIZ = PrerenderWithoutSurfaceOptExperiment.LIZ();
                        PlayRequest playRequest = c20073313Zg.LIZ;
                        playRequest.LJJIJIIJIL = zLIZ;
                        playRequest.LJJIJL = true;
                        c20073313Zg.LJ("video_play_opt");
                        ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LJLLILLLL(c20073313Zg.LIZ());
                    }
                } else if (!VideoPlayOptKt.LIZIZ(i2)) {
                    VideoPreLoadHelper.LIZ(aweme);
                }
            } else {
                VideoPreLoadHelper.LIZ(aweme);
            }
            if (str != null) {
                C19893212lj.LJI(str);
            }
            C1289590jYQ.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
        C2261551DXa c2261551DXa = this.v;
        if (c2261551DXa != null && this.I) {
            c2261551DXa.LLLZIL();
        }
    }
}
