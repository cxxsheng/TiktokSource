package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS84S0100000_48;
import Y.ACallableS1S1000100_10;
import Y.AContinuationS2S0120000_48;
import Y.AObjectS138S0000000_48;
import Y.AObjectS183S0100000_48;
import Y.AObjectS327S0100000_38;
import Y.AObjectS336S0200000_28;
import Y.AObjectS525S0100000_48;
import Y.AObjectS754S0100000_48;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS384S0100000_48;
import Y.ASListenerS34S0100000_48;
import Y.AUListenerS230S0200000_38;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptAB;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.widget.CleanDeletedAwemeDialog;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaRecycledViewPoolViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.recentdelete.RestoreWorkType;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.android.ugc.aweme.social.PrivateAdapter;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabSelectRefreshCheckResumeSettings;
import com.ss.android.ugc.aweme.social.experiment.RecentDeleteEntranceRequestCount;
import com.ss.android.ugc.aweme.social.experiment.SupportRecentDelete;
import com.ss.android.ugc.aweme.social.relation.privatetab.timedrequest.PrivateTabDataTimedRequestBeat;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.social.utils.PrivateTabManager;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.1DZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2262271DZu extends AwemeListFragment implements C0XH9<Aweme>, InterfaceC1512505pI, InterfaceC1477705jg, InterfaceC1017920cUF, InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC1023630cdS<Aweme>, C10S6, IProfileTabVisibleListener {
    public static final int v1 = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 124.0f);
    public boolean C;
    public ViewStub D;
    public View E;
    public boolean F;
    public boolean G;
    public int H0;
    public ViewStub I;

    /* renamed from: J, reason: collision with root package name */
    public View f4730J;
    public ProfileViewModel K;
    public String L;
    public boolean L0;
    public boolean M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public C143Q f4731O;
    public C1296850jk8 P;
    public boolean P0;
    public boolean Q;
    public boolean R;
    public final TransmitHandler V;
    public boolean V0;
    public C10UV W;

    /* renamed from: X, reason: collision with root package name */
    public InterfaceC19450710wY f4732X;

    /* renamed from: Y, reason: collision with root package name */
    public Observer<BreakPointUpdate> f4733Y;
    public int Z;
    public int b1;
    public boolean g1;

    /* renamed from: m, reason: collision with root package name */
    public User f4734m;
    public String n;
    public String o;
    public int p;
    public C1332540kfh p1;
    public ViewGroup q;
    public RecyclerView r;
    public PrivateAdapter s;

    /* renamed from: t, reason: collision with root package name */
    public WrapGridLayoutManager f4735t;
    public boolean u1;
    public DmtStatusView v;
    public InterfaceC19288210Rh w;
    public DmtStatusView.Builder y;
    public boolean z;
    public final C564690Lya u = new C564690Lya();
    public boolean x = true;
    public boolean A = true;
    public boolean B = false;
    public boolean H = false;
    public boolean S = true;
    public boolean T = false;
    public boolean U = false;

    @Override // X.AbstractC19287710Rc
    public final void CV(int i) {
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.AwemeListFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/social/PrivateFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.AwemeListFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivateFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final void hh() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        return v1 - this.p;
    }

    @Override // X.C10S6
    public final boolean tryRefreshList() {
        return WV(true);
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.r;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        if (!this.u1 && !this.R) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        if ((this.x || this.S) && !this.G && !this.C) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        PrivateAdapter privateAdapter = this.s;
        if (privateAdapter == null || privateAdapter.getItemCount() != 0 || this.s.Q.size() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C14F5.LJ(10, true);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.f4733Y;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.f4733Y = null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        try {
            PrivateAdapter privateAdapter = this.s;
            if (privateAdapter != null) {
                privateAdapter.notifyDataSetChanged();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pri3", "ost", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void showEmptyView() {
        if (this.P0 || this.v == null) {
            return;
        }
        VV();
        this.v.setMinimumHeight(UnitUtils.dp2px(100.0d));
        this.v.showEmpty();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.s.showLoadMoreLoading();
        C14F5.LJFF(10, 4, true);
    }

    public C2262271DZu() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrivateFragment_<init>_mHandlerPrivate");
        this.V = transmitHandler;
        this.Z = -1;
        this.H0 = -1;
        this.L0 = false;
        this.P0 = false;
        this.V0 = false;
        this.b1 = 0;
        this.g1 = false;
        this.u1 = false;
    }

    public final void iQ() {
        PrivateAdapter privateAdapter;
        if (getUserVisibleHint() && (privateAdapter = this.s) != null) {
            privateAdapter.LLZILL(new AObjectS525S0100000_48(this, 12));
            if (this.s.LLLZIL(MemoriesEntranceType.LOCAL) && this.T) {
                this.s.getClass();
                PrivateAdapter.LLZIL();
            }
        }
    }

    public final void initArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("uid");
            String string2 = arguments.getString("sec_user_id");
            this.L = arguments.getString("event_map_json");
            if (!TextUtils.isEmpty(string)) {
                this.n = string;
            }
            if (!TextUtils.isEmpty(string2)) {
                this.o = string2;
            }
            this.z = arguments.getBoolean("should_refresh_on_init_data", false);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        int size;
        List<T> list;
        if (this.R) {
            CloudAlbumManager cloudAlbumManager = CloudAlbumManager.LIZ;
            cloudAlbumManager.getClass();
            if (CloudAlbumManager.LIZJ()) {
                this.S = false;
                cloudAlbumManager.LIZLLL(new Function3() { // from class: X.1DaW
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        C2262271DZu c2262271DZu = this.a;
                        List list2 = (List) obj2;
                        Boolean bool = (Boolean) obj3;
                        int i = C2262271DZu.v1;
                        if (c2262271DZu.isViewValid()) {
                            if (list2 == null) {
                                c2262271DZu.S = true;
                                c2262271DZu.s.LLLLLLZZ();
                            } else {
                                PrivateAdapter privateAdapter = c2262271DZu.s;
                                privateAdapter.Q.addAll(list2);
                                if (privateAdapter.isShowFooter()) {
                                    privateAdapter.notifyItemRangeInserted(privateAdapter.v - 1, list2.size());
                                    privateAdapter.notifyItemChanged(privateAdapter.getItemCount() - 1);
                                } else {
                                    privateAdapter.notifyItemRangeInserted(privateAdapter.v, list2.size());
                                }
                                if (!bool.booleanValue()) {
                                    PrivateAdapter privateAdapter2 = c2262271DZu.s;
                                    privateAdapter2.o = null;
                                    privateAdapter2.showLoadMoreLoading();
                                    c2262271DZu.NV();
                                } else {
                                    c2262271DZu.s.o = c2262271DZu;
                                }
                                c2262271DZu.R = bool.booleanValue();
                                c2262271DZu.v.reset(true);
                                return null;
                            }
                        }
                        return null;
                    }
                }, true);
                return;
            }
        }
        PrivateAdapter privateAdapter = this.s;
        if (privateAdapter != null && (list = privateAdapter.mItems) != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        C566650M4e.LIZJ(10, size, true);
        this.u.sendRequest(4);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        C1332540kfh c1332540kfh;
        super.onPause();
        this.U = false;
        this.Q = false;
        this.g1 = false;
        if (getUserVisibleHint() && (c1332540kfh = this.p1) != null) {
            c1332540kfh.LIZIZ();
        }
        try {
            if (isViewValid()) {
                KV(this.r);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pri3", "opau", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        C14F5.LIZJ(10, true);
        C14F6.LIZIZ(10, true);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        C1332540kfh c1332540kfh;
        if (getUserVisibleHint() && (c1332540kfh = this.p1) != null) {
            c1332540kfh.LIZIZ();
        }
        try {
            if (isViewValid()) {
                KV(this.r);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pri3", "osto", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        super.onStop();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (WeakNetUISwitchABNew.LIZ()) {
            this.V.postDelayed(new ARunnableS363S0100000_27(this, 78), PageSessionHandleDelay.DEFAULT);
        }
        if (!isViewValid()) {
            return;
        }
        View view = this.E;
        if (view != null) {
            view.setVisibility(4);
        }
        if (this.s.getItemCount() == 0) {
            this.v.showLoading();
        }
        C14F5.LJFF(10, 1, true);
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        if (!this.C && !this.G) {
            if (this.v != null && this.F) {
                if (isViewValid()) {
                    this.v.setVisibility(4);
                    if (this.E == null) {
                        this.E = this.D.inflate();
                    }
                    if (this.E != null) {
                        this.E.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            }
            tryRefreshList();
            return;
        }
        showLoadEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void TV() {
        List<Aweme> items;
        C2262431DaA c2262431DaA = (C2262431DaA) this.u.getModel();
        if (c2262431DaA != null && (items = c2262431DaA.getItems()) != null) {
            for (int size = items.size() - 1; size > -1; size--) {
                Aweme aweme = items.get(size);
                if ((!PV(aweme, c2262431DaA) || !C21629519e6.LJJIII(aweme)) && (!PrivacyPermissionService.LIZIZ.LIZ(aweme) || C1D09.LIZIZ.LIZ().LJIIIIZZ(aweme))) {
                    this.u.LJJJJLL(aweme);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void XV() {
        C564690Lya c564690Lya = this.u;
        if (c564690Lya != null && c564690Lya.getModel() != 0 && ((AbsPostAwemeModel) this.u.getModel()).LJJIJL()) {
            String strLJJIIJ = ((AbsPostAwemeModel) this.u.getModel()).LJJIIJ();
            if (TextUtils.isEmpty(strLJJIIJ)) {
                strLJJIIJ = getString(R.string.__res_0x7f116ebb);
            }
            PrivateAdapter privateAdapter = this.s;
            privateAdapter.LLLLLIL(strLJJIIJ);
            C1334180kiL c1334180kiL = privateAdapter.I;
            if (c1334180kiL != null) {
                Intrinsics.checkNotNull(c1334180kiL);
                View view = c1334180kiL.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
                View statusView = ((DmtStatusView) view).getStatusView(1);
                Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) statusView;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                layoutParams.gravity = 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                FragmentActivity fragmentActivity = privateAdapter.B;
                Intrinsics.checkNotNull(fragmentActivity);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivity.getResources(), R.color.TextSecondary));
                textView.setText(strLJJIIJ);
                privateAdapter.LLLLLLLLLL();
            }
            this.s.setShowFooter(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0G80] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        boolean z;
        FeedItemList feedItemList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData(), type is 10, mAwemeAdapter null is ");
        if (this.s == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1DZ7.LIZ(StringBuilderCache.release(sb));
        PrivateAdapter privateAdapter = this.s;
        if (privateAdapter == null) {
            return;
        }
        privateAdapter.resetLoadMoreState();
        this.s.clearData();
        this.x = true;
        ?? model = this.u.getModel();
        if (this.u != null && model != 0 && (feedItemList = (FeedItemList) model.getData()) != null) {
            feedItemList.setMaxCursor(0L);
            feedItemList.setItems(null);
            feedItemList.setHasMore(0);
        }
        C143Q c143q = this.f4731O;
        if (c143q != null) {
            c143q.LIZ();
        }
        C564690Lya c564690Lya = this.u;
        if (c564690Lya != null) {
            c564690Lya.mView = null;
        }
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null && !dmtStatusView.isReset()) {
            this.v.reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C564690Lya c564690Lya = this.u;
        if (c564690Lya != null) {
            c564690Lya.unBindView();
        }
        InterfaceC19450710wY interfaceC19450710wY = this.f4732X;
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.clear();
        }
        ((HashSet) C1DY8.LIZ().LIZIZ).clear();
        C1DY8.LIZ().LIZJ = false;
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && DetailRebuildOptAB.LIZ()) {
            PandaLog.LIZLLL("AwemeHolderClick", "onDestroyView() 重建不清除数据");
        } else {
            PrivateAdapter privateAdapter = this.s;
            if (privateAdapter != null) {
                privateAdapter.clearData();
            }
        }
        C143Q c143q = this.f4731O;
        if (c143q != null) {
            c143q.dispose();
            this.f4731O = null;
        }
        ProfileViewModel profileViewModel = this.K;
        if (profileViewModel != null) {
            profileViewModel.withState(new AObjectS138S0000000_48(8));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI;
        this.Q = true;
        this.g1 = true;
        super.onResume();
        if (getUserVisibleHint()) {
            S11(false, true);
        }
        if (this.H) {
            this.H = false;
            TV();
            tryRefreshList();
        }
        if (getUserVisibleHint() && (this.S || CloudAlbumManager.LJ())) {
            if (!this.s.LLLZIL(MemoriesEntranceType.FLASHBACK)) {
                iQ();
            }
            WV(this.x);
        } else if (getUserVisibleHint() && !this.U) {
            iQ();
        }
        if (getUserVisibleHint()) {
            this.U = true;
        }
        if (SupportRecentDelete.LIZ() && (iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI()) != null) {
            this.P0 = true;
            iToolsExternalBusinessServiceLJJJJZI.LJJJJI(((Number) RecentDeleteEntranceRequestCount.LIZ.getValue()).intValue(), new AObjectS754S0100000_48(this, 3));
        }
    }

    public final void Fw() {
        PrivateAdapter privateAdapter;
        int i = C471110ISs.LIZ;
        if (C08CL.LIZ().LIZ.getInt("privacy_partly_see_count", 0) < C471110ISs.LIZ && (privateAdapter = this.s) != null && privateAdapter.getItemCount() > 0) {
            if (this.f4730J == null) {
                this.f4730J = this.I.inflate();
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f4730J, R.id._3md_res_0x7f0ac050);
            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f4730J, R.id.iv_close);
            if (imageView != null) {
                ViewCompat.setAccessibilityDelegate(imageView, new AccessibilityDelegateCompat() { // from class: X.1DWC
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                        RecyclerView.LayoutManager layoutManager = this.a.r.getLayoutManager();
                        if (layoutManager instanceof LinearLayoutManager) {
                            accessibilityNodeInfoCompat.setTraversalBefore(layoutManager.findViewByPosition(0));
                        }
                    }
                });
                imageView.setContentDescription(imageView.getContext().getString(R.string.__res_0x7f116d9e));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 527));
            }
            if (textView != null) {
                ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.1CWB
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.setTraversalBefore(imageView);
                    }
                });
            }
            if (!this.B) {
                Keva keva = C08CL.LIZ().LIZ;
                keva.storeInt("privacy_partly_see_count", keva.getInt("privacy_partly_see_count", 0) + 1);
                this.B = true;
            }
            textView.setText(getString(R.string.__res_0x7f117031));
            UV(this.f4734m);
            HV(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        Integer numLJFF;
        if (!isViewValid()) {
            return;
        }
        if (getUserVisibleHint() && this.M) {
            HashMap map = new HashMap(1);
            map.put("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_album_show", map, "com.ss.android.ugc.aweme.social.PrivateFragment", "com.ss.android.ugc.aweme.social.PrivateFragment", "mobEnterFowardAlbumEvent", "()V", "0");
        }
        if (getUserVisibleHint() && DynamicCoverSettings.shouldUseDynamicCover(getContext()) && NetworkStateManager.getInstance().LIZ()) {
            S11(false, false);
        } else {
            C1332540kfh c1332540kfh = this.p1;
            if (c1332540kfh != null) {
                c1332540kfh.LIZIZ();
            }
        }
        if (getUserVisibleHint()) {
            CloudAlbumManager.LIZ.getClass();
            Object value = CloudAlbumManager.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_private_times_");
            sb.append(AccountProxyService.userService().getCurUser().getSecUid());
            if (((Keva) value).getInt(StringBuilderCache.release(sb), 0) > 10) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[CloudAlbumManager] cloudAlbumSettingStatus: ");
                sb2.append(CloudAlbumManager.LIZIZ());
                ALog.d("Tools-Client.album.ec", StringBuilderCache.release(sb2));
                Boolean boolLIZIZ = CloudAlbumManager.LIZIZ();
                if (boolLIZIZ == null || (numLJFF = C931360aEd.LJFF(boolLIZIZ)) == null || numLJFF.intValue() == -1) {
                    return;
                }
            }
            RecyclerView recyclerView = this.r;
            if (recyclerView != null) {
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1DXP) {
                        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                        Context context = recyclerView.getContext();
                        Aweme aweme = (Aweme) ((AbstractC1331410kds) viewHolderFindViewHolderForAdapterPosition).a;
                        c2261691DXo.getClass();
                        C2261691DXo.LJIILJJIL(context, aweme);
                    }
                }
            }
        }
    }

    public final void NV() {
        DmtStatusView dmtStatusView;
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            if (isEmpty() && (dmtStatusView = this.v) != null) {
                dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
                this.v.showError();
            }
            this.x = true;
            return;
        }
        C566650M4e.LIZJ(10, 0, false);
        C566650M4e.LIZ(10, this.n);
        C14F6.LJ(10, android.R.bool.config_sendPackageName, true);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = 10;
        c2262751Dag.LIZIZ = 1;
        C19293210Tf.LIZ(this, true).LJIIL(c2262751Dag.LIZ());
        this.u.sendRequest(1);
        PrivateTabDataTimedRequestBeat.LJ.getClass();
        if (SettingsManager.getInstance().getIntValue("private_tab_data_cache_expired", 0) > 0) {
            ((C1D5L) PrivateTabDataTimedRequestBeat.LJI.getValue()).trigger();
            RelationLog.i("PrivateTabDataTimedRequestBeat", "tryTrigger: trigger succeed");
        }
        this.x = false;
        if (this.f4731O == null) {
            C143Q c143qLIZ = C143R.LIZ(this.r, this.s, 18);
            this.f4731O = c143qLIZ;
            this.s.K = c143qLIZ;
        }
        LIZLLL();
    }

    public final void VV() {
        if (getContext() == null) {
            return;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        this.y = builderCreateDefaultBuilder;
        Context context = getContext();
        LinearLayout linearLayout = null;
        if (context != null) {
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(1);
            DmtTextView dmtTextView = new DmtTextView(context);
            dmtTextView.setText(R.string.__res_0x7f116ca8);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
            dmtTextView.setTextSize(1, 17.0f);
            dmtTextView.setGravity(1);
            dmtTextView.setPadding(0, 0, 0, UnitUtils.dp2px(12.0d));
            linearLayout2.addView(dmtTextView);
            DmtTextView dmtTextView2 = new DmtTextView(context);
            dmtTextView2.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f116ca7));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
            dmtTextView2.setTextSize(1, 14.0f);
            dmtTextView2.setGravity(1);
            linearLayout2.addView(dmtTextView2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, null);
            linearLayout2.setPadding(UnitUtils.dp2px(32.0d), 0, UnitUtils.dp2px(32.0d), UnitUtils.dp2px(60.0d));
            linearLayout = linearLayout2;
        }
        builderCreateDefaultBuilder.setEmptyView(linearLayout);
        DmtTextView dmtTextViewJV = JV(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewJV, new ACListenerS84S0100000_48(this, 34));
        this.y.setErrorView(dmtTextViewJV);
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
            this.v.setBuilder(this.y);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.ui.AwemeListFragment, X.C0XH9
    public final void showLoadEmpty() throws JSONException {
        OV(1, null, null);
        C14F6.LIZIZ(10, true);
        if (!isViewValid()) {
            return;
        }
        C14F5.LIZLLL(10, true);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = 10;
        c2262751Dag.LIZIZ = 1;
        C19293210Tf.LIZ(this, true).LJII(c2262751Dag.LIZ());
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.u.getModel();
        if (abstractC1023460cdB != null && abstractC1023460cdB.isHasMore() && !this.G && !this.C) {
            loadMore();
        }
        this.v.setLoadSucceed();
        View view = this.E;
        if (view != null) {
            view.setVisibility(4);
        }
        if (abstractC1023460cdB != null && !abstractC1023460cdB.isHasMore()) {
            PrivateAdapter privateAdapter = this.s;
            if (privateAdapter != null && privateAdapter.Q.size() > 0) {
                this.s.LLLLLLLLLL();
                this.s.setShowFooter(true);
                this.v.reset();
                return;
            } else {
                this.V0 = false;
                showEmptyView();
                this.s.setShowFooter(false);
                this.s.notifyDataSetChanged();
                InterfaceC19288210Rh interfaceC19288210Rh = this.w;
                if (interfaceC19288210Rh != null) {
                    interfaceC19288210Rh.LJ(10, 0, true);
                }
            }
        }
        ConcurrentHashMap<String, C10M6> concurrentHashMap = PrivateTabManager.LIZ;
        C10M6 c10m6LIZ = PrivateTabManager.LIZ(this.n);
        if (c10m6LIZ != null && c10m6LIZ.LIZ > 0) {
            Lazy lazy = PrivateAwemeCountManager.LIZ;
            PrivateAwemeCountManager.LJ(this.n, this.s);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        this.F = z;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEffectManagementEvent(C1091080eOF c1091080eOF) {
        tryRefreshList();
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        OV(0, null, exc);
    }

    @Override // X.AbstractC19287710Rc
    public final void FV(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        showEmptyView();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        if (!this.g) {
            this.f4734m = user;
            Fw();
            UV(user);
        }
    }

    @Subscribe
    public void onFollowStatusUpdate(FollowStatus followStatus) {
        PrivateAdapter privateAdapter;
        if (isViewValid() && (privateAdapter = this.s) != null) {
            privateAdapter.LLLZIIL(followStatus);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
        View view;
        if (this.C == z) {
            return;
        }
        if (this.F && (view = this.E) != null) {
            view.setVisibility(4);
        }
        this.C = z;
        showEmptyView();
    }

    @Subscribe
    public void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        if (C2263821DcP.LIZIZ.LJIIJJI(c2263631Dc6.LIZ)) {
            EventBusWrapper.cancelEventDelivery(c2263631Dc6);
            tryRefreshList();
        }
    }

    @Subscribe
    public void onDynamicEvent(C10T4 c10t4) {
        if (c10t4.LIZ == 0) {
            S11(true, false);
            return;
        }
        C1332540kfh c1332540kfh = this.p1;
        if (c1332540kfh == null) {
            return;
        }
        c1332540kfh.LIZIZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFriendStatusChangeEvent(FriendStatusChangeEvent friendStatusChangeEvent) {
        List list = this.s.mItems;
        if (list != null) {
            ZV(friendStatusChangeEvent.LIZ(), friendStatusChangeEvent.LIZIZ(), list);
            this.s.setData(list);
        }
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemChanged(int i) {
        PrivateAdapter privateAdapter;
        if (isViewValid() && (privateAdapter = this.s) != null) {
            privateAdapter.notifyItemChanged(privateAdapter.Q.size() + i);
        }
    }

    public static DmtTextView JV(Context context) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(R.string.__res_0x7f115413);
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void KV(RecyclerView recyclerView) {
        RecyclerView.ViewHolder childViewHolder;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != 0 && childViewHolder.getItemViewType() == 0) {
                    ((InterfaceC1332560kfj) childViewHolder).w0();
                }
            }
        }
    }

    public static final boolean MV(View view) {
        Point point = new Point();
        ((Activity) view.getContext()).getWindowManager().getDefaultDisplay().getSize(point);
        Rect rect = new Rect(0, 0, point.x, point.y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, new int[2]);
        return view.getLocalVisibleRect(rect);
    }

    @Override // X.InterfaceC869940Xxl
    /* renamed from: SV, reason: merged with bridge method [inline-methods] */
    public final void LJFF(final AbstractC874340YBp abstractC874340YBp) {
        if ((abstractC874340YBp == null || abstractC874340YBp.getItemViewType() == 0 || abstractC874340YBp.getItemViewType() == 7) && abstractC874340YBp.a != 0) {
            if (this.A && this.p1 != null) {
                this.A = false;
                S11(false, false);
            }
            Worker.postMain(new Runnable() { // from class: X.1DZh
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    if (abstractC874340YBp.getAdapterPosition() == -1) {
                        return;
                    }
                    try {
                        if (C2262271DZu.MV(abstractC874340YBp.itemView)) {
                            String str2 = "";
                            C1296850jk8 c1296850jk8 = this.b.P;
                            if (c1296850jk8 != null) {
                                str2 = c1296850jk8.a;
                            }
                            ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
                            if (!str2.isEmpty()) {
                                showVideoMetricsEvent.LJJJIL = str2;
                            }
                            showVideoMetricsEvent.LIZJ = "personal_homepage";
                            showVideoMetricsEvent.LJIJJLI(1010, (Aweme) abstractC874340YBp.a);
                            showVideoMetricsEvent.LJJIZ = this.b.d;
                            if (((Aweme) abstractC874340YBp.a).isStory()) {
                                if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ("personal_homepage")) {
                                    showVideoMetricsEvent.LJJIII = "diary_folder";
                                } else if (((Aweme) abstractC874340YBp.a).getAwemeType() == 2) {
                                    showVideoMetricsEvent.LJJIII = "fast_photo";
                                } else if (((Aweme) abstractC874340YBp.a).getAwemeType() == 0) {
                                    showVideoMetricsEvent.LJJIII = "fast_video";
                                }
                            }
                            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                            if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ((Aweme) abstractC874340YBp.a)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            showVideoMetricsEvent.LJJJJI = str;
                            showVideoMetricsEvent.LJJJJ = iNearbyServiceLIZIZ.getCurrentCityCode();
                            showVideoMetricsEvent.post();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.PrivateFragment$9", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, 300);
        }
    }

    public final void UV(User user) {
        PrivateAdapter privateAdapter;
        if (user != null && (privateAdapter = this.s) != null && this.f4735t != null) {
            MemoriesEntranceType memoriesEntranceType = MemoriesEntranceType.HEADER;
            if (privateAdapter.LLLZIL(memoriesEntranceType)) {
                PrivateAdapter privateAdapter2 = this.s;
                privateAdapter2.getClass();
                int iLLLZLZ = privateAdapter2.LLLZLZ(memoriesEntranceType);
                if (iLLLZLZ >= 0) {
                    privateAdapter2.Q.remove(iLLLZLZ);
                }
                privateAdapter2.notifyDataSetChanged();
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            PrivateAdapter privateAdapter = this.s;
            privateAdapter.o = null;
            privateAdapter.LLLLLLLLLL();
            this.s.setShowFooter(true);
            XV();
            ConcurrentHashMap<String, C10M6> concurrentHashMap = PrivateTabManager.LIZ;
            C10M6 c10m6LIZ = PrivateTabManager.LIZ(this.n);
            if (c10m6LIZ != null && c10m6LIZ.LIZ > 0) {
                Lazy lazy = PrivateAwemeCountManager.LIZ;
                PrivateAwemeCountManager.LJ(this.n, this.s);
                return;
            }
            return;
        }
        this.s.o = this;
        XV();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getParentFragment() != null) {
            this.K = ProfileViewModel.Companion.LIZ(getParentFragment());
        }
        this.P = C1296580jjh.LIZ(requireActivity());
        initArguments();
        String strLIZLLL = C14F6.LIZLLL(10, true);
        if (strLIZLLL != null) {
            C19353610gt.LIZ(1114130, strLIZLLL);
        }
    }

    @Subscribe
    public void onRecentDeleteRestoreEvent(C0FWQ c0fwq) {
        if (c0fwq.LIZIZ.contains(Integer.valueOf(RestoreWorkType.PRIVATE.getValue()))) {
            tryRefreshList();
        }
        if (c0fwq.LIZJ) {
            this.s.LLZLI(0, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Dbf, java.lang.Runnable] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRefreshPrivateAwemeEvent(C2201261Ayn c2201261Ayn) {
        if (!this.x) {
            this.x = true;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "PrivateFragment_onRefreshPrivateAwemeEvent_handler");
            final TransmitHandler transmitHandler2 = transmitHandler;
            final ?? r2 = new Runnable() { // from class: X.1Dbf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.tryRefreshList();
                }
            };
            transmitHandler2.postDelayed(r2, 2000L);
            getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0ApO
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    QmiHandler.removeCallbacks2(transmitHandler2, r2);
                }
            });
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        if (this.s.getItemCount() == 0) {
            this.v.reset();
            InterfaceC19288210Rh interfaceC19288210Rh = this.w;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(10, 0, true);
            }
        }
        this.s.LLLLLLZZ();
        C566650M4e.LIZIZ(10, exc, true);
        C14F5.LIZIZ(10, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), true);
        OV(0, null, exc);
    }

    public final void HV(int i) {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        if (i == 8) {
            View view = this.f4730J;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = this.r;
            if (recyclerView != null) {
                ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (i2 = (layoutParams = (FrameLayout.LayoutParams) layoutParams2).topMargin) != 0) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, 0);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS230S0200000_38(layoutParams, this, 1));
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.start();
                    return;
                }
                return;
            }
            return;
        }
        if (i != 0) {
            return;
        }
        View view2 = this.f4730J;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.f4730J;
        if (view3 == null || this.r == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.10Rl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.f4730J.getVisibility() == 0) {
                    ViewGroup.LayoutParams layoutParams3 = this.a.r.getLayoutParams();
                    if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                        layoutParams4.topMargin = this.a.f4730J.getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.r, layoutParams4);
                    }
                }
            }
        });
    }

    public final boolean WV(final boolean z) {
        if (!isViewValid()) {
            return false;
        }
        C20210913vs.LIZIZ(PageSessionHandleDelay.DEFAULT);
        this.V0 = true;
        if (this.s.getItemCount() == 0) {
            this.v.showLoading();
        }
        boolean zIsLoading = true ^ this.u.isLoading();
        if (TextUtils.isEmpty(this.n)) {
            this.n = AccountProxyService.userService().getCurUserId();
        }
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurSecUserId();
        }
        if (!TextUtils.isEmpty(this.n)) {
            this.S = false;
            CloudAlbumManager cloudAlbumManager = CloudAlbumManager.LIZ;
            cloudAlbumManager.getClass();
            if (CloudAlbumManager.LIZJ()) {
                cloudAlbumManager.LIZLLL(new Function3() { // from class: X.1DaM
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        C2262271DZu c2262271DZu = this.a;
                        boolean z2 = z;
                        List list = (List) obj2;
                        Boolean bool = (Boolean) obj3;
                        int i = C2262271DZu.v1;
                        if (c2262271DZu.isViewValid()) {
                            if (list == null) {
                                c2262271DZu.S = true;
                                DmtToast.makeNegativeToast(c2262271DZu.getActivity(), R.string.__res_0x7f116db3).show();
                            }
                            if (!bool.booleanValue()) {
                                if (z2) {
                                    c2262271DZu.s.showLoadMoreLoading();
                                    c2262271DZu.NV();
                                }
                            } else {
                                List<T> list2 = c2262271DZu.s.mItems;
                                if (list2 != 0) {
                                    list2.clear();
                                    c2262271DZu.x = true;
                                }
                                c2262271DZu.s.o = c2262271DZu;
                            }
                            PrivateAdapter privateAdapter = c2262271DZu.s;
                            privateAdapter.getClass();
                            if (!privateAdapter.LLLZIL(MemoriesEntranceType.LOCAL) && obj != null) {
                                PrivateAdapter.LLZIL();
                            }
                            CollectionsKt__MutableCollectionsKt.removeAll((List) privateAdapter.Q, (Function1) AFLambdaS387S0000000_29.get$arr$(187));
                            if (list != null) {
                                privateAdapter.Q.addAll(list);
                            }
                            privateAdapter.notifyDataSetChanged();
                            c2262271DZu.R = bool.booleanValue();
                            c2262271DZu.v.reset(true);
                            return null;
                        }
                        return null;
                    }
                }, false);
            } else {
                NV();
                return zIsLoading;
            }
        }
        return zIsLoading;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onCloudAlbumSettingsEvent(C091D c091d) {
        boolean z;
        if (!c091d.LIZ) {
            PrivateAdapter privateAdapter = this.s;
            if (privateAdapter != null) {
                final MemoriesEntranceType memoriesEntranceType = MemoriesEntranceType.HEADER;
                if (privateAdapter.LLLZLZ(memoriesEntranceType) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                privateAdapter.Q.clear();
                if (z) {
                    privateAdapter.Q.add(new InterfaceC1389380m9N(memoriesEntranceType) { // from class: X.0GFY
                        public final MemoriesEntranceType LIZ;
                        public final String LIZIZ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, this.LIZIZ};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C0GFY) {
                                return CheckNpe.checkEqual(((C0GFY) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CommonEntranceData:%s,%s", LIZ());
                        }

                        @Override // X.InterfaceC1389380m9N
                        public final MemoriesEntranceType getType() {
                            return this.LIZ;
                        }

                        {
                            Intrinsics.checkNotNullParameter(memoriesEntranceType, "type");
                            this.LIZ = memoriesEntranceType;
                            this.LIZIZ = "";
                        }
                    });
                }
                if (privateAdapter.E) {
                    privateAdapter.Q.add(new C0GFZ(MemoriesEntranceType.RECENT_DELETE));
                }
            }
            this.R = false;
            CloudAlbumManager.LIZ.getClass();
            CloudAlbumManager.LIZ();
        }
        if (this.Q && getUserVisibleHint()) {
            WV(this.x);
        } else {
            this.S = true;
        }
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        if (i > this.s.getItemCount() && i != 0) {
            return;
        }
        this.s.notifyItemRemoved(i);
        if (i > 0) {
            this.s.notifyItemChanged(i - 1);
        }
        if (i < this.s.getBasicItemCount()) {
            this.s.notifyItemChanged(i + 1);
        }
        if (this.s.getBasicItemCount() == 0) {
            if (!SupportRecentDelete.LIZ()) {
                this.v.showEmpty();
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.w;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(10, 0, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onPrivateModelEvent(C1672530tW4 c1672530tW4) {
        if (c1672530tW4.LIZIZ != null && this.s != null) {
            if (C815490Vs8.LIZIZ()) {
                this.H = true;
                C2262431DaA c2262431DaA = (C2262431DaA) this.u.getModel();
                if (c2262431DaA != null) {
                    YV(c1672530tW4.LIZIZ, c2262431DaA);
                }
                if (ProfileTabLongPressPanelExp.LIZ() && isResumed() && this.g1) {
                    this.H = false;
                    TV();
                    this.s.notifyDataSetChanged();
                    return;
                }
                return;
            }
            if (this.s.mItems != null) {
                for (int i = 0; i < this.s.mItems.size(); i++) {
                    Aweme aweme = (Aweme) this.s.mItems.get(i);
                    if (aweme.getAid() != null && aweme.getAid().equals(c1672530tW4.LIZIZ.getAid())) {
                        aweme.setStatus(c1672530tW4.LIZIZ.getStatus());
                        this.s.notifyItemChanged(i);
                        return;
                    }
                }
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) throws JSONException {
        C14F6.LIZIZ(10, true);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = 10;
        c2262751Dag.LIZIZ = 1;
        c2262751Dag.LIZLLL = exc;
        C19293210Tf.LIZ(this, true).LJI(c2262751Dag.LIZ());
        if (!isViewValid()) {
            return;
        }
        CloudAlbumManager.LIZ.getClass();
        if (CloudAlbumManager.LIZJ()) {
            this.s.resetLoadMoreState();
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f116db4).show();
        } else {
            DmtStatusView dmtStatusView = this.v;
            if (dmtStatusView != null) {
                dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
                this.v.showError();
            }
        }
        this.x = true;
        C566650M4e.LIZIZ(10, exc, false);
        C14F5.LIZIZ(10, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), true);
        OV(0, null, exc);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        RecyclerView recyclerView;
        PrivateAdapter privateAdapter;
        super.setUserVisibleHint(z);
        initArguments();
        if (!this.U && z) {
            iQ();
        }
        if (z) {
            if (this.H) {
                if (((Boolean) PrivateTabSelectRefreshCheckResumeSettings.LIZ.getValue()).booleanValue() && !getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    RelationLog.i("private_tab_log", "setUserVisibleHint skip tryRefreshList, not resumed");
                } else {
                    this.H = false;
                    TV();
                    tryRefreshList();
                }
            }
            if (isViewValid() && (recyclerView = this.r) != null && (privateAdapter = this.s) != null && !privateAdapter.G) {
                privateAdapter.G = true;
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.r.findViewHolderForAdapterPosition(i);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1DXP) {
                        C1DXP c1dxp = (C1DXP) viewHolderFindViewHolderForAdapterPosition;
                        c1dxp.q2();
                        LJFF(c1dxp);
                    }
                }
            }
            if (!this.U && (this.S || CloudAlbumManager.LJ())) {
                WV(this.x);
            }
        } else {
            C1332540kfh c1332540kfh = this.p1;
            if (c1332540kfh != null) {
                c1332540kfh.LIZIZ();
            }
            C14F5.LIZJ(10, true);
            C14F6.LIZIZ(10, true);
        }
        C1DY8.LIZ().LIZJ = false;
        PrivateAdapter privateAdapter2 = this.s;
        if (privateAdapter2 != null) {
            privateAdapter2.f12697J = this.N;
        }
        this.U = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(sticky = true)
    public void onVideoEvent(C21629419e5 c21629419e5) {
        Collection collection;
        C2262431DaA c2262431DaA;
        Aweme aweme;
        PrivateAdapter privateAdapter;
        int i = c21629419e5.LIZ;
        if ((i != 15 && i != 2 && i != 13 && i != 21 && i != 58) || !isViewValid()) {
            return;
        }
        int i2 = -1;
        int i3 = 0;
        if (i != 2) {
            if (i != 15) {
                if (i == 21) {
                    Object obj = c21629419e5.LIZIZ;
                    if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && 10 == c21629419e5.LJI) {
                        int iLJIJ = this.s.LJIJ(aweme.getAid());
                        CloudAlbumManager.LIZ.getClass();
                        if (CloudAlbumManager.LIZJ() && (privateAdapter = this.s) != null) {
                            iLJIJ += privateAdapter.Q.size();
                        }
                        if (iLJIJ != -1 && (this.r.getLayoutManager() instanceof C0M4D) && RV(this.r, iLJIJ)) {
                            EventBusWrapper.post(new C10QY(true));
                            ((C0M4D) this.r.getLayoutManager()).scrollToPositionWithOffset(iLJIJ, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ((Aweme) c21629419e5.LIZIZ);
            if (awemeLLIIIZ == null || !PrivacyPermissionService.LIZIZ.LIZ(awemeLLIIIZ) || C1D09.LIZIZ.LIZ().LJIIIIZZ(awemeLLIIIZ) || (c2262431DaA = (C2262431DaA) this.u.getModel()) == null) {
                return;
            }
            this.H = true;
            YV(awemeLLIIIZ, c2262431DaA);
            return;
        }
        String str = (String) c21629419e5.LIZIZ;
        if (!isViewValid() || TextUtils.isEmpty(str)) {
            return;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (C21629519e6.LJJIII(awemeById) && c21629419e5.LJIJJLI != null) {
            PrivateAdapter privateAdapter2 = this.s;
            List<T> list = privateAdapter2.mItems;
            if (!TextUtils.isEmpty(str) && (collection = privateAdapter2.mItems) != null) {
                int size = collection.size();
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    if (TextUtils.equals(((Aweme) privateAdapter2.mItems.get(i3)).getAid(), str)) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
            }
            list.set(i2, c21629419e5.LJIJJLI);
            this.s.setData(list);
            return;
        }
        Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str);
        AbsPostAwemeModel absPostAwemeModel = (AbsPostAwemeModel) this.u.getModel();
        absPostAwemeModel.LJIILL(awemeLJIIJJI, this.n);
        absPostAwemeModel.LJIJJ(awemeLJIIJJI, c21629419e5.LJIILJJIL, c21629419e5.LJIILIIL);
        if (!SupportRecentDelete.LIZ() || awemeById == null || !PrivacyPermissionService.LIZIZ.LIZ(awemeById) || awemeById.getStatus() == null || awemeById.getStatus().enableSoftDelete != 1) {
            return;
        }
        this.L0 = true;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(awemeById);
        this.s.LLZLI(this.b1 + 1, arrayList);
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        OV(1, list, null);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType visibleChangeType) {
        this.g1 = z;
        InterfaceC19450710wY interfaceC19450710wY = this.f4732X;
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.LJ(z);
        }
    }

    public static boolean PV(Aweme aweme, C2262431DaA c2262431DaA) {
        if (c2262431DaA.getData() != null && c2262431DaA.getData().getSharedStory() && !C21629519e6.LJJJZ(aweme)) {
            return true;
        }
        return false;
    }

    public final void S11(boolean z, boolean z2) {
        Task.delay(100L).continueWith(new AContinuationS2S0120000_48(this, z, z2, 0), Task.UI_THREAD_EXECUTOR);
    }

    public final void IV(int i, boolean z) {
        if (i > 0 && i != this.H0 && IPadMultiScreenDelegate.INSTANCE.LJI(this)) {
            this.H0 = i;
            this.Z = UnitUtils.px2dp(i);
            IPadUIService.LIZ.getInstance().LIZLLL(this.r, z);
        }
    }

    public static boolean RV(RecyclerView recyclerView, int i) {
        int screenHeight;
        View viewFindViewByPosition = recyclerView.getLayoutManager().findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            return true;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, iArr);
        Activity activity = (Activity) recyclerView.getContext();
        if (activity != null) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            screenHeight = displayMetrics.heightPixels;
        } else {
            screenHeight = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        }
        int i2 = screenHeight - iArr[1];
        if (viewFindViewByPosition.getHeight() <= 0 || (i2 * 1.0f) / viewFindViewByPosition.getHeight() <= 0.4f) {
            return true;
        }
        return false;
    }

    public final void YV(Aweme aweme, C2262431DaA c2262431DaA) {
        if (aweme == null || this.s == null || aweme.getStatus() == null || !PrivacyPermissionService.LIZIZ.LIZ(aweme) || C1D09.LIZIZ.LIZ().LJIIIIZZ(aweme)) {
            return;
        }
        if (C21629519e6.LJJIII(aweme) && PV(aweme, c2262431DaA)) {
            if (this.s.mItems != null) {
                int i = 0;
                while (true) {
                    if (i >= this.s.mItems.size()) {
                        break;
                    }
                    Aweme aweme2 = (Aweme) this.s.mItems.get(i);
                    if (C21629519e6.LJJIII(aweme2)) {
                        if (aweme2 != null) {
                            if (i >= 0 && aweme2.getCreateTime() <= aweme.getCreateTime()) {
                                this.s.mItems.set(i, aweme);
                                this.u.onItemChanged(i);
                                return;
                            }
                            return;
                        }
                    } else {
                        i++;
                    }
                }
            }
            c2262431DaA.LJJIIZI(aweme, PV(aweme, c2262431DaA));
            return;
        }
        c2262431DaA.LJJIIZI(aweme, PV(aweme, c2262431DaA));
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List<Aweme> list, int i) {
        if (!isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        if (this.s.LLLZLL() == 0) {
            this.s.setData(list);
            this.v.setVisibility(4);
        } else {
            this.s.notifyItemInserted(i);
            RecyclerView recyclerView = this.r;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new ARunnableS384S0100000_48(this, 24));
            }
        }
        InterfaceC19288210Rh interfaceC19288210Rh = this.w;
        if (interfaceC19288210Rh != null) {
            interfaceC19288210Rh.LJ(10, 0, false);
        }
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        C564690Lya c564690Lya;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("uid", str);
        arguments.putString("sec_user_id", str2);
        try {
            setArguments(arguments);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pri3", "sauid2bun", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if ((!TextUtils.equals(this.n, str) && !TextUtils.equals(this.o, str2)) || ((c564690Lya = this.u) != null && !c564690Lya.isBindView())) {
            this.x = true;
            this.u.unBindModel();
            this.u.bindModel(new C2262431DaA(AwemeListFragment.AwemeListCategory.PrivateAweme, str, str2));
            this.u.mView = this;
        }
        this.n = str;
        this.o = str2;
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        InterfaceC19288210Rh interfaceC19288210Rh;
        OV(1, list, null);
        if (isViewValid()) {
            this.s.resetLoadMoreState();
            PrivateAdapter privateAdapter = this.s;
            if (z && !privateAdapter.H) {
                privateAdapter.H = z;
                privateAdapter.notifyDataSetChanged();
            } else {
                privateAdapter.H = z;
            }
            if (this.s.getItemCount() == 0) {
                if (!CollectionUtils.isEmpty(list)) {
                    InterfaceC19288210Rh interfaceC19288210Rh2 = this.w;
                    if (interfaceC19288210Rh2 != null) {
                        interfaceC19288210Rh2.LJ(10, 0, false);
                    }
                } else if (!z && (interfaceC19288210Rh = this.w) != null) {
                    interfaceC19288210Rh.LJ(10, 0, true);
                }
            }
            this.s.LLLLZI(list);
            this.u1 = z;
            if (this.s.getBasicItemCount() == 0 && !z && this.v.isLoading()) {
                showEmptyView();
            } else if (CollectionUtils.isEmpty(list) && z && !this.G && !this.C) {
                loadMore();
            } else if (!CollectionUtils.isEmpty(list)) {
                this.v.reset(true);
            }
            handleHasMore(z);
            C14F5.LIZLLL(10, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0G80] */
    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) throws JSONException {
        int size;
        boolean z2;
        int i;
        InterfaceC19288210Rh interfaceC19288210Rh;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult mUserId: ");
        sb.append(this.n);
        StringBuilderCache.release(sb);
        Lazy lazy = PandaLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRefreshResult mSecUserId: ");
        sb2.append(this.o);
        StringBuilderCache.release(sb2);
        if (Lists.isEmpty(list)) {
            size = 0;
        } else {
            size = list.size();
        }
        C14F6.LIZJ(10, true).LJII(size);
        C14F6.LJFF(10, size, true);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = 10;
        c2262751Dag.LIZIZ = 1;
        c2262751Dag.LJ = size;
        C19293210Tf.LIZ(this, true).LJII(c2262751Dag.LIZ());
        ?? model = this.u.getModel();
        if (model.getData() != null && ((FeedItemList) model.getData()).getSharedStory()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.s.M = z2;
        Iterator<Aweme> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Aweme next = it.next();
            if (C21629519e6.LJJIII(next) && PV(next, (C2262431DaA) this.u.getModel())) {
                this.M = true;
                break;
            }
            this.M = false;
        }
        OV(1, list, null);
        if (isViewValid()) {
            if (getTag() != null && (str = this.n) != null && str.equals(C1351660lAX.LIZIZ) && getTag().endsWith(Integer.toString(0))) {
                long j = C1351660lAX.LIZ;
                if (j > 0) {
                    Task.callInBackground(new ACallableS1S1000100_10(C1351660lAX.LIZJ, j, 2));
                    C1351660lAX.LIZ = 0L;
                    C1351660lAX.LIZIZ = null;
                    C1351660lAX.LIZJ = "";
                }
            }
            this.A = true;
            this.v.reset(true);
            this.s.resetLoadMoreState();
            PrivateAdapter privateAdapter = this.s;
            if (z && !privateAdapter.H) {
                privateAdapter.H = z;
                privateAdapter.notifyDataSetChanged();
            } else {
                privateAdapter.H = z;
            }
            User user = this.f4734m;
            if (user == null) {
                i = 0;
            } else {
                i = user.newFriendType;
            }
            ZV(i, this.n, list);
            PrivateAdapter privateAdapter2 = this.s;
            privateAdapter2.getClass();
            if (privateAdapter2.LLZLL(MemoriesEntranceType.LOCAL) + privateAdapter2.LLZLL(MemoriesEntranceType.CLOUD) > 0) {
                this.s.LLLLZI(list);
            } else {
                this.s.setData(list);
            }
            this.V0 = false;
            if (!list.isEmpty() && (interfaceC19288210Rh = this.w) != null) {
                interfaceC19288210Rh.LJ(10, 0, false);
            }
            this.u1 = z;
            handleHasMore(z);
            C14F5.LIZLLL(10, true);
            InterfaceC19288210Rh interfaceC19288210Rh2 = this.w;
            if (interfaceC19288210Rh2 != null) {
                list.size();
                interfaceC19288210Rh2.LIZLLL();
            }
        }
        Fw();
        C20175513qA.LIZ().LIZIZ(1);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1332570kfk c1332570kfk;
        C0XZ2 value;
        super.onViewCreated(view, bundle);
        if (this.s == null) {
            this.s = new PrivateAdapter(getActivity(), this, this, this.L0);
        }
        this.s.G = false;
        this.r.setOverScrollMode(2);
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(getActivity(), 3, 0);
        this.f4735t = wrapGridLayoutManager;
        this.r.setLayoutManager(wrapGridLayoutManager);
        this.r.addItemDecoration(new C0E5G((int) UIUtils.dip2Px(getContext(), 1.0f)));
        LiveData<C0XZ2> liveDataLJJI = null;
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            this.r.addOnScrollListener(c1332570kfk);
        } else {
            c1332570kfk = null;
        }
        RecyclerView recyclerView = this.r;
        this.p1 = new C1332540kfh(recyclerView, c1332570kfk);
        this.r = C2263821DcP.LIZIZ.LJIIIIZZ(recyclerView, this);
        FpsMonitorFactory.LIZ("my_profile").startRecyclerView(this.r);
        this.r.setAdapter(this.s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.r.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.112P
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C14F6.LIZJ(10, true).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.r.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        this.r.setPadding(0, 0, 0, this.p);
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().LJIILJJIL()) {
            if (getActivity() != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(getActivity())) != null) {
                liveDataLJJI.observe(getViewLifecycleOwner(), new AObjectS183S0100000_48(this, 76));
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1DWX
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    if (this.a.Z != breakPointUpdate.getHorizontalBreakPoint().LIZ) {
                        this.a.Z = breakPointUpdate.getHorizontalBreakPoint().LIZ;
                        IPadUIService.LIZ.getInstance().LIZLLL(this.a.r, true);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.f4733Y = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
            InterfaceC19450710wY interfaceC19450710wYLJIIJJI = companion.getInstance().LJIIJJI();
            this.f4732X = interfaceC19450710wYLJIIJJI;
            if (interfaceC19450710wYLJIIJJI != null) {
                interfaceC19450710wYLJIIJJI.LIZ(this.r, new AObjectS327S0100000_38(this, 27));
            }
            if (liveDataLJJI != null && (value = liveDataLJJI.getValue()) != null) {
                IV(value.LIZ, false);
            }
            if (this.H0 <= 0) {
                companion.getInstance().LIZLLL(this.r, false);
            }
        }
        C564690Lya c564690Lya = this.u;
        c564690Lya.mView = this;
        c564690Lya.LJJJJL(this);
        String str = this.n;
        String str2 = this.o;
        this.u.unBindModel();
        this.u.bindModel(new C2262431DaA(AwemeListFragment.AwemeListCategory.PrivateAweme, str, str2));
        if (this.z || this.c) {
            tryRefreshList();
        }
        Fw();
    }

    public final void ZV(int i, String str, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2) != null && ((Aweme) list.get(i2)).getAuthor() != null && TextUtils.equals(((Aweme) list.get(i2)).getAuthorUid(), str)) {
                ((Aweme) list.get(i2)).getAuthor().newFriendType = i;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0G80] */
    public final void OV(int i, List<Aweme> list, Exception exc) {
        String strLIZIZ;
        String str;
        final HashMap map = new HashMap();
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        final int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        final String strLJJIJ = privacyPermissionService.LJJIJ(exc);
        if (exc != null) {
            strLIZIZ = privacyPermissionService.LJJI(exc);
        } else if (this.u.getModel() != 0 && this.u.getModel().getData() != null && ((FeedItemList) this.u.getModel().getData()).getExtra() != null) {
            strLIZIZ = ((FeedItemList) this.u.getModel().getData()).getExtra().LIZIZ();
        } else {
            strLIZIZ = null;
        }
        map.put("log_id", strLIZIZ);
        if (i == 1) {
            if (list != null && !list.isEmpty()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("is_empty_list", str);
        }
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(i, "awe_private_tab_request_result", null, new Function1() { // from class: X.1DCT
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = iLJJIIZI;
                String str2 = strLJJIJ;
                Map<String, String> map2 = map;
                C821320W3r c821320W3r = (C821320W3r) obj;
                int i3 = C2262271DZu.v1;
                c821320W3r.LJ = i2;
                c821320W3r.LJFF = str2;
                c821320W3r.LJI = map2;
                return null;
            }
        }));
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 c10p5, boolean z, int i) {
        User user;
        super.vV(c10p5, z, i);
        Object obj = c10p5.LJIJ;
        if (obj instanceof C10UV) {
            this.W = (C10UV) obj;
        }
        if (c10p5.LIZ && z && (user = c10p5.LIZIZ) != null) {
            String uid = user.getUid();
            String secUid = c10p5.LIZIZ.getSecUid();
            Bundle bundle = new Bundle();
            int i2 = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            this.p = C14HE.LJ(activity);
            bundle.putInt("type", i);
            bundle.putString("uid", uid);
            bundle.putString("sec_user_id", secUid);
            bundle.putBoolean("is_my_profile", true);
            bundle.putBoolean("should_refresh_on_init_data", false);
            setArguments(bundle);
            this.N = c10p5.LJIIL;
            this.d = c10p5.LIZLLL;
            this.w = c10p5.LJIJI;
            RecyclerView recyclerView = this.r;
            if (recyclerView != null) {
                recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 12);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a99, true);
        RecyclerView.RecycledViewPool recycledViewPool = null;
        if (viewLJII == null) {
            return null;
        }
        this.r = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.ihw);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.u0h);
        this.I = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.y_j_res_0x7f0aa505);
        this.D = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.zaq);
        RecyclerView recyclerView = this.r;
        if (recyclerView instanceof FpsRecyclerView) {
            ((FpsRecyclerView) recyclerView).setLabel("profile_list");
        }
        this.r.setItemViewCacheSize(15);
        if (this.r.getItemAnimator() != null) {
            this.r.getItemAnimator().setAddDuration(0L);
            this.r.getItemAnimator().setChangeDuration(0L);
            this.r.getItemAnimator().setRemoveDuration(0L);
            if (this.r.getItemAnimator() instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) this.r.getItemAnimator()).setSupportsChangeAnimations(false);
            }
        }
        this.v = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.uje);
        if (getContext() != null) {
            this.y = DmtStatusView.Builder.createDefaultBuilder(getContext());
            DmtTextView dmtTextViewJV = JV(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewJV, new ACListenerS84S0100000_48(this, 35));
            this.y.setErrorView(dmtTextViewJV);
            VV();
            DmtStatusView dmtStatusView = this.v;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                this.v.setBuilder(this.y);
            }
        }
        RecyclerView recyclerView2 = this.r;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            recycledViewPool = (RecyclerView.RecycledViewPool) ((MediaRecycledViewPoolViewModel) ViewModelProviders.of(activity).get(MediaRecycledViewPoolViewModel.class)).a.getValue();
        }
        recyclerView2.setRecycledViewPool(recycledViewPool);
        this.r.addOnScrollListener(new ASListenerS34S0100000_48(this, 7));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.r, new View.OnTouchListener() { // from class: X.1Dbh
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i = C2262271DZu.v1;
                return false;
            }
        });
        return viewLJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v70, types: [X.0G80] */
    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String aid;
        long followerCount;
        long followerCount2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick \tlabel= ");
        sb.append(str);
        sb.append("\taweme = ");
        if (aweme == null) {
            aid = null;
        } else {
            aid = aweme.getAid();
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        Lazy lazy = PandaLog.LIZ;
        if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && getActivity() != null) {
            C2262431DaA c2262431DaA = (C2262431DaA) this.u.getModel();
            C562600LvD.LIZ = c2262431DaA;
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            C1DXG.LIZ.getClass();
            if (C1DXG.LIZ(10, aweme, true)) {
                Context context = getContext();
                AObjectS336S0200000_28 aObjectS336S0200000_28 = new AObjectS336S0200000_28(this, aweme, 1);
                Intrinsics.checkNotNullParameter(context, "context");
                CleanDeletedAwemeDialog cleanDeletedAwemeDialog = new CleanDeletedAwemeDialog(context);
                cleanDeletedAwemeDialog.setAweme(aweme);
                cleanDeletedAwemeDialog.setConfirmCallBack(aObjectS336S0200000_28);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(cleanDeletedAwemeDialog);
                return;
            }
            if (aweme.isStory() && TextUtils.equals(str, "personal_homepage")) {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().LJ();
            }
            Bundle bundle = new Bundle();
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putString(Scene.SCENE_SERVICE, this.P.a);
            bundle.putBoolean("need_merge_forward", PV(aweme, c2262431DaA));
            ProfileDetailParam profileDetailParam = new ProfileDetailParam();
            boolean z = C018C.LIZ;
            if (z) {
                FeedItemList feedItemList = (FeedItemList) this.u.getModel().getData();
                profileDetailParam.setAid(aweme.getAid());
                profileDetailParam.setFrom("from_profile_self");
                profileDetailParam.setVideoType(10);
                profileDetailParam.setUid(this.n);
                profileDetailParam.setSecUid(this.o);
                profileDetailParam.setEnterMethodValue(null);
                profileDetailParam.setLikeEnterMethod(null);
                profileDetailParam.setContentSource(null);
                profileDetailParam.setEventRefer(str);
                profileDetailParam.setPreviousPage(null);
                profileDetailParam.setPreviousPagePosition(null);
                profileDetailParam.setTabName(this.d);
                profileDetailParam.setEnterFromRequestId(null);
                profileDetailParam.setFeedsAwemeId(null);
                profileDetailParam.setProfileEventMapJson(this.L);
                profileDetailParam.setFromPostList(false);
                if (!TextUtils.isEmpty(null)) {
                    profileDetailParam.setFromGroupId(null);
                }
                if (feedItemList != null && feedItemList.getLogPb() != null) {
                    profileDetailParam.setmImprId(feedItemList.getLogPb().getImprId());
                }
                if (getArguments() != null) {
                    profileDetailParam.setFromRecommendCardImprOrder(getArguments().getInt("impl_order_from_recommend_card", -1));
                    User user = this.f4734m;
                    if (user == null) {
                        followerCount2 = 0;
                    } else {
                        followerCount2 = user.getFollowerCount();
                    }
                    profileDetailParam.setFansCountFromRecommendCard(followerCount2);
                    profileDetailParam.setReasonFromRecommendCard(getArguments().getString("previous_recommend_reason"));
                    profileDetailParam.setEnterFromRequestId(null);
                }
            } else {
                bundle.putString("id", aweme.getAid());
                bundle.putString("video_from", "from_profile_self");
                bundle.putInt("video_type", 10);
                bundle.putString("userid", this.n);
                bundle.putString("sec_userid", this.o);
                bundle.putString("enter_method", null);
                bundle.putString("like_enter_method", null);
                bundle.putString("content_source", null);
                bundle.putString("refer", str);
                bundle.putString("previous_page", null);
                bundle.putString("extra_previous_page_position", null);
                bundle.putString("tab_name", this.d);
                bundle.putString("enter_from_request_id", null);
                bundle.putString("feeds_aweme_id", null);
                bundle.putString("event_map_json", this.L);
                bundle.putInt("from_post_list", 0);
                if (!TextUtils.isEmpty(null)) {
                    bundle.putString("from_group_id", null);
                }
                FeedItemList data = c2262431DaA.getData();
                if (data != null && data.getLogPb() != null) {
                    bundle.putString("impr_id", data.getLogPb().getImprId());
                }
                if (getArguments() != null) {
                    bundle.putInt("impl_order_from_recommend_card", getArguments().getInt("impl_order_from_recommend_card", -1));
                    User user2 = this.f4734m;
                    if (user2 == null) {
                        followerCount = 0;
                    } else {
                        followerCount = user2.getFollowerCount();
                    }
                    bundle.putLong("fans_count_from_recommend_card", followerCount);
                    bundle.putString("enter_from_request_id", null);
                    bundle.putString("previous_recommend_reason", getArguments().getString("previous_recommend_reason"));
                }
            }
            profileDetailParam.setProfileToFeedDetailParam(new ProfileToFeedDetailParam());
            C894603Uv.LIZ(getParentFragment(), profileDetailParam);
            bundle.putSerializable("profile_to_feed_detail_param", profileDetailParam.getProfileToFeedDetailParam());
            DetailFeedManager.LIZJ(getActivity());
            C20123413hl.LJ(str);
            if (view == null) {
                if (z) {
                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.buildRoute(getActivity());
                    detailFeedRouterBuildRoute.feedParam(profileDetailParam);
                    detailFeedRouterBuildRoute.addDetailPageReporter(str, profileDetailParam.getFrom(), new HashMap());
                    detailFeedRouterBuildRoute.withParam(bundle);
                    detailFeedRouterBuildRoute.open();
                } else {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.open();
                }
            } else {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                User user3 = this.f4734m;
                if (user3 != null && user3.isCanShowFollowGuide() && C2397141Ilx.LIZIZ.LJJLI(C16EO.LIZLLL(this.f4734m))) {
                    C20106413f1 c20106413f1 = C20106413f1.LIZ;
                }
                if (z) {
                    DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.buildRoute(getActivity());
                    detailFeedRouterBuildRoute2.feedParam(profileDetailParam);
                    detailFeedRouterBuildRoute2.addDetailPageReporter(str, profileDetailParam.getFrom(), new HashMap());
                    detailFeedRouterBuildRoute2.withParam(bundle);
                    detailFeedRouterBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                    detailFeedRouterBuildRoute2.open();
                } else {
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
                    smartRouteBuildRoute2.withParam(bundle);
                    smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                    smartRouteBuildRoute2.open();
                }
            }
            VideoPreLoadHelper.LIZ(aweme);
            C19893212lj.LJI(str);
            C1289590jYQ.LJIIIIZZ();
        }
    }
}
