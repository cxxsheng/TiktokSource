package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike.GuessLikeFeedCacheAbility;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike.GuessLikeFeedUIAbility;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponFeedAnniexLifecycleOpt;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikePageInitData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyGrouponTabIdToBtmcConfig;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0bcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984530bcO extends Fragment implements InterfaceC983250baK, InterfaceC985750beM, InterfaceC985210bdU, LazyFragmentPagerAdapter.Laziable, SceneInterface {
    public InterfaceC973680bKt c;
    public C983450bae d;
    public C982670bZO e;
    public GuessLikeContainer g;
    public GuessLikeRecyclerView h;
    public C984570bcS k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2765m;
    public C984610bcW n;
    public NearbyC2HomepageRequestViewModel o;
    public long r;
    public String f = vV();
    public final C984620bcX j = new C984620bcX();
    public final String p = "GrouponFeedSaas";
    public final long q = System.currentTimeMillis();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/aweme/groupon/bizmodule/multitab/fragment/GrouponSaasFeedFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GrouponSaasFeedFragment";
    }

    @Override // X.InterfaceC985750beM
    public final C984610bcW B8() {
        return this.n;
    }

    @Override // X.InterfaceC983560bap
    public final C984620bcX uD() {
        return this.j;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC982730bZU Dq() {
        return this.j.LIZLLL;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC983750bb8 bC() {
        return this.j.LJ;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC983730bb6 o4() {
        return this.j.LIZJ;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC982860bZh s0() {
        return this.j.LIZIZ;
    }

    @Override // X.InterfaceC983560bap
    public final void showLoading() {
        GuessLikeContainer guessLikeContainer = this.g;
        if (guessLikeContainer != null) {
            guessLikeContainer.LJJIIZ();
        }
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC983740bb7 xR() {
        return this.j.LIZ;
    }

    @Override // X.InterfaceC985750beM
    public final boolean Si() {
        InterfaceC983730bb6 interfaceC983730bb6 = this.j.LIZJ;
        if (interfaceC983730bb6 != null) {
            return interfaceC983730bb6.Si();
        }
        return false;
    }

    @Override // X.InterfaceC985750beM
    public final NearbyPageType getPageType() {
        return wV().getPageType();
    }

    public final InterfaceC973680bKt wV() {
        InterfaceC973680bKt interfaceC973680bKt = this.c;
        if (interfaceC973680bKt != null) {
            return interfaceC973680bKt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("c2Context");
        return null;
    }

    public final C983450bae xV() {
        C983450bae c983450bae = this.d;
        if (c983450bae != null) {
            return c983450bae;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currTabViewModel");
        return null;
    }

    public final C982670bZO zV() {
        C982670bZO c982670bZO = this.e;
        if (c982670bZO != null) {
            return c982670bZO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedContext");
        return null;
    }

    @Override // X.InterfaceC985750beM
    public final boolean no() {
        C972830bJW<C2FullLinkFmpComponent> c972830bJW = C2FullLinkFmpComponent.LJLJL;
        C2FullLinkFmpComponent c2FullLinkFmpComponentLIZIZ = C976990bQE.LIZIZ(getPageType());
        if (c2FullLinkFmpComponentLIZIZ != null) {
            return c2FullLinkFmpComponentLIZIZ.LJIILLIIL;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C984570bcS c984570bcS = this.k;
        if (c984570bcS == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c984570bcS = null;
        }
        c984570bcS.onDestroy();
    }

    public final boolean uV() {
        C988440bih c988440bih = wV().getLifecycleOwner().b;
        if (c988440bih != null && c988440bih.a && xV().LIZJ) {
            return true;
        }
        return false;
    }

    public final String vV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strHexDigest);
        return strHexDigest;
    }

    public final void BV() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first", "");
        try {
            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first"), null);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.InterfaceC985750beM
    public final void IB() {
        FeedTabInfo feedTabInfo = xV().LJIILL;
        if (feedTabInfo != null) {
            String tabName = feedTabInfo.getTabName();
            if (tabName == null) {
                tabName = "";
            }
            C983680bb1.LIZLLL(new C983670bb0(tabName, C547560LSt.LIZIZ(0, Integer.valueOf(feedTabInfo.getTabId())), xV().LJIILLIIL + 1, feedTabInfo.getRedDot()), NearbyPageType.TAB_GROUP_BUY);
        }
    }

    @Override // X.InterfaceC985750beM
    public final void LLILZLL() {
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_FEED_TAB, null, null, Integer.valueOf(zV().LJFF), null, false, null, 0, 492), wV().getPageType());
    }

    @Override // X.InterfaceC985750beM
    public final Boolean hl() {
        boolean z;
        Integer value = xV().LJFF.getValue();
        int i = xV().LIZ;
        if (value != null && value.intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.InterfaceC985750beM
    public final Map<String, Object> hs() {
        String strLIZ;
        C972830bJW<GrouponBsrSessionManager> c972830bJW = GrouponBsrSessionManager.LIZIZ;
        GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(wV().getPageType());
        if (grouponBsrSessionManagerLIZ != null && (strLIZ = grouponBsrSessionManagerLIZ.LIZ(false)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("groupon_bsr_session_id", strLIZ);
            linkedHashMap.put("guess_like_bsr_session_id", strLIZ);
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (uV()) {
            CV("onPause");
            return;
        }
        if (xV().LIZJ) {
            C984570bcS c984570bcS = this.k;
            if (c984570bcS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984570bcS = null;
            }
            c984570bcS.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        final C984720bch c984720bch;
        super.onResume();
        if (uV()) {
            CV("onResume");
            return;
        }
        if (xV().LIZJ) {
            C984570bcS c984570bcS = this.k;
            InterfaceC991760bo3 scrollStrategy = null;
            if (c984570bcS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984570bcS = null;
            }
            c984570bcS.onResume();
            GuessLikeRecyclerView guessLikeRecyclerView = this.h;
            if (guessLikeRecyclerView != null) {
                scrollStrategy = guessLikeRecyclerView.getScrollStrategy();
            }
            if ((scrollStrategy instanceof C984720bch) && (c984720bch = (C984720bch) scrollStrategy) != null) {
                TimonTransmit.android_view_View_post(c984720bch.a, new Runnable() { // from class: X.0bcj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C984720bch c984720bch2 = c984720bch;
                        int i = c984720bch2.f;
                        int i2 = c984720bch2.e;
                        if (i != i2) {
                            int i3 = i2 - i;
                            if (c984720bch2.a.isAttachedToWindow()) {
                                Integer value = c984720bch.b.LJFF.getValue();
                                int i4 = c984720bch.b.LIZ;
                                if (value != null && value.intValue() == i4) {
                                    InterfaceC985200bdT interfaceC985200bdT = c984720bch.c;
                                    if (interfaceC985200bdT != null) {
                                        interfaceC985200bdT.LIZIZ(0, i3);
                                    }
                                    C984720bch c984720bch3 = c984720bch;
                                    c984720bch3.f = c984720bch3.e;
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC985750beM
    public final void Mb() {
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.o;
        if (nearbyC2HomepageRequestViewModel != null && nearbyC2HomepageRequestViewModel.d) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.r;
        if (0 <= j && j < 501) {
            return;
        }
        this.r = jCurrentTimeMillis;
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.LOAD_MORE, null, null, Integer.valueOf(zV().LJFF), null, false, null, 0, 492), wV().getPageType());
        if (NearbyC2FeedSlowMethodExp.LIZ()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bdL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.BV();
                }
            });
        } else {
            BV();
        }
    }

    @Override // X.InterfaceC985750beM
    public final Map<String, Object> U7() {
        String strLJIIL;
        MutableLiveData<C973460bKX> mutableLiveData;
        C973460bKX value;
        NearbyC2HomepageInfo nearbyC2HomepageInfo;
        String serverTransParams;
        String str;
        String name;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NearbyPageType pageType = wV().getPageType();
        if (TextUtils.isEmpty(C1006140cBF.LJIIL(pageType))) {
            strLJIIL = C1006140cBF.LIZLLL(pageType);
        } else {
            strLJIIL = C1006140cBF.LJIIL(pageType);
        }
        linkedHashMap.put("city", strLJIIL);
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(wV().getPageType());
        if (cityBeanLJIIJ != null && (name = cityBeanLJIIJ.getName()) != null) {
            linkedHashMap.put("roam_city_name", name);
        }
        NearbyCities.CityBean cityBeanLJIIJ2 = C1006140cBF.LJIIJ(wV().getPageType());
        if (cityBeanLJIIJ2 != null && (str = cityBeanLJIIJ2.roamCityCode) != null) {
            linkedHashMap.put("roam_city_code", str);
        }
        linkedHashMap.put("page_type", Integer.valueOf(wV().getPageType().getServerCode()));
        String strLIZ = C891403Tp.LIZ();
        if (strLIZ != null) {
            linkedHashMap.put("feed_feature_channel", strLIZ);
        }
        NearbyPageType pageType2 = wV().getPageType();
        Intrinsics.checkNotNullParameter(pageType2, "pageType");
        linkedHashMap.put("feed_origin_gid_info", C976740bPp.LIZ(null, pageType2).LIZIZ);
        linkedHashMap.put("feed_tab_id", Integer.valueOf(xV().LIZ));
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.o;
        if (nearbyC2HomepageRequestViewModel != null && (mutableLiveData = nearbyC2HomepageRequestViewModel.i) != null && (value = mutableLiveData.getValue()) != null && (nearbyC2HomepageInfo = value.s) != null && (serverTransParams = nearbyC2HomepageInfo.getServerTransParams()) != null) {
            linkedHashMap.put("server_trans_param", serverTransParams);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC985750beM
    public final Map<String, Object> getTrackParams() {
        boolean z;
        boolean z2;
        Map<String, String> mapJe;
        String strLIZIZ;
        String str;
        String strLJIIIIZZ;
        List<FeedTabInfo> listO7;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapHs = hs();
        if (mapHs == null) {
            mapHs = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapHs);
        String strLJII = NearbyC2CardMobUtils.LJII(wV().getPageType());
        String str2 = "";
        if (strLJII == null) {
            strLJII = "";
        }
        linkedHashMap.put("tab_city", strLJII);
        C980760bWJ c980760bWJ = (C980760bWJ) wV().LIZJ(C980760bWJ.class);
        if (c980760bWJ != null) {
            linkedHashMap.put("groupon_session_id", c980760bWJ.c);
            linkedHashMap.put("fresh_session_id", c980760bWJ.b);
        }
        linkedHashMap.put("feed_list_id", this.f);
        if (C989900bl3.LJIILJJIL(wV().getPageType())) {
            linkedHashMap.putAll(C989900bl3.LJ(wV().getPageType()));
        }
        boolean z3 = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(wV().getPageType());
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            linkedHashMap.put("previous_enter_from", c988060bi5LIZ.LIZJ);
            linkedHashMap.put("previous_enter_method", c988060bi5LIZ.LIZLLL);
        }
        LifecycleOwner lifecycleOwnerLIZ = C787880Uoh.LIZ(wV().getPageType());
        String strLIZ = null;
        if (lifecycleOwnerLIZ != null) {
            C984700bcf c984700bcf = C984700bcf.LIZIZ;
            InterfaceC980900bWX interfaceC980900bWXLIZIZ = c984700bcf.LIZIZ(lifecycleOwnerLIZ);
            if (interfaceC980900bWXLIZIZ != null && (listO7 = interfaceC980900bWXLIZIZ.o7()) != null && listO7.size() >= 5) {
                z2 = true;
            } else {
                z2 = false;
            }
            InterfaceC980900bWX interfaceC980900bWXLIZIZ2 = c984700bcf.LIZIZ(lifecycleOwnerLIZ);
            if (interfaceC980900bWXLIZIZ2 != null) {
                mapJe = interfaceC980900bWXLIZIZ2.Je();
            } else {
                mapJe = null;
            }
            z = true;
        } else {
            z = false;
            z2 = false;
            mapJe = null;
        }
        if (mapJe != null) {
            linkedHashMap.putAll(mapJe);
        } else if (C975920bOV.LIZIZ(wV().getPageType())) {
            C979530bUK c979530bUK = new C979530bUK(0);
            c979530bUK.LIZIZ("type", "tab_params", NearbyMonitorParameterType.METRIC);
            String strLJII2 = NearbyC2CardMobUtils.LJII(wV().getPageType());
            if (strLJII2 == null) {
                strLJII2 = "";
            }
            c979530bUK.LIZIZ("tab_city", strLJII2, NearbyMonitorParameterType.METRIC);
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(wV().getPageType());
            if (nearbyEnterStatusHelperLIZ2 != null) {
                strLIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZ();
            }
            if (strLIZ == null) {
                strLIZ = "";
            }
            c979530bUK.LIZIZ("enter_from", strLIZ, NearbyMonitorParameterType.METRIC);
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ3 = C975750bOE.LIZ(wV().getPageType());
            if (nearbyEnterStatusHelperLIZ3 == null || (strLIZIZ = nearbyEnterStatusHelperLIZ3.LIZ().LIZIZ()) == null) {
                strLIZIZ = "";
            }
            c979530bUK.LIZIZ("enter_method", strLIZIZ, NearbyMonitorParameterType.METRIC);
            String str3 = "0";
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c979530bUK.LIZIZ("has_lifecycle_owner", str, NearbyMonitorParameterType.METRIC);
            if (z2) {
                str3 = ProfileManager.VERSION;
            }
            c979530bUK.LIZIZ("multi_tab_show", str3, NearbyMonitorParameterType.METRIC);
            c979530bUK.report();
        }
        if (wV().getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            Map mapLIZ = C987290bgq.LIZ(wV().getPageType());
            Object obj = ((LinkedHashMap) mapLIZ).get("homepagelife_enter_info");
            if (!(obj instanceof String)) {
                if (obj != null && (strLJIIIIZZ = C021S.LJIIIIZZ(obj)) != null) {
                    str2 = strLJIIIIZZ;
                }
                mapLIZ.put("homepagelife_enter_info", str2);
            }
            linkedHashMap.putAll(mapLIZ);
        }
        InterfaceC983730bb6 interfaceC983730bb6 = this.j.LIZJ;
        if (interfaceC983730bb6 != null && interfaceC983730bb6.Ti()) {
            linkedHashMap.put("groupon_has_scrolled", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.InterfaceC985750beM
    public final void K1(String str) {
        if (str != null) {
            NearbyC2Search.B = str;
        }
    }

    @Override // X.InterfaceC985750beM
    public final void LO(C984860bcv cardParams) {
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        EV(cardParams);
    }

    @Override // X.InterfaceC985750beM
    public final <T extends InterfaceC983600bat> void SA(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.j.LIZJ(clazz);
    }

    @Override // X.InterfaceC985750beM
    public final Map<String, Object> CF(Map<String, Object> bcm) {
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(wV());
        if (interfaceC980900bWXLIZ != null) {
            bcm.put("life_groupon_tab_id", String.valueOf(interfaceC980900bWXLIZ.SC()));
        }
        return bcm;
    }

    @Override // X.InterfaceC985750beM
    public final void uo(C984860bcv cardParams) {
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        if (Intrinsics.areEqual(cardParams.LIZIZ, "feed_video_card")) {
            return;
        }
        EV(cardParams);
    }

    public final void CV(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" skip, isAnnieXLiteShow, state : ");
        sb.append(getLifecycle().getCurrentState());
        CrashlyticsWrapper.log("GrouponSaasFeedFragment", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC985210bdU
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        GuessLikeContainer guessLikeContainer;
        if (this.l) {
            Integer value = xV().LJFF.getValue();
            int i = xV().LIZ;
            if (value != null && value.intValue() == i && (guessLikeContainer = this.g) != null) {
                guessLikeContainer.LJIJJLI();
            }
            C984570bcS c984570bcS = this.k;
            if (c984570bcS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984570bcS = null;
            }
            c984570bcS.c.handlePauseP(c1690660tzJ);
        }
    }

    @Override // X.InterfaceC985210bdU
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        GuessLikeContainer guessLikeContainer;
        if (this.l) {
            Integer value = xV().LJFF.getValue();
            int i = xV().LIZ;
            if (value != null && value.intValue() == i && (guessLikeContainer = this.g) != null) {
                guessLikeContainer.LJIJJ();
            }
            C984570bcS c984570bcS = this.k;
            if (c984570bcS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984570bcS = null;
            }
            c984570bcS.c.handleResumeP(c1690660tzJ);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        C984610bcW c984610bcWLIZ;
        GuessLikeRecyclerView recyclerView;
        super.setUserVisibleHint(z);
        xV().LJI.setValue(Boolean.valueOf(z));
        if (z && (c984610bcWLIZ = C976310bP8.LIZ(wV().getFragment())) != null) {
            GuessLikeContainer guessLikeContainer = this.g;
            if (guessLikeContainer != null) {
                recyclerView = guessLikeContainer.getRecyclerView();
            } else {
                recyclerView = null;
            }
            c984610bcWLIZ.d = recyclerView;
        }
    }

    @Override // X.InterfaceC985750beM
    public final void uQ(String str) {
        if (Intrinsics.areEqual("click_login_card", "click_login_card")) {
            InterfaceC973680bKt c2Context = wV();
            Intrinsics.checkNotNullParameter(c2Context, "c2Context");
            C985800beR.LIZ(c2Context, "homepage_life_login_click");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(activity);
            iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
        }
    }

    public final void EV(C984860bcv c984860bcv) {
        String str = c984860bcv.LIZIZ;
        if (Intrinsics.areEqual(str, "feed_video_card")) {
            String str2 = c984860bcv.LIZJ;
            if (str2 != null) {
                NearbyC2Search.B = str2;
            }
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), wV().getPageType());
            return;
        }
        if (Intrinsics.areEqual(str, "feed_live_card")) {
            String str3 = c984860bcv.LIZJ;
            if (str3 != null && str3.length() != 0) {
                NearbyC2Search.B = str3;
            }
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), wV().getPageType());
            return;
        }
        String str4 = c984860bcv.LIZLLL;
        if (C1009520cGh.LIZ(str4)) {
            if (str4 != null) {
                NearbyC2Search.C = str4;
            }
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), wV().getPageType());
        }
        String str5 = c984860bcv.LJ;
        if (C1009520cGh.LIZ(str5)) {
            if (str5 != null) {
                NearbyC2Search.D = str5;
            }
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), wV().getPageType());
        }
        String str6 = c984860bcv.LJFF;
        if (!C1009520cGh.LIZ(str6)) {
            return;
        }
        if (str6 != null) {
            NearbyC2Search.B = str6;
            NearbyC2Search.C = "";
            NearbyC2Search.D = "";
        }
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), wV().getPageType());
    }

    @Override // X.InterfaceC985750beM
    public final void wu(String str) {
        Integer intOrNull;
        FeedTabInfo feedTabInfo = xV().LJIILL;
        if (feedTabInfo != null) {
            String tabName = feedTabInfo.getTabName();
            if (tabName == null) {
                tabName = "";
            }
            C983680bb1.LIZJ(new C983670bb0(tabName, C547560LSt.LIZIZ(0, Integer.valueOf(feedTabInfo.getTabId())), xV().LJIILLIIL + 1, feedTabInfo.getRedDot()), NearbyPageType.TAB_GROUP_BUY);
        }
        if (str == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        if (Intrinsics.areEqual(uri.getScheme(), "groupon") && Intrinsics.areEqual(uri.getHost(), "land_tab")) {
            String queryParameter = uri.getQueryParameter("target_tab_id");
            if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                int iIntValue = intOrNull.intValue();
                InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(wV().getLifecycleOwner());
                if (interfaceC975880bORLIZ != null) {
                    interfaceC975880bORLIZ.cu(iIntValue);
                    return;
                }
                return;
            }
            return;
        }
        SmartRouter.buildRoute(getContext(), str).open();
    }

    @Override // X.InterfaceC985750beM
    public final <T extends InterfaceC983600bat> void TQ(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.j.LIZIZ(clazz, ability);
    }

    @Override // X.InterfaceC985750beM
    public final String VT(View view, String grouponBtmDValue) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(grouponBtmDValue, "grouponBtmDValue");
        HashMap map = (HashMap) NearbyGrouponTabIdToBtmcConfig.LIZIZ.getValue();
        String strLIZ = C983810bbE.LIZ(NearbyPageType.TAB_GROUP_BUY, grouponBtmDValue);
        String strLIZ2 = C983690bb2.LIZ(C984700bcf.LIZIZ.LIZ(wV()));
        if (!map.isEmpty() && strLIZ2 != null && strLIZ2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ2);
            sb.append('.');
            sb.append(grouponBtmDValue);
            return StringBuilderCache.release(sb);
        }
        return strLIZ;
    }

    public final void AV(InterfaceC973680bKt c2Context, C983450bae currTabViewModel) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(currTabViewModel, "currTabViewModel");
        this.c = c2Context;
        this.d = currTabViewModel;
        this.n = C976310bP8.LIZ(c2Context.getFragment());
        C983450bae c983450baeXV = xV();
        InterfaceC973680bKt interfaceC973680bKtWV = wV();
        C990460blx lifecycleOwner = wV().getLifecycleOwner();
        Context context = wV().getFragment().getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.e = new C982670bZO(this, c983450baeXV, interfaceC973680bKtWV, C984980bd7.LIZ(fragmentActivity), lifecycleOwner, xV().LIZ, xV().LIZIZ, this);
        C982670bZO c982670bZOZV = zV();
        if (c982670bZOZV != null) {
            C984620bcX c984620bcX = this.j;
            GuessLikeFeedUIAbility guessLikeFeedUIAbility = new GuessLikeFeedUIAbility(c982670bZOZV);
            c984620bcX.getClass();
            c984620bcX.LIZ = guessLikeFeedUIAbility;
            C984620bcX c984620bcX2 = this.j;
            C984310bc2 c984310bc2 = new C984310bc2(c982670bZOZV);
            c984620bcX2.getClass();
            c984620bcX2.LIZIZ = c984310bc2;
            C984620bcX c984620bcX3 = this.j;
            C983820bbF c983820bbF = new C983820bbF(c982670bZOZV);
            c984620bcX3.getClass();
            c984620bcX3.LIZJ = c983820bbF;
            C984620bcX c984620bcX4 = this.j;
            C983150baA c983150baA = new C983150baA(c982670bZOZV);
            c984620bcX4.getClass();
            c984620bcX4.LIZLLL = c983150baA;
            if (xV().LIZ == FeedTab.RECOMMEND.getTabId()) {
                C984620bcX c984620bcX5 = this.j;
                GuessLikeFeedCacheAbility guessLikeFeedCacheAbility = new GuessLikeFeedCacheAbility(c982670bZOZV);
                c984620bcX5.getClass();
                c984620bcX5.LJ = guessLikeFeedCacheAbility;
            }
        }
        this.o = C981910bYA.LIZ(c2Context.getFragment(), c2Context.getPageType());
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01eI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C422801dv c422801dv = C422801dv.LIZ;
                String str = this.a.p;
                try {
                    C422801dv.LIZ.getClass();
                    Map<C423701e4, Object> map = C422801dv.LIZJ;
                    Object obj = null;
                    if (map.containsKey(new C423701e4(str, "life_mall_scroll_prerender_config"))) {
                        Object obj2 = ((LinkedHashMap) map).get(new C423701e4(str, "life_mall_scroll_prerender_config"));
                        if (obj2 instanceof C967650bBA) {
                            obj = obj2;
                        }
                        return;
                    }
                    JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_mall_scroll_prerender_config");
                    if (jsonElementLIZ != null) {
                        Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C967650bBA>() { // from class: X.01eJ
                        }.getType());
                        if (objFromJson instanceof C967650bBA) {
                            obj = objFromJson;
                        }
                        obj = (C967650bBA) obj;
                    }
                    map.put(new C423701e4(str, "life_mall_scroll_prerender_config"), obj);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.mul.fra.GrouponSaasFeedFragment$preGenPreRenderConfig$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        return;
                    }
                    throw new KotlinNothingValueException();
                }
            }
        });
    }

    @Override // X.InterfaceC985750beM
    public final void pC(long j, String str, Map mobMap) {
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        InterfaceC985000bd9 interfaceC985000bd9LIZ = C847603Ct.LIZIZ.LIZ(wV().getLifecycleOwner());
        if (interfaceC985000bd9LIZ != null) {
            interfaceC985000bd9LIZ.tJ0(str, j, wV().getPageType(), mobMap);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        LifecycleOwner c990470bly;
        GuessLikeRecyclerView recyclerView;
        InterfaceC984800bcp interfaceC984800bcp;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC984800bcp interfaceC984800bcp2;
        InterfaceC984800bcp interfaceC984800bcp3;
        InterfaceC984800bcp interfaceC984800bcp4;
        long jCurrentTimeMillis;
        InterfaceC979830bUo feedPlayStrategy;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d26bb, viewGroup, false);
        C984570bcS c984570bcS = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.g = (GuessLikeContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root);
            if (GrouponFeedAnniexLifecycleOpt.LIZ()) {
                c990470bly = new C990470bly(this, wV().getLifecycleOwner().b);
            } else {
                c990470bly = this;
            }
            GuessLikeContainer guessLikeContainer = this.g;
            if (guessLikeContainer != null) {
                guessLikeContainer.LJJ(c990470bly, wV().getLifecycleOwner(), new C991020bmr(true, true, true, false, CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(7.0f), Float.valueOf(5.5f), Float.valueOf(0.0f), Float.valueOf(5.5f)}), true, xV().LIZ, C1000490c28.LIZJ()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String enterFrom = wV().getPageType().getEnterFrom();
            linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(wV().getPageType()));
            linkedHashMap.put("enter_from", enterFrom);
            String str = this.p;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append(System.currentTimeMillis());
            String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(strHexDigest);
            GuessLikePageInitData guessLikePageInitData = new GuessLikePageInitData(str, enterFrom, strHexDigest, null, linkedHashMap, "", null);
            GuessLikeContainer guessLikeContainer2 = this.g;
            if (guessLikeContainer2 != null) {
                recyclerView = guessLikeContainer2.getRecyclerView();
            } else {
                recyclerView = null;
            }
            this.h = recyclerView;
            if (recyclerView != null) {
                recyclerView.setScrollStrategy(new C984720bch(recyclerView, xV()));
            }
            C982670bZO c982670bZOZV = zV();
            GuessLikeContainer guessLikeContainer3 = this.g;
            c982670bZOZV.LJIIL = guessLikeContainer3;
            if (guessLikeContainer3 != null) {
                guessLikeContainer3.setHostAbility(this);
            }
            GuessLikeContainer guessLikeContainer4 = this.g;
            if (guessLikeContainer4 != null) {
                guessLikeContainer4.setInitData(guessLikePageInitData);
            }
            GuessLikeContainer guessLikeContainer5 = this.g;
            if (guessLikeContainer5 != null && (feedPlayStrategy = guessLikeContainer5.getFeedPlayStrategy()) != null) {
                feedPlayStrategy.LIZIZ(C997530bxM.LIZ);
            }
            GuessLikeContainer guessLikeContainer6 = this.g;
            if (guessLikeContainer6 != null) {
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(wV().getPageType());
                if (nearbyC2FmpManagerLIZIZ != null) {
                    jCurrentTimeMillis = nearbyC2FmpManagerLIZIZ.LJIJ;
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                guessLikeContainer6.LJJIFFI(new C998070byE(jCurrentTimeMillis, null, null), new C991160bn5(this.q), new JSONObject());
            }
            C982670bZO c982670bZOZV2 = zV();
            C984570bcS c984570bcS2 = new C984570bcS(c982670bZOZV2);
            this.k = c984570bcS2;
            c982670bZOZV2.LJ = c984570bcS2;
            InterfaceC983740bb7 interfaceC983740bb7 = this.j.LIZ;
            if ((interfaceC983740bb7 instanceof InterfaceC984800bcp) && (interfaceC984800bcp4 = (InterfaceC984800bcp) interfaceC983740bb7) != null) {
                c984570bcS2.LIZIZ(interfaceC984800bcp4);
            }
            InterfaceC982860bZh interfaceC982860bZh = this.j.LIZIZ;
            if (interfaceC982860bZh instanceof InterfaceC984800bcp) {
                interfaceC984800bcp = (InterfaceC984800bcp) interfaceC982860bZh;
            } else {
                interfaceC984800bcp = null;
            }
            if (interfaceC984800bcp != null) {
                C984570bcS c984570bcS3 = this.k;
                if (c984570bcS3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                    c984570bcS3 = null;
                }
                c984570bcS3.LIZIZ(interfaceC984800bcp);
            }
            InterfaceC982730bZU interfaceC982730bZU = this.j.LIZLLL;
            if ((interfaceC982730bZU instanceof InterfaceC984800bcp) && (interfaceC984800bcp3 = (InterfaceC984800bcp) interfaceC982730bZU) != null) {
                C984570bcS c984570bcS4 = this.k;
                if (c984570bcS4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                    c984570bcS4 = null;
                }
                c984570bcS4.LIZIZ(interfaceC984800bcp3);
            }
            InterfaceC983730bb6 interfaceC983730bb6 = this.j.LIZJ;
            if ((interfaceC983730bb6 instanceof InterfaceC984800bcp) && (interfaceC984800bcp2 = (InterfaceC984800bcp) interfaceC983730bb6) != null) {
                C984570bcS c984570bcS5 = this.k;
                if (c984570bcS5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                    c984570bcS5 = null;
                }
                c984570bcS5.LIZIZ(interfaceC984800bcp2);
            }
            C984570bcS c984570bcS6 = this.k;
            if (c984570bcS6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            } else {
                c984570bcS = c984570bcS6;
            }
            c984570bcS.LJJJJLL();
            InterfaceC983750bb8 interfaceC983750bb8 = this.j.LJ;
            if (interfaceC983750bb8 != null) {
                interfaceC983750bb8.LJIILLIIL();
            }
            C984610bcW c984610bcW = this.n;
            if (c984610bcW != null && (mutableLiveData = c984610bcW.c) != null) {
                mutableLiveData.observe(getViewLifecycleOwner(), new C507100Jnt(new ALambdaS907S0100000_23(this, 78)));
            }
            xV().LJIIL.observe(getViewLifecycleOwner(), new C507100Jnt(new ALambdaS907S0100000_23(this, 79)));
            xV().LJFF.observe(getViewLifecycleOwner(), new C507100Jnt(new ALambdaS907S0100000_23(this, 80)));
            xV().LJI.observe(getViewLifecycleOwner(), new C507100Jnt(new ALambdaS907S0100000_23(this, 81)));
            xV().LJIJ.observe(getViewLifecycleOwner(), new C507100Jnt(new ALambdaS907S0100000_23(this, 82)));
            xV().LJIJI.observe(getViewLifecycleOwner(), new C507100Jnt(new ALambdaS907S0100000_23(this, 83)));
            this.l = true;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
