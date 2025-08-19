package X;

import Y.AContinuationS268S0000000_23;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.NearbyJankOptAB;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyCardStruct;
import com.ss.android.ugc.aweme.feed.ui.IStaggeredNearByFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiOpCardStruct;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0cM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1012870cM6 extends AbstractC1012880cM7 implements LazyFragmentPagerAdapter.Laziable, InterfaceC1012730cLs, InterfaceC202384140t, InterfaceC994480bsR, IStaggeredNearByFragment, InterfaceC994470bsQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2798t = 0;
    public boolean s;

    @Override // X.AbstractC1012880cM7
    public final int BV() {
        return 1;
    }

    @Override // X.AbstractC1012880cM7
    public final void GV() {
    }

    @Override // X.AbstractC1012880cM7
    public final String HV() {
        return "timeline_list";
    }

    @Override // X.AbstractC1012880cM7
    public final int IV() {
        return 7;
    }

    @Override // X.AbstractC1012880cM7, X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // X.InterfaceC1012730cLs
    public final void b4() {
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "NearByFragment";
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return "nearby";
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/notmaintenance/staggered/feed/ui/StaggeredNearByFragment";
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StaggeredNearByFragment";
    }

    @Override // X.InterfaceC994470bsQ
    public final /* synthetic */ boolean isDarkMode() {
        return true;
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean l3() {
        throw null;
    }

    @Override // X.InterfaceC1012730cLs
    public final void oa() {
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_tab_location_refresh", "");
        try {
            NV(view, bundle);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.AbstractC1012880cM7
    public final C1004220c89 CV() {
        C1004220c89 c1004220c89 = new C1004220c89("nearby_dual");
        this.p.LLILL(c1004220c89);
        return c1004220c89;
    }

    @Override // X.AbstractC1012880cM7
    public final AbstractC1017750cTy EV() {
        if (this.p == null) {
            this.p = new C1006000cB1(this, this, this.e);
        }
        return this.p;
    }

    @Override // X.AbstractC1012880cM7
    public final String FV() {
        if (getActivity() instanceof InterfaceC1006050cB6) {
            return "homepage_fresh_subpage";
        }
        return "from_nearby";
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.IStaggeredNearByFragment
    public final void handlePageStop() {
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.setUserVisibleHint(false);
        }
    }

    @Override // X.AbstractC1012880cM7
    public final void initView() {
        super.initView();
        this.p.LLIL();
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (NearbyJankOptAB.LIZLLL) {
            C1012790cLy.LIZIZ.LIZ = null;
        }
    }

    @Override // X.AbstractC1012880cM7
    public final void KV() {
        Task.delay(200L).continueWithTask(new AContinuationS268S0000000_23(1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null && abstractC1017750cTy.LLIIJLIL() != null) {
            this.p.LLIIJLIL().onDestroy();
        }
        C988360biZ.LIZIZ(NearbyPageType.TAB_NEARBY);
        C1006110cBC.LIZ = true;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null && abstractC1017750cTy.LLIIJLIL() != null) {
            this.p.LLIIJLIL().getClass();
        }
    }

    @Override // X.AbstractC1012880cM7
    public final void JV() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_method", "refresh");
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        eventMapBuilderNewBuilder.appendParam("display", "dual");
        eventMapBuilderNewBuilder.appendParam("is_reshape", Boolean.FALSE);
        C1002310c54.LIZJ("homepage_fresh_click", eventMapBuilderNewBuilder.builder());
        C2208721BPv.LJII(this.p.LLIIJI(), "pull_down", "homepage_nearby", "slide");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.IStaggeredNearByFragment
    public final void handlePageResume() {
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.setUserVisibleHint(true);
        }
        if (getActivity() != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC1000440c23 interfaceC1000440c23 = (InterfaceC1000440c23) C788130Up6.LJFF(InterfaceC1000440c23.class, activity);
            if (interfaceC1000440c23 != null) {
                interfaceC1000440c23.Ka1();
            }
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null && abstractC1017750cTy.LLIIJLIL() != null) {
            this.p.LLIIJLIL().onPause();
        }
        C1289380jY5.LJFF(1, "feed", "nearby", null);
        C19353610gt.LIZIZ("homepage_fresh");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null && abstractC1017750cTy.LLIIJLIL() != null) {
            this.p.LLIIJLIL().onResume();
        }
        SharkMobHelper.LIZJ("unexpected_reach", "StaggeredNearByFragment#onResume", "", null);
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        EV().Pf(interfaceC202449143g);
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        handlePageResume();
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        handlePageStop();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        EV().onConfigurationChanged(configuration);
        super.onConfigurationChanged(configuration);
    }

    @Subscribe
    public void onSetCityNameEvent(C1006070cB8 c1006070cB8) {
        if (c1006070cB8 != null && c1006070cB8.LIZ != null) {
            isViewValid();
        }
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O
    public final boolean nf(boolean z) {
        AbstractC1017750cTy abstractC1017750cTy = this.p;
        if (abstractC1017750cTy != null && (abstractC1017750cTy instanceof C1006000cB1)) {
            ((C1006000cB1) abstractC1017750cTy).LLILZ();
        }
        C0XH9 c0xh9 = this.p;
        if (c0xh9 instanceof InterfaceC1012740cLt) {
            ((InterfaceC1012740cLt) c0xh9).LJLLL(false);
        }
        return super.nf(z);
    }

    @Subscribe
    public void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        String str = c2263631Dc6.LIZ;
        if (str != null && str.contains("/aweme/v1/nearby/feed/?")) {
            EventBusWrapper.cancelEventDelivery(c2263631Dc6);
            nf(false);
        }
    }

    @Subscribe
    public void onNearbyCityChangeEvent(C990090blM c990090blM) {
        NearbyCities.CityBean cityBean;
        if (c990090blM.LIZJ == NearbyPageType.TAB_NEARBY && (cityBean = c990090blM.LIZ) != null) {
            AbstractC1017750cTy abstractC1017750cTy = this.p;
            if (abstractC1017750cTy instanceof C1006000cB1) {
                ((C1012670cLm) abstractC1017750cTy).LJJIJIIJIL(cityBean, c990090blM.LIZIZ);
            }
        }
    }

    @Subscribe
    public void onNearbyTabRefreshEvent(C994460bsP c994460bsP) {
        if (c994460bsP.LIZJ != NearbyPageType.TAB_NEARBY) {
            return;
        }
        nf(false);
        if (c994460bsP.LIZ) {
            C0XH9 c0xh9 = this.p;
            if (c0xh9 instanceof InterfaceC1012740cLt) {
                ((InterfaceC1012740cLt) c0xh9).LJLLL(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.IStaggeredNearByFragment
    public final void refreshWithAnim(boolean z) {
        AbstractC1017750cTy abstractC1017750cTy;
        RecyclerView recyclerView;
        if (z && (abstractC1017750cTy = this.p) != null && (recyclerView = abstractC1017750cTy.e) != null) {
            recyclerView.scrollToPosition(0);
        }
        this.n.setRefreshing(true);
        nf(false);
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1000780c2b c1000780c2b = C1000780c2b.LIZ;
        C1000780c2b.LIZLLL(NearbyPageType.TAB_NEARBY, z);
        if (!z) {
            C19353610gt.LIZIZ("homepage_fresh");
        }
    }

    @Subscribe
    public void onChangeCityEvent(C995390btu c995390btu) {
        if (getActivity() == null || c995390btu.LJFF != NearbyPageType.TAB_NEARBY) {
            return;
        }
        if (!c995390btu.LIZIZ) {
            C1006140cBF.LJIJJLI(c995390btu.LIZ);
        } else {
            C1006140cBF.LJIJJLI(null);
        }
        if (c995390btu.LIZIZ) {
            C1006140cBF.LJIJI(c995390btu.LIZ);
        }
        if (c995390btu.LIZJ) {
            EventBusWrapper.post(new C994460bsP());
        }
    }

    @Subscribe
    public void onChangeNetwork(C459680Htb c459680Htb) {
        if (this.p != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                this.p.onChangeNetwork();
            } else {
                AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.getMainThreadHandler(), new Runnable() { // from class: X.0cM8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p.onChangeNetwork();
                    }
                });
            }
        }
    }

    @Override // X.AbstractC1012880cM7, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_fresh");
        if (!interfaceC20123613hnLIZJ.isValid()) {
            interfaceC20123613hnLIZJ = C19353610gt.LIZLLL(C985403mT.LIZ("homepage_fresh"), "homepage_fresh");
            if (interfaceC20123613hnLIZJ != null) {
                interfaceC20123613hnLIZJ.LIZJ(1, "is_on_create");
            } else {
                return;
            }
        }
        interfaceC20123613hnLIZJ.LIZJ(1, "is_staggered");
    }

    @Override // X.InterfaceC994470bsQ
    public final void s(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", "homepage_fresh");
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("display", C994340bsD.LIZ());
        C1002310c54.LIZJ("enter_homepage_fresh", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NV(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            super.onViewCreated(r6, r7)
            X.0c89 r1 = r5.o
            if (r1 == 0) goto Ld
            X.0cTy r0 = r5.p
            X.0c50 r0 = (X.InterfaceC1002270c50) r0
            r1.o = r0
        Ld:
            X.0cTy r3 = r5.p
            r4 = 1
            if (r3 == 0) goto L3c
            boolean r0 = r3 instanceof X.C1006000cB1
            if (r0 == 0) goto L3c
            X.0cB1 r3 = (X.C1006000cB1) r3
            java.lang.String r0 = r3.o
            X.13hn r0 = X.C19353610gt.LIZJ(r0)
            r0.LJFF()
            r3.W = r4
            Y.ACallableS410S0100000_23 r1 = new Y.ACallableS410S0100000_23
            r0 = 28
            r1.<init>(r3, r0)
            bolts.Task r2 = bolts.Task.callInBackground(r1)
            Y.AContinuationS671S0100000_23 r1 = new Y.AContinuationS671S0100000_23
            r0 = 4
            r1.<init>(r3, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
            r3.LLILZ()
        L3c:
            X.0cTy r1 = r5.p
            boolean r0 = r1 instanceof X.InterfaceC1012740cLt
            if (r0 == 0) goto L47
            X.0cLt r1 = (X.InterfaceC1012740cLt) r1
            r1.LJLLL(r4)
        L47:
            X.C1006620cC1.LIZJ()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            X.C988360biZ.LIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.experiment.NearbyJankOptAB.LIZLLL
            if (r0 == 0) goto L5c
            X.0cLz r1 = X.C1012790cLy.LIZIZ
            X.0cLx r0 = new X.0cLx
            r0.<init>()
            r1.LIZ = r0
        L5c:
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            com.ss.android.ugc.aweme.location.SimpleLocationHelper r1 = r0.getINSTANCE()
            com.bytedance.bpea.cert.token.TokenCert r0 = X.C1000400c1z.LIZIZ
            r3 = 0
            r1.tryToLocate(r0, r3)
            android.os.Bundle r2 = r5.getArguments()
            r1 = 0
            if (r2 == 0) goto L77
            java.lang.String r0 = "is_in_xtab"
            boolean r0 = r2.getBoolean(r0, r1)
            r5.s = r0
        L77:
            boolean r0 = r5.s
            if (r0 == 0) goto La6
            X.0UMT r0 = X.C0UMT.LIZ
            r0.getClass()
            int r0 = X.C0UMT.LIZIZ
            if (r0 != r4) goto La6
        L84:
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r1 = r5.n
            if (r1 == 0) goto L8d
            int r0 = com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout.T
            r1.setDistanceToTriggerSync(r0)
        L8d:
            boolean r0 = X.C8403039y.LIZIZ()
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r1 = r5.n
            if (r1 == 0) goto L9c
            int r0 = com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout.U
            r1.setDistanceToTriggerSync(r0)
        L9c:
            java.lang.String r2 = ""
            java.lang.String r1 = "unexpected_reach"
            java.lang.String r0 = "StaggeredNearByFragment#onViewCreated"
            com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper.LIZJ(r1, r0, r2, r3)
            return
        La6:
            X.0UMT r0 = X.C0UMT.LIZ
            r0.getClass()
            int r1 = X.C0UMT.LIZIZ
            r0 = 2
            if (r1 != r0) goto L8d
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1012870cM6.NV(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC1012880cM7, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (MainPageExperimentServiceImpl.LJI().LJFF()) {
            C1006620cC1.LIZ("dual");
        }
        return this.p.onCreateView(layoutInflater, viewGroup, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OV(View view, Aweme aweme, String str) {
        ILiveService iLiveService;
        C562600LvD.LIZ = (AbstractC1023460cdB) this.o.getModel();
        Bundle bundle = new Bundle();
        bundle.putString("id", aweme.getAid());
        bundle.putString("refer", str);
        bundle.putInt("nearby_sub_enter_from", 1);
        bundle.putString("video_from", FV());
        bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
        bundle.putInt("page_type", 7);
        bundle.putInt("index", aweme.awemePosition + 1);
        if (getActivity() instanceof InterfaceC1006050cB6) {
            bundle.putString(Scene.SCENE_SERVICE, "homepage_fresh_subpage");
        }
        Room room = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
        if (room != null) {
            bundle.putLong("anchor_id", UserIdCompat.CC.toAwemeUserId(room.getOwnerUserIdString()));
        }
        bundle.putString("live_reason", aweme.getLiveReaSon());
        if (C1012950cME.LIZ("homepage_fresh")) {
            boolean zIsLive = aweme.isLive();
            String aid = aweme.getAid();
            C1006630cC2 c1006630cC2 = C1006620cC1.LIZ;
            Intrinsics.checkNotNullParameter(aid, "aid");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click holder isLive = ");
            sb.append(zIsLive);
            StringBuilderCache.release(sb);
            C1006620cC1.LJFF = System.currentTimeMillis();
            C1006620cC1.LJI = aid;
            C1006620cC1.LJII = zIsLive;
            if (aweme.isLive()) {
                FragmentActivity activity = getActivity();
                Room room2 = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
                if (room2 != null && (iLiveService = (ILiveService) ServiceManagerExt.getOrNull(ILiveService.class)) != null) {
                    iLiveService.preCreateSurface(activity, room2.getRoomId(), bundle);
                }
            }
            DetailFeedServiceImpl.LIZ().launchActivityUseScaleAnimForLive(getActivity(), bundle, view);
            return;
        }
        DetailFeedManager.LIZJ(getActivity());
        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1012880cM7, X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String str2;
        String strValueOf;
        boolean z;
        LiveMode streamType;
        String strLJIIJJI;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        C0XH9 c0xh9 = this.p;
        if (c0xh9 instanceof InterfaceC13396055z) {
            ((InterfaceC13396055z) c0xh9).LJLJL();
        }
        if (aweme.isPoiRegion()) {
            if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                strLJIIJJI = C1006140cBF.LIZJ();
            } else {
                strLJIIJJI = C1006140cBF.LJIIJJI();
            }
            NearbyCardStruct nearbyCardStruct = aweme.getNearbyCardStruct();
            int cardType = nearbyCardStruct.getCardType();
            if (cardType != 1) {
                if (cardType == 2) {
                    Bundle bundle = new Bundle();
                    if (nearbyCardStruct.getCoverAwemeId() != null) {
                        bundle.putString("id", String.valueOf(nearbyCardStruct.getCoverAwemeId()));
                    }
                    bundle.putString("video_from", "poi_new_page");
                    bundle.putString("city_code", strLJIIJJI);
                    bundle.putInt("page_type", 7);
                    bundle.putString("previous_page", "homepage_fresh");
                    bundle.putString("refer", "homepage_fresh_feed");
                    bundle.putBoolean("poi_news", true);
                    bundle.putString("card_type", "latest");
                    bundle.putString("object_id", nearbyCardStruct.getObjectID());
                    C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
                    smartRouteBuildRoute.open();
                    Long coverAwemeId = nearbyCardStruct.getCoverAwemeId();
                    String objectID = nearbyCardStruct.getObjectID();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
                    eventMapBuilderNewBuilder.appendParam("group_id", coverAwemeId);
                    eventMapBuilderNewBuilder.appendParam("card_type", "latest");
                    eventMapBuilderNewBuilder.appendParam("object_id", objectID);
                    C1002310c54.LIZJ("feed_enter", eventMapBuilderNewBuilder.builder());
                    return;
                }
                return;
            }
            SharkMobHelper.LIZJ("unexpected_reach", "StaggeredNearByFragment#PoiStreetFeedActivity", "", null);
            return;
        }
        if (aweme.isPoiOperate()) {
            PoiOpCardStruct poiOpCardStruct = aweme.getPoiOpCardStruct();
            if (poiOpCardStruct != null) {
                C20745815zx c20745815zx = new C20745815zx();
                c20745815zx.LJJII = "operation_card";
                c20745815zx.LJJIII = "dual";
                c20745815zx.LIZLLL = "homepage_fresh";
                c20745815zx.LJJIIJZLJL = poiOpCardStruct.getCardId();
                c20745815zx.LJJIIJ = String.valueOf(poiOpCardStruct.getLocationIndex() + 1);
                c20745815zx.LJJJ = aweme.libfinsertTaskId;
                PoiMobServiceImpl.LJJIJIL().LJII(new C20745915zy(c20745815zx));
                String schema = poiOpCardStruct.getSchema();
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(schema);
                return;
            }
            return;
        }
        C562600LvD.LIZ = (AbstractC1023460cdB) this.o.getModel();
        if (getActivity() != null) {
            if (aweme.isLive()) {
                str2 = "live";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", str);
            eventMapBuilderNewBuilder2.appendParam("group_id", C16EO.LIZIZ(aweme));
            eventMapBuilderNewBuilder2.appendParam("author_id", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder2.appendParam("poi_id", C16EO.LJJIFFI(aweme));
            eventMapBuilderNewBuilder2.appendParam("city_info", C16EO.LJI());
            eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, str2);
            eventMapBuilderNewBuilder2.appendParam("rank_index", aweme.awemePosition + 1);
            eventMapBuilderNewBuilder2.appendParam("display", "dual");
            C1002310c54.LIZJ("feed_enter", eventMapBuilderNewBuilder2.builder());
            if (aweme.isLive()) {
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("enter_detail");
                mobClickObtain.setLabelName("live_aud");
                mobClickObtain.setValue(aweme.getAuthorUid());
                if (aweme.getAuthor() == null) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(aweme.getAuthor().roomId);
                }
                mobClickObtain.setExtValueString(strValueOf);
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                eventJsonBuilder.addValuePair("author_id", aweme.getAuthorUid());
                eventJsonBuilder.addValuePair("page_name", str);
                eventJsonBuilder.addValuePair("position", str);
                eventJsonBuilder.addValuePair("request_id", C16EO.LJJIIZ(7, aweme));
                mobClickObtain.setJsonObject(eventJsonBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
                if (C1012950cME.LIZ("homepage_fresh")) {
                    OV(view, aweme, str);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("live.intent.extra.REQUEST_ID", C16EO.LJJIIZ(7, aweme));
                bundle2.putInt("live.intent.extra.ENTER_LIVE_ORDER", aweme.awemePosition);
                bundle2.putString("enter_method", "live_cover");
                bundle2.putString("live_reason", aweme.getLiveReaSon());
                Bundle bundle3 = new Bundle();
                String str3 = aweme.libfinsertTaskId;
                if (str3 != null) {
                    bundle3.putString("insert_task_id", str3);
                }
                bundle2.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle3);
                Room room = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
                if (room != null && room.liveTypeAudio) {
                    z = true;
                } else {
                    z = false;
                }
                ArgumentsBuilder.buildCustomizeAudioRoomArgs(room, bundle2);
                if (ABManager.getInstance().getIntValue(true, "live_share_player_opt", 31744, 1) == 1 && !z && aweme.getLiveRoom() != null) {
                    String multiStreamData = aweme.getLiveRoom().getMultiStreamData();
                    if (LiveOuterService.LLLLLLIL() != null && LiveOuterService.LLLLLLIL().getLive() != null) {
                        LiveOuterService.LLLLLLIL().getLive().getLivePlayController();
                    }
                    if (!TextUtils.isEmpty("") && "".equals(multiStreamData)) {
                        bundle2.putString("live.intent.extra.PULL_SHARE_URL", aweme.getLiveRoom().getMultiStreamData());
                        if (room.getStreamUrl() != null && room.getStreamUrl().sdkParamsMap != null) {
                            bundle2.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
                        }
                        bundle2.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", aweme.getLiveRoom().getMultiStreamDefaultQualitySdkKey());
                        if (aweme.getLiveRoom().getStreamUrlExtraSafely().getSrConfig() != null) {
                            bundle2.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ENABLED", aweme.getLiveRoom().getStreamUrlExtraSafely().getSrConfig().isEnabled());
                            bundle2.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ANTI_ALIAS", aweme.getLiveRoom().getStreamUrlExtraSafely().getSrConfig().isAntiAlias());
                            bundle2.putInt("live.intent.extra.EXTRA_STREAM_SR_STRENGTH", aweme.getLiveRoom().getStreamUrlExtraSafely().getSrConfig().getStrength());
                        }
                        if (aweme.getLiveRoom() != null && (streamType = room.getStreamType()) != null) {
                            bundle2.putInt("live.intent.extra.STREAM_TYPE", streamType.ordinal());
                        }
                    }
                    C928740aAP.LJIIIIZZ(getActivity(), aweme.getAuthor(), "homepage_fresh", bundle2, view);
                    return;
                }
                C928740aAP.LJII(getActivity(), null, aweme.getAuthor(), "homepage_fresh", bundle2);
                return;
            }
            if (C554210Lhg.LIZ) {
                DetailFeedManager.LIZJ(getActivity());
            }
            InterfaceC20123613hn interfaceC20123613hnLJ = C20123413hl.LJ(str);
            if (interfaceC20123613hnLJ != null) {
                interfaceC20123613hnLJ.LIZJ(1, "is_staggered");
            }
            OV(view, aweme, str);
            VideoPreLoadHelper.LIZ(aweme);
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("feed_enter");
            mobClickObtain2.setLabelName("homepage_fresh");
            mobClickObtain2.setValue(aweme.getAid());
            mobClickObtain2.setJsonObject(RequestIdService.LJ().LIZ(7, aweme));
            MobClickHelper.onEvent(mobClickObtain2);
            C19893212lj.LJI(str);
            C1289590jYQ.LJIIIIZZ();
        }
    }
}
