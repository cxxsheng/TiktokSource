package X;

import Y.ACListenerS84S0100000_48;
import Y.ACallableS1S1000100_10;
import Y.AConsumerS125S0100000_38;
import Y.AContinuationS2S0120000_48;
import Y.AObjectS516S0100000_38;
import Y.AObjectS525S0100000_48;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS384S0100000_48;
import Y.ASListenerS34S0100000_48;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.favorites.impl.FavoritesServiceImpl;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.profile.favorites.IFavoritesService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.MockProfileSetting;
import com.ss.android.ugc.aweme.profile.tab.ui.ProfileDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1DZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2262291DZw extends AbstractC2262411Da8 implements C0XH9<Aweme>, C10OS, IProfileSubTabVisibleListener {
    public static final /* synthetic */ int U = 0;
    public DmtStatusView.Builder A;
    public boolean B;
    public String D;
    public String E;
    public JSONObject F;
    public boolean G;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4739J;
    public String K;
    public C143Q L;
    public C1296850jk8 M;
    public final TransmitHandler N;

    /* renamed from: O, reason: collision with root package name */
    public C2261681DXn f4740O;
    public C1332540kfh P;
    public boolean Q;
    public Boolean R;
    public Disposable S;
    public Boolean T;
    public User q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4741t;
    public int u;
    public RecyclerView v;
    public C2262911Daw w;
    public InterfaceC19288210Rh y;
    public final C2262491DaG x = new C2262491DaG(new AObjectS516S0100000_38(this, 17));
    public boolean z = true;
    public boolean C = true;
    public boolean H = false;
    public boolean I = false;

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
    }

    @Override // X.InterfaceC19280410Oh
    public final void LJIJJ(Aweme aweme) {
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        return null;
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/deprecated/OldCollectTabFragment";
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OldCollectTabFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final void hh() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onDelete(C083W c083w) {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1334200kiN
    public final void ow(int i) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC19280410Oh
    public final void yf() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.z;
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.Q;
    }

    public final void KV() {
        C1332540kfh c1332540kfh = this.P;
        if (c1332540kfh != null) {
            c1332540kfh.LIZIZ();
        }
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return LJJI();
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        return DuxUnitExtensionKt.dp2px(CameraPositionSearchWaitTime.DEFAULT);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1512505pI
    public final void loadMore() {
        loadMore(3);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final void preload() {
        loadMore(1);
    }

    static {
        UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 124.0f);
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        tryRefreshList();
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.v;
    }

    @Override // X.InterfaceC2262781Daj
    public final void LLIFFJFJJ() {
        RecyclerView recyclerView;
        if (isViewValid() && (recyclerView = this.v) != null && recyclerView.getChildCount() > 0) {
            this.v.scrollToPosition(0);
        }
    }

    public final void MV() {
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn != null) {
            c2261681DXn.S = false;
            c2261681DXn.f4729Y = true;
            c2261681DXn.notifyDataSetChanged();
        }
        C2261681DXn c2261681DXn2 = this.f4740O;
        c2261681DXn2.R = false;
        c2261681DXn2.f4729Y = true;
        c2261681DXn2.notifyDataSetChanged();
        this.f4740O.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.1Db3
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (this.LIZ.f4740O.getBasicItemViewType(i) == 12) {
                    return getSpanCount();
                }
                return 1;
            }
        };
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C2261681DXn c2261681DXn;
        if (!isViewValid() || (c2261681DXn = this.f4740O) == null || c2261681DXn.getItemCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn != null) {
            c2261681DXn.onDestroy();
        }
        C14F5.LJ(16, this.G);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            S11(false, true);
        }
        if (this.I) {
            tryRefreshList();
            this.I = false;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        try {
            C2261681DXn c2261681DXn = this.f4740O;
            if (c2261681DXn != null) {
                c2261681DXn.notifyDataSetChanged();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "ost", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn != null) {
            c2261681DXn.showLoadMoreLoading();
        }
        C14F5.LJFF(16, 4, this.G);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        onShowLoading();
        C14F5.LJFF(16, 1, this.G);
    }

    public C2262291DZw() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OldCollectTabFragment_<init>_mHandlerCollect");
        this.N = transmitHandler;
        this.f4740O = null;
        this.Q = false;
        this.T = null;
    }

    public final boolean IV() {
        boolean z;
        if (this.R == null) {
            IFavoritesService iFavoritesServiceLIZ = FavoritesServiceImpl.LIZ();
            if (iFavoritesServiceLIZ != null && iFavoritesServiceLIZ.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            this.R = Boolean.valueOf(z);
        }
        if (!this.R.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        if (!isViewValid()) {
            return;
        }
        if (getUserVisibleHint() && DynamicCoverSettings.shouldUseDynamicCover(getContext()) && NetworkStateManager.getInstance().LIZ()) {
            S11(false, false);
        } else {
            KV();
        }
        if (getUserVisibleHint()) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            RecyclerView recyclerView = this.v;
            c2261691DXo.getClass();
            C2261691DXo.LJIILL(recyclerView);
        }
    }

    public final void NV() {
        C2262441DaB c2262441DaB;
        C2262491DaG c2262491DaG = this.x;
        if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null && c2262441DaB.LJJIJL()) {
            String strLJJIIJ = this.x.b.LJJIIJ();
            if (TextUtils.isEmpty(strLJJIIJ)) {
                strLJJIIJ = getString(R.string.__res_0x7f116ebb);
            }
            this.f4740O.LLZILL(strLJJIIJ);
            this.f4740O.setShowFooter(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2262491DaG c2262491DaG = this.x;
        if (c2262491DaG != null) {
            c2262491DaG.c = null;
            C2262441DaB c2262441DaB = c2262491DaG.b;
            if (c2262441DaB != null) {
                c2262441DaB.clearNotifyListener(c2262491DaG);
            }
            c2262491DaG.b = null;
        }
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn != null) {
            c2261681DXn.clearData();
            this.f4740O.onDestroy();
        }
        C143Q c143q = this.L;
        if (c143q != null) {
            c143q.dispose();
            this.L = null;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        if (getUserVisibleHint()) {
            KV();
        }
        try {
            if (isViewValid()) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                RecyclerView recyclerView = this.v;
                c2261691DXo.getClass();
                C2261691DXo.LIZJ(recyclerView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "opau", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        C14F5.LIZJ(16, this.G);
        C14F6.LIZIZ(16, this.G);
    }

    public final void onShowLoading() {
        C2261681DXn c2261681DXn;
        if (WeakNetUISwitchABNew.LIZ()) {
            this.N.postDelayed(new ARunnableS363S0100000_27(this, 83), PageSessionHandleDelay.DEFAULT);
        }
        C2261681DXn c2261681DXn2 = this.f4740O;
        if (c2261681DXn2 != null) {
            if (c2261681DXn2.getItemCount() == 0 || ((c2261681DXn = this.f4740O) != null && c2261681DXn.R)) {
                this.l.showLoading();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        if (getUserVisibleHint()) {
            KV();
        }
        try {
            if (isViewValid()) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                RecyclerView recyclerView = this.v;
                c2261691DXo.getClass();
                C2261691DXo.LIZJ(recyclerView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "osto", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        super.onStop();
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        boolean z;
        FeedItemList data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData(), type is 16, mAwemeAdapter null is ");
        if (this.f4740O == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1DZ7.LIZ(StringBuilderCache.release(sb));
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn == null) {
            return;
        }
        c2261681DXn.resetLoadMoreState();
        this.f4740O.clearData();
        this.z = true;
        C2262441DaB c2262441DaB = this.x.b;
        if (c2262441DaB != null && (data = c2262441DaB.getData()) != null) {
            data.setMaxCursor(0L);
            data.setItems(null);
            data.setHasMore(0);
        }
        C143Q c143q = this.L;
        if (c143q != null) {
            c143q.LIZ();
        }
        C2262491DaG c2262491DaG = this.x;
        if (c2262491DaG != null) {
            c2262491DaG.c = null;
        }
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null && !dmtStatusView.isReset()) {
            this.l.reset();
        }
    }

    public final void initArguments() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("uid");
            string2 = arguments.getString("sec_user_id");
            this.E = arguments.getString("event_map_json");
            this.B = arguments.getBoolean("should_refresh_on_init_data", false);
            boolean z = arguments.getBoolean("is_as_profile_sub_tab", false);
            this.f4739J = z;
            if (z) {
                this.G = arguments.getBoolean("is_my_profile", false);
            }
        } else {
            string = null;
            string2 = null;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BasePandaFragment) {
            this.F = ((BasePandaFragment) parentFragment).e;
        }
        JSONObject jSONObject = this.F;
        if ((jSONObject == null || jSONObject.length() == 0) && !TextUtils.isEmpty(this.E)) {
            try {
                this.F = new JSONObject(this.E);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "inarg1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(string)) {
            this.r = string;
        }
        if (!TextUtils.isEmpty(string2)) {
            this.s = string2;
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadEmpty() {
        C14F6.LIZIZ(16, this.G);
        if (!isViewValid()) {
            return;
        }
        MV();
        C14F5.LIZLLL(16, this.G);
        C2262441DaB c2262441DaB = this.x.b;
        if (c2262441DaB != null && c2262441DaB.isHasMore()) {
            loadMore(3);
        }
        this.l.setLoadSucceed();
        if (c2262441DaB != null && !c2262441DaB.isHasMore()) {
            if (!CollectionUtils.isEmpty(this.f4740O.mItems)) {
                this.f4740O.clearData();
            }
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
                this.l.showEmpty();
            }
            this.f4740O.setShowFooter(false);
            this.f4740O.notifyDataSetChanged();
            InterfaceC19288210Rh interfaceC19288210Rh = this.y;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(16, 0, true);
            }
        }
    }

    @Override // X.AbstractC2262411Da8, X.C10S6
    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            ALog.d("Net_Diag", "Collect Tab show net error toast.");
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
                this.l.showError();
            }
            this.z = true;
            return false;
        }
        onShowLoading();
        boolean z = !this.x.isLoading();
        if (this.G) {
            if (TextUtils.isEmpty(this.r)) {
                this.r = AccountProxyService.userService().getCurUserId();
            }
            if (TextUtils.isEmpty(this.s)) {
                this.s = AccountProxyService.userService().getCurSecUserId();
            }
        }
        if (!TextUtils.isEmpty(this.r)) {
            if (this.G) {
                C566650M4e.LIZJ(16, 0, false);
            }
            C566650M4e.LIZ(16, this.r);
            C14F6.LJ(16, android.R.bool.config_showDefaultEmergency, this.G);
            this.x.LIZ(1);
            this.z = false;
            if (this.L == null) {
                C143Q c143qLIZ = C143R.LIZ(this.v, this.f4740O, 18);
                this.L = c143qLIZ;
                this.f4740O.V = c143qLIZ;
            }
            LIZLLL();
            JV(false);
        }
        return z;
    }

    @Override // X.AbstractC2262411Da8
    public final void HV(boolean z) {
        this.B = z;
    }

    @Subscribe
    public void onUserCollectEvent(C1341480ku7 c1341480ku7) {
        this.I = true;
    }

    @Subscribe
    public void onColFolderStateChange(C0X7S c0x7s) {
        JV(true);
    }

    @Subscribe
    public void onDynamicEvent(C10T4 c10t4) {
        if (c10t4.LIZ == 0) {
            S11(true, false);
        } else {
            KV();
        }
    }

    @Subscribe
    public void onFollowStatusUpdate(FollowStatus followStatus) {
        C2261681DXn c2261681DXn;
        if (isViewValid() && (c2261681DXn = this.f4740O) != null) {
            c2261681DXn.LLLZIIL(followStatus);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            C2261681DXn c2261681DXn = this.f4740O;
            c2261681DXn.o = null;
            c2261681DXn.LLLLLLLLLL();
            this.f4740O.setShowFooter(true);
            NV();
            return;
        }
        this.f4740O.o = this;
        NV();
    }

    @Subscribe
    public void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        if (C2263821DcP.LIZIZ.LJIIJJI(c2263631Dc6.LIZ)) {
            EventBusWrapper.cancelEventDelivery(c2263631Dc6);
            tryRefreshList();
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemChanged(int i) {
        C2261681DXn c2261681DXn;
        if (isViewValid() && (c2261681DXn = this.f4740O) != null) {
            c2261681DXn.notifyItemChanged(c2261681DXn.LLLZIL() + i);
        }
    }

    public final void JV(boolean z) {
        if (z) {
            this.T = null;
        }
        if (IV() && this.T == null && this.G) {
            Disposable disposable = this.S;
            if (disposable != null) {
                disposable.dispose();
            }
            this.S = C19270310Kk.LIZIZ.LJIIZILJ(1, 0L, null, null, null).subscribe(new AConsumerS125S0100000_38(this, 151), new AConsumerS125S0100000_38(this, 152));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2262411Da8, X.InterfaceC869940Xxl
    public final void LJFF(final RecyclerView.ViewHolder viewHolder) {
        final Aweme aweme;
        if (viewHolder.getItemViewType() != 0) {
            return;
        }
        if (viewHolder instanceof AbstractC874340YBp) {
            aweme = (Aweme) ((AbstractC1331410kds) viewHolder).a;
        } else if (!(viewHolder instanceof ProfileAwemeHolder)) {
            return;
        } else {
            aweme = ((ProfileAwemeHolder) viewHolder).e;
        }
        if (aweme != null) {
            if (this.C && this.P != null) {
                this.C = false;
                S11(false, false);
            }
            Worker.postMain(new Runnable() { // from class: X.1DZi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    int i;
                    String str2;
                    if (this.c.G) {
                        str = "personal_homepage";
                        i = 1000;
                    } else {
                        str = "others_homepage";
                        i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                    }
                    int i2 = i + 16;
                    if (viewHolder.getAdapterPosition() == -1) {
                        return;
                    }
                    try {
                        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                        View view = viewHolder.itemView;
                        c2261691DXo.getClass();
                        if (C2261691DXo.LJI(view)) {
                            String str3 = "";
                            C1296850jk8 c1296850jk8 = this.c.M;
                            if (c1296850jk8 != null) {
                                str3 = c1296850jk8.a;
                            }
                            ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
                            if (!str3.isEmpty()) {
                                showVideoMetricsEvent.LJJJIL = str3;
                            }
                            showVideoMetricsEvent.LIZJ = str;
                            showVideoMetricsEvent.LJIJJLI(i2, aweme);
                            showVideoMetricsEvent.LJJIZ = this.c.d;
                            if (aweme.isStory()) {
                                if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(str)) {
                                    showVideoMetricsEvent.LJJIII = "diary_folder";
                                } else if (aweme.getAwemeType() == 2) {
                                    showVideoMetricsEvent.LJJIII = "fast_photo";
                                } else if (aweme.getAwemeType() == 0) {
                                    showVideoMetricsEvent.LJJIII = "fast_video";
                                }
                            }
                            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                            if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme)) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            showVideoMetricsEvent.LJJJJI = str2;
                            showVideoMetricsEvent.LJJJJ = iNearbyServiceLIZIZ.getCurrentCityCode();
                            showVideoMetricsEvent.post();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.OldCollectTabFragment$7", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, 300);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        this.q = user;
        if (user != null) {
            if (!this.G && C10RI.LJIIL(user, this.r, this.s) && MockProfileSetting.LIZ()) {
                CrashlyticsWrapper.catchException(new RuntimeException("onLoadUserSuccess的user与userId不匹配"));
            }
            this.d = C19292310Sw.LIZJ(16, user);
            C2261681DXn c2261681DXn = this.f4740O;
            if (c2261681DXn != null && this.w != null) {
                c2261681DXn.Q = false;
                c2261681DXn.f4729Y = true;
                c2261681DXn.notifyDataSetChanged();
            }
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1334200kiN
    public final void loadMore(int i) {
        int size;
        List<T> list;
        if (getParentFragment() != null && !getParentFragment().getUserVisibleHint()) {
            return;
        }
        if (this.G) {
            C2261681DXn c2261681DXn = this.f4740O;
            if (c2261681DXn != null && (list = c2261681DXn.mItems) != 0) {
                size = list.size();
            } else {
                size = 0;
            }
            C566650M4e.LIZJ(16, size, true);
        }
        this.x.LIZ(4);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getParentFragment() != null) {
            ProfileViewModel.Companion.LIZ(getParentFragment());
        }
        this.M = C1296580jjh.LIZ(requireActivity());
        initArguments();
        C14F6.LIZ(16, this.G);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        if (i > this.f4740O.getItemCount() && i != 0) {
            return;
        }
        this.f4740O.notifyItemRemoved(i);
        if (this.f4740O.getBasicItemCount() == 0) {
            this.l.setVisibility(4);
            InterfaceC19288210Rh interfaceC19288210Rh = this.y;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(16, 0, true);
            }
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        if (this.f4740O.getItemCount() == 0) {
            this.l.reset();
            InterfaceC19288210Rh interfaceC19288210Rh = this.y;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(16, 0, true);
            }
        }
        this.f4740O.LLLLLLZZ();
        C566650M4e.LIZIZ(16, exc, true);
        C14F5.LIZIZ(16, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), this.G);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) throws JSONException {
        super.onHiddenChanged(z);
        if (!this.f4739J) {
            return;
        }
        EventBusWrapper.post(new C1758090vk4(!z, this.G, "on_hidden_change"));
        if (z) {
            C14F5.LIZJ(16, this.G);
            C14F6.LIZIZ(16, this.G);
        } else {
            initArguments();
            if ((!C01AW.LIZ && (!C19274310Ly.LIZ() || !(getActivity() instanceof ProfileIndividualCollectionActivity))) || this.I) {
                LLIFFJFJJ();
                tryRefreshList();
            }
            this.I = false;
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            RecyclerView recyclerView = this.v;
            c2261691DXo.getClass();
            C2261691DXo.LJIILL(recyclerView);
            if (DynamicCoverSettings.shouldUseDynamicCover(getContext()) && NetworkStateManager.getInstance().LIZ()) {
                S11(false, false);
                return;
            }
        }
        KV();
    }

    @Subscribe
    public void onPrivateModelEvent(C1672530tW4 c1672530tW4) {
        C2261681DXn c2261681DXn;
        if (c1672530tW4.LIZIZ != null && (c2261681DXn = this.f4740O) != null && c2261681DXn.mItems != null) {
            for (int i = 0; i < this.f4740O.mItems.size(); i++) {
                Aweme aweme = (Aweme) this.f4740O.mItems.get(i);
                if (aweme.getAid() != null && aweme.getAid().equals(c1672530tW4.LIZIZ.getAid())) {
                    aweme.setStatus(c1672530tW4.LIZIZ.getStatus());
                    this.f4740O.notifyItemChanged(i);
                    return;
                }
            }
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadError(Exception exc) {
        C14F6.LIZIZ(16, this.G);
        if (!isViewValid()) {
            return;
        }
        MV();
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
            this.l.showError();
        }
        if (!CollectionUtils.isEmpty(this.f4740O.mItems)) {
            this.f4740O.clearData();
        }
        this.z = true;
        C566650M4e.LIZIZ(16, exc, false);
        C14F5.LIZIZ(16, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), this.G);
    }

    @Subscribe(sticky = true)
    public void onVideoEvent(C21629419e5 c21629419e5) {
        Aweme aweme;
        int iLJIJ;
        int i = c21629419e5.LIZ;
        if ((i != 2 && i != 21) || !isViewValid()) {
            return;
        }
        if (i != 2) {
            if (i == 21) {
                Object obj = c21629419e5.LIZIZ;
                if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && 16 == c21629419e5.LJI && (iLJIJ = this.f4740O.LJIJ(aweme.getAid())) != -1 && (this.v.getLayoutManager() instanceof C0M4D)) {
                    C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                    RecyclerView recyclerView = this.v;
                    c2261691DXo.getClass();
                    if (C2261691DXo.LJIILLIIL(recyclerView, iLJIJ)) {
                        EventBusWrapper.post(new C10QY(this.G));
                        ((C0M4D) this.v.getLayoutManager()).scrollToPositionWithOffset(iLJIJ, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!this.G) {
            return;
        }
        String str = (String) c21629419e5.LIZIZ;
        if (!isViewValid() || TextUtils.isEmpty(str)) {
            return;
        }
        Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str);
        C2262441DaB c2262441DaB = this.x.b;
        if (c2262441DaB == null) {
            return;
        }
        c2262441DaB.LJIJJ(awemeLJIIJJI, c21629419e5.LJIILJJIL, c21629419e5.LJIILIIL);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        RecyclerView recyclerView;
        C2261681DXn c2261681DXn;
        RecyclerView recyclerView2;
        super.setUserVisibleHint(z);
        if (this.f4739J) {
            return;
        }
        initArguments();
        if (z) {
            if (!this.H && (recyclerView2 = this.v) != null && recyclerView2.findViewHolderForAdapterPosition(1) != null && (this.v.findViewHolderForAdapterPosition(1) instanceof ViewOnClickListenerC1242204mn)) {
                this.v.findViewHolderForAdapterPosition(1).getClass();
                this.H = true;
            }
        } else {
            this.H = false;
        }
        if (this.I) {
            tryRefreshList();
            this.I = false;
        }
        if (z) {
            if (isViewValid() && (recyclerView = this.v) != null && (c2261681DXn = this.f4740O) != null && !c2261681DXn.M) {
                c2261681DXn.M = true;
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.v.findViewHolderForAdapterPosition(i);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1DXQ) {
                        C1DXQ c1dxq = (C1DXQ) viewHolderFindViewHolderForAdapterPosition;
                        c1dxq.p2();
                        LJFF(c1dxq);
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) {
                        AbstractC1040360d4R abstractC1040360d4R = (AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition;
                        C1DXR c1dxr = (C1DXR) abstractC1040360d4R.h2(C1DXR.class);
                        if (c1dxr != null) {
                            c1dxr.LJJ();
                        }
                        LJFF(abstractC1040360d4R);
                    }
                }
            }
            this.N.postDelayed(new Runnable() { // from class: X.1DbP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2261681DXn c2261681DXn2 = this.a.f4740O;
                    if (c2261681DXn2 != null && c2261681DXn2.LLLZLZ() > 0) {
                        C2262291DZw c2262291DZw = this.a;
                        if (c2262291DZw.Q) {
                            c2262291DZw.f4740O.LLLZL();
                        }
                    }
                }
            }, 100L);
        } else {
            KV();
            C14F5.LIZJ(16, this.G);
            C14F6.LIZIZ(16, this.G);
        }
        C2261681DXn c2261681DXn2 = this.f4740O;
        if (c2261681DXn2 != null) {
            c2261681DXn2.U = null;
        }
        if (z && c2261681DXn2 != null && !c2261681DXn2.R) {
            c2261681DXn2.R = false;
            c2261681DXn2.f4729Y = true;
            c2261681DXn2.notifyDataSetChanged();
            this.f4740O.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.1Db2
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    C2262911Daw c2262911Daw;
                    C2261681DXn c2261681DXn3 = this.LIZ.f4740O;
                    if (c2261681DXn3 == null) {
                        return 0;
                    }
                    if (c2261681DXn3.getBasicItemViewType(i2) == 12 && (c2262911Daw = this.LIZ.w) != null) {
                        return c2262911Daw.getSpanCount();
                    }
                    return 1;
                }
            };
        }
        EventBusWrapper.post(new C567680M8d(z));
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void xv(C19286210Qn c19286210Qn) {
        C2262441DaB c2262441DaB;
        if (this.g && !c19286210Qn.LIZ) {
            C2262491DaG c2262491DaG = this.x;
            if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null) {
                List<Aweme> items = c2262441DaB.getItems();
                HashSet hashSet = new HashSet();
                boolean z = false;
                if (items != null && items.size() > 0) {
                    Iterator<Aweme> it = items.iterator();
                    while (it.hasNext()) {
                        Aweme next = it.next();
                        if (next == null || !next.isCollected()) {
                            it.remove();
                            z = true;
                        }
                    }
                    if (z && this.f4740O != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("notifyDataSetChanged() called in syncData(), removed aids = ");
                        sb.append(hashSet);
                        C1DZ7.LIZ(StringBuilderCache.release(sb));
                        this.f4740O.notifyDataSetChanged();
                    }
                }
                if (!this.l.isShowingError()) {
                    if (isEmpty()) {
                        showLoadEmpty();
                    }
                    if (!CollectionUtils.isEmpty(items)) {
                        this.x.onSuccess();
                        return;
                    }
                    return;
                }
                return;
            }
            CrashlyticsWrapper.log(5, "AwemeListFragment", "syncData() NOT executed");
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType visibleChangeType) {
        EventBusWrapper.post(new C1758090vk4(z, this.G, "on_visible_change"));
    }

    public final void S11(boolean z, boolean z2) {
        Task.delay(100L).continueWith(new AContinuationS2S0120000_48(this, z, z2, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        super.updateAweme(aweme, z);
        if (aweme != null) {
            qF0(aweme.getAuthorUid(), aweme.getSecAuthorUid());
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemInserted(List list, int i) {
        if (!isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        if (this.f4740O.LLLZLZ() == 0) {
            this.f4740O.setData(list);
            this.l.setVisibility(4);
        } else {
            this.f4740O.notifyItemInserted(i);
            RecyclerView recyclerView = this.v;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new ARunnableS384S0100000_48(this, 27));
            }
        }
        InterfaceC19288210Rh interfaceC19288210Rh = this.y;
        if (interfaceC19288210Rh != null) {
            interfaceC19288210Rh.LJ(16, 0, false);
        }
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        C2262491DaG c2262491DaG;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("uid", str);
        arguments.putString("sec_user_id", str2);
        try {
            setArguments(arguments);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "sauid2bun", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if ((!TextUtils.equals(this.r, str) && !TextUtils.equals(this.s, str2)) || ((c2262491DaG = this.x) != null && c2262491DaG.c == null)) {
            this.z = true;
            C2262491DaG c2262491DaG2 = this.x;
            C2262441DaB c2262441DaB = c2262491DaG2.b;
            if (c2262441DaB != null) {
                c2262441DaB.clearNotifyListener(c2262491DaG2);
            }
            c2262491DaG2.b = null;
            C2262491DaG c2262491DaG3 = this.x;
            C2262441DaB c2262441DaB2 = new C2262441DaB(this.G, str, str2);
            c2262491DaG3.getClass();
            c2262491DaG3.b = c2262441DaB2;
            c2262441DaB2.addNotifyListener(c2262491DaG3);
            this.x.c = this;
        }
        this.r = str;
        this.s = str2;
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn != null) {
            c2261681DXn.G = str;
            c2261681DXn.H = str2;
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void Zb(FeedItemList feedItemList, int i) {
        InterfaceC19288210Rh interfaceC19288210Rh;
        if (feedItemList != null) {
            List<Aweme> items = feedItemList.getItems();
            boolean zIsHasMore = feedItemList.isHasMore();
            if (isViewValid() && this.f4740O != null) {
                this.v.setChildDrawingOrderCallback(null);
                this.f4740O.resetLoadMoreState();
                this.f4740O.LLZIL(zIsHasMore);
                if (this.f4740O.getItemCount() == 0) {
                    if (!CollectionUtils.isEmpty(items)) {
                        InterfaceC19288210Rh interfaceC19288210Rh2 = this.y;
                        if (interfaceC19288210Rh2 != null) {
                            interfaceC19288210Rh2.LJ(16, 0, false);
                        }
                    } else if (!zIsHasMore && (interfaceC19288210Rh = this.y) != null) {
                        interfaceC19288210Rh.LJ(16, 0, true);
                    }
                }
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId != null) {
                    HashMap<String, C414101cW> map = C0CUD.LIZ;
                    C414101cW c414101cW = map.get(curUserId);
                    if (c414101cW == null) {
                        c414101cW = new C414101cW();
                        map.put(curUserId, c414101cW);
                    }
                    c414101cW.LIZ(items, false);
                }
                this.f4740O.LLLLZI(items);
                this.Q = zIsHasMore;
                if (this.f4740O.getBasicItemCount() == 0 && !zIsHasMore && this.l.isLoading()) {
                    DmtStatusView dmtStatusView = this.l;
                    if (dmtStatusView != null) {
                        dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
                        this.l.showEmpty();
                    }
                } else if (CollectionUtils.isEmpty(items) && zIsHasMore) {
                    loadMore(3);
                } else if (!CollectionUtils.isEmpty(items)) {
                    this.l.reset(true);
                }
                handleHasMore(zIsHasMore);
                C14F5.LIZLLL(16, this.G);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1Daw, androidx.recyclerview.widget.RecyclerView$LayoutManager] */
    @Override // X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1332570kfk c1332570kfk;
        String str;
        ViewGroup viewGroup;
        super.onViewCreated(view, bundle);
        C2261681DXn c2261681DXn = new C2261681DXn(this, getActivity(), this, this, this.r, this.s, this.G);
        this.f4740O = c2261681DXn;
        c2261681DXn.L = this.F;
        c2261681DXn.o = this;
        c2261681DXn.M = this.f4741t;
        TiktokSkinHelper.isNightMode();
        this.v.setOverScrollMode(2);
        final FragmentActivity activity = getActivity();
        ?? r1 = new WrapGridLayoutManager(activity) { // from class: X.1Daw
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                C2261681DXn c2261681DXn2 = this.c.f4740O;
                if (c2261681DXn2 != null && c2261681DXn2.LLLZLZ() > 0) {
                    C2262291DZw c2262291DZw = this.c;
                    if (c2262291DZw.Q) {
                        c2262291DZw.f4740O.LLLZL();
                    }
                }
            }
        };
        this.w = r1;
        this.v.setLayoutManager(r1);
        this.v.addItemDecoration(new C0E5G((int) UIUtils.dip2Px(getContext(), 1.0f)));
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            this.v.addOnScrollListener(c1332570kfk);
        } else {
            c1332570kfk = null;
        }
        RecyclerView recyclerView = this.v;
        this.P = new C1332540kfh(recyclerView, c1332570kfk);
        C21635919f8.LIZ(recyclerView, this);
        this.v = recyclerView;
        if (this.G) {
            str = "my_profile";
        } else {
            str = "user_profile";
        }
        FpsMonitorFactory.LIZ(str).startRecyclerView(this.v);
        this.v.setAdapter(this.f4740O);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.v.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.1DZt
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C14F6.LIZJ(16, this.a.G).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.v.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        this.v.setPadding(0, 0, 0, this.u);
        C2262491DaG c2262491DaG = this.x;
        c2262491DaG.c = this;
        String str2 = this.r;
        String str3 = this.s;
        C2262441DaB c2262441DaB = c2262491DaG.b;
        if (c2262441DaB != null) {
            c2262441DaB.clearNotifyListener(c2262491DaG);
        }
        c2262491DaG.b = null;
        C2262491DaG c2262491DaG2 = this.x;
        C2262441DaB c2262441DaB2 = new C2262441DaB(this.G, str2, str3);
        c2262491DaG2.getClass();
        c2262491DaG2.b = c2262441DaB2;
        c2262441DaB2.addNotifyListener(c2262491DaG2);
        if (this.B || this.c) {
            tryRefreshList();
        }
        if (this.f4739J && (viewGroup = this.f4742m) != null) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), PandaViewUtils.LJIIL(12.0f), this.f4742m.getPaddingRight(), this.f4742m.getPaddingBottom());
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        int size;
        int i;
        InterfaceC19288210Rh interfaceC19288210Rh;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult mUserId: ");
        sb.append(this.r);
        sb.append(" mSecUserId:");
        sb.append(this.s);
        PandaLog.LIZLLL("AwemeListFragmentImpl", StringBuilderCache.release(sb));
        if (Lists.isEmpty(list)) {
            size = 0;
        } else {
            size = list.size();
        }
        C14F6.LIZJ(16, this.G).LJII(size);
        C14F6.LJFF(16, size, this.G);
        if (isViewValid()) {
            C20210913vs.LIZIZ(PageSessionHandleDelay.DEFAULT);
            if (getTag() != null && (str = this.r) != null && str.equals(C2263311Dba.LIZIZ) && getTag().endsWith(Integer.toString(0))) {
                long j = C2263311Dba.LIZ;
                if (j > 0) {
                    Task.callInBackground(new ACallableS1S1000100_10(C2263311Dba.LIZJ, j, 3));
                    C2263311Dba.LIZ = 0L;
                    C2263311Dba.LIZIZ = null;
                    C2263311Dba.LIZJ = "";
                }
            }
            this.C = true;
            this.l.reset(true);
            MV();
            this.f4740O.resetLoadMoreState();
            this.f4740O.LLZIL(z);
            User user = this.q;
            if (user == null) {
                i = 0;
            } else {
                i = user.newFriendType;
            }
            String str2 = this.r;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (list.get(i2) != null && list.get(i2).getAuthor() != null && TextUtils.equals(list.get(i2).getAuthorUid(), str2)) {
                    list.get(i2).getAuthor().newFriendType = i;
                }
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId != null) {
                HashMap<String, C414101cW> map = C0CUD.LIZ;
                C414101cW c414101cW = map.get(curUserId);
                if (c414101cW == null) {
                    c414101cW = new C414101cW();
                    map.put(curUserId, c414101cW);
                }
                c414101cW.LIZ(list, true);
            }
            this.f4740O.setData(list);
            if (!list.isEmpty() && (interfaceC19288210Rh = this.y) != null) {
                interfaceC19288210Rh.LJ(16, 0, false);
            }
            this.Q = z;
            handleHasMore(z);
            C14F5.LIZLLL(16, this.G);
        }
        if (!this.G) {
            VideoPlayOptKt.LIZJ(16, new AObjectS525S0100000_48(this, 13));
        }
        C20175513qA.LIZ().LIZIZ(1);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a99, true);
        if (viewLJII == null) {
            return null;
        }
        ViewTreeLifecycleOwner.LIZ(viewLJII, this);
        this.v = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.ihw);
        this.f4742m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.u0h);
        this.A = DmtStatusView.Builder.createDefaultBuilder(getContext());
        RecyclerView recyclerView = this.v;
        if (recyclerView instanceof FpsRecyclerView) {
            ((FpsRecyclerView) recyclerView).setLabel("profile_list");
        }
        if (this.v.getItemAnimator() != null) {
            this.v.getItemAnimator().setAddDuration(0L);
        }
        this.l = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.uje);
        if (getContext() != null) {
            this.A = DmtStatusView.Builder.createDefaultBuilder(getContext());
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            Context context = getContext();
            c2261691DXo.getClass();
            DmtTextView dmtTextViewLIZ = C2261691DXo.LIZ(context, R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ, new ACListenerS84S0100000_48(this, 37));
            this.A.setErrorView(dmtTextViewLIZ);
            try {
                this.A.setEmptyView(getLayoutInflater().inflate(R.layout.__res_0x7f0d2a3a, (ViewGroup) null));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "sesta", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                this.l.setBuilder(this.A);
            }
        }
        this.v.addOnScrollListener(new ASListenerS34S0100000_48(this, 8));
        return viewLJII;
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc
    public final void vV(C10P5 c10p5, boolean z, int i) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initFragmentData_hashCode:");
        sb.append(hashCode());
        sb.append(",type:");
        sb.append(i);
        sb.append(",firstCreate");
        sb.append(z);
        sb.append(",isUserNull:");
        if (c10p5.LIZIZ == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        ALog.d("ProfileTabManager", StringBuilderCache.release(sb));
        super.vV(c10p5, z, i);
        if (c10p5.LIZ) {
            if (z) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                String curUserId = AccountProxyService.userService().getCurUserId();
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                Bundle bundle = new Bundle();
                c2261691DXo.getClass();
                C2261691DXo.LJIIL(this, i, curUserId, curSecUserId, true, bundle);
                this.G = true;
                int i2 = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getActivity();
                c14he.getClass();
                this.u = C14HE.LJ(activity);
                try {
                    if (this.f4740O != null) {
                        if (!TiktokSkinHelper.isNightMode() && getView() != null) {
                            getView().setBackgroundResource(R.drawable.__res_0x7f084f67);
                        }
                    } else {
                        Bundle arguments = getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        arguments.putBoolean("SHOW_COLLECT_CATEGORY_CARD", true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "infrd", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.K = c10p5.LJIIL;
            this.y = c10p5.LJIJI;
            if (C018S.LIZ) {
                this.f4741t = true;
            } else {
                this.f4741t = c10p5.LJ;
            }
            this.d = c10p5.LIZLLL;
            this.c = c10p5.LJ;
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String aid;
        long followerCount;
        FeedItemList data;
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
            C2262441DaB c2262441DaB = this.x.b;
            C562600LvD.LIZ = c2262441DaB;
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            String str2 = "personal_homepage";
            if (aweme.isStory() && TextUtils.equals(str, "personal_homepage")) {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().LJ();
            }
            ProfileDetailParam profileDetailParam = new ProfileDetailParam();
            Bundle bundle = new Bundle();
            if (!this.G) {
                str2 = "others_homepage";
            }
            String string = getArguments().getString("tab_name");
            this.d = string;
            if (string == null || string.isEmpty()) {
                this.d = "collection";
            }
            String str3 = this.D;
            if (str3 == null || str3.isEmpty()) {
                this.D = "collection_tab";
            }
            profileDetailParam.setShowShareToDiaryButton(true);
            aweme.setRecentCollect(false);
            C19283610Pn.LIZIZ = false;
            profileDetailParam.setHomePageUserId(this.h);
            profileDetailParam.setMyProfile(this.g);
            profileDetailParam.setAid(aweme.getAid());
            profileDetailParam.setFrom("from_profile_self");
            profileDetailParam.setVideoType(16);
            profileDetailParam.setUid(this.r);
            profileDetailParam.setSecUid(this.s);
            profileDetailParam.setEnterMethodValue(this.D);
            profileDetailParam.setContentSource(null);
            profileDetailParam.setEventRefer(str2);
            profileDetailParam.setPreviousPage(this.K);
            profileDetailParam.setPreviousPagePosition(null);
            profileDetailParam.setTabName(this.d);
            profileDetailParam.setToUserId(this.r);
            profileDetailParam.setImToUserId(this.r);
            profileDetailParam.setProfileEventMapJson(this.E);
            profileDetailParam.setFromPostList(false);
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            if (!TextUtils.isEmpty(null)) {
                profileDetailParam.setFromGroupId(null);
            }
            if (c2262441DaB != null && (data = c2262441DaB.getData()) != null && data.getLogPb() != null) {
                profileDetailParam.setmImprId(data.getLogPb().getImprId());
            }
            bundle.putString(Scene.SCENE_SERVICE, this.M.a);
            if (getArguments() != null) {
                profileDetailParam.setFromRecommendCardImprOrder(getArguments().getInt("impl_order_from_recommend_card", -1));
                User user = this.q;
                if (user == null) {
                    followerCount = 0;
                } else {
                    followerCount = user.getFollowerCount();
                }
                profileDetailParam.setFansCountFromRecommendCard(followerCount);
                profileDetailParam.setReasonFromRecommendCard(getArguments().getString("previous_recommend_reason"));
            }
            profileDetailParam.setProfileToFeedDetailParam(new ProfileToFeedDetailParam());
            DetailFeedManager.LIZJ(getActivity());
            InterfaceC20123613hn interfaceC20123613hnLJ = C20123413hl.LJ(str2);
            if (interfaceC20123613hnLJ != null && !this.G) {
                interfaceC20123613hnLJ.LIZJ(1, "is_guest");
            }
            if (getActivity() != null && getActivity().getIntent() != null && getActivity().getIntent().getExtras() != null) {
                bundle.putInt("is_from_toast", getActivity().getIntent().getExtras().getInt("is_from_toast", -1));
            }
            if (view == null) {
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.buildRoute(getActivity());
                detailFeedRouterBuildRoute.feedParam(profileDetailParam);
                detailFeedRouterBuildRoute.withParam(bundle);
                detailFeedRouterBuildRoute.open();
            } else {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.buildRoute(getActivity());
                detailFeedRouterBuildRoute2.animExtension(ProfileDetailFeedAnimExtension.class);
                detailFeedRouterBuildRoute2.feedParam(profileDetailParam);
                detailFeedRouterBuildRoute2.withParam(bundle);
                detailFeedRouterBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                detailFeedRouterBuildRoute2.open();
            }
            VideoPreLoadHelper.LIZ(aweme);
            C19893212lj.LJI(str2);
            C1289590jYQ.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
        C2261681DXn c2261681DXn = this.f4740O;
        if (c2261681DXn != null && this.Q) {
            c2261681DXn.LLLZL();
        }
    }
}
