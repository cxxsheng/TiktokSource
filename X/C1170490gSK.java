package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchCheckLastShowPageIndexCacheAB;
import com.ss.android.ugc.aweme.discover.ui.rs.SearchIntervalMob;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLaunchIntervalMobExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictPrefetchExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchInterPrefetchTimingSettingsNonFeed;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.helper.SearchColdBootHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceDegradationAB;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0gSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170490gSK {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static void LIZJ(SearchEnterParam searchEnterParam, boolean z) {
        if (z || !C1168140gOX.LJIIJJI(searchEnterParam)) {
            return;
        }
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if ((!NewHubbleHomePageSearchPlan.LIZ() || !C1168140gOX.LJIIJJI(searchEnterParam)) && SearchInterPrefetchTimingSettingsNonFeed.INSTANCE.getEnable()) {
            if (!searchEnterParam.getCoinTouchPrefetch()) {
                C1169080gQ3.LIZ.prefetchCoinData(searchEnterParam);
            }
            if (!searchEnterParam.getHotTouchPrefetch()) {
                C1169080gQ3.LIZ.prefetchHotBoard(searchEnterParam);
            }
            SearchIntermediatePrefetcher.LIZIZ.LIZ(searchEnterParam, null);
        }
    }

    public static void LJFF(Context context, Intent intent, Bundle bundle) {
        if (context instanceof Activity) {
            LJ(context, intent, bundle);
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        LJ(currentActivity, intent, null);
    }

    public static void LJ(Context context, Intent intent, Bundle bundle) {
        if (bundle != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchPageLauncher: startActivity with intent & options, ");
            sb.append(bundle);
            C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
            return;
        }
        C1181120gjT.LIZLLL("SearchLog", "SearchPageLauncher: startActivity with intent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZ(android.content.Context r15, com.ss.android.ugc.aweme.search.model.SearchEnterParam r16, com.ss.android.ugc.aweme.search.model.SearchResultParam r17) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1170490gSK.LIZ(android.content.Context, com.ss.android.ugc.aweme.search.model.SearchEnterParam, com.ss.android.ugc.aweme.search.model.SearchResultParam):android.content.Intent");
    }

    public static boolean LIZIZ(SearchEnterParam searchEnterParam, Boolean bool, long j, int i) {
        if ((i & 2) != 0) {
            bool = Boolean.TRUE;
        }
        if ((i & 4) != 0) {
            j = 1000;
        }
        if (!NewHubbleHomePageSearchPlan.LIZ() || searchEnterParam.isPassiveSearch()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - LIZ;
            if (!SearchPredictPrefetchExperiment.LIZ()) {
                LIZ = jCurrentTimeMillis;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canLaunch timeInterval：");
            sb.append(j2);
            C1181120gjT.LIZLLL("SearchPageLauncher", StringBuilderCache.release(sb));
            if (j2 < j) {
                return false;
            }
            if (SearchPredictPrefetchExperiment.LIZ() && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                LIZ = jCurrentTimeMillis;
            }
        }
        return true;
    }

    public static void LIZLLL(final Context context, SearchResultParam searchResultParam, SearchEnterParam searchEnterParam, final Bundle bundle, Uri uri, long j, int i) throws JSONException {
        String strValueOf;
        List<String> listLIZ;
        FragmentActivity fragmentActivityLJJIJLIJ = null;
        if ((i & 8) != 0) {
            bundle = null;
        }
        if ((i & 16) != 0) {
            uri = null;
        }
        if ((i & 32) != 0) {
            j = 1000;
        }
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if (context instanceof SearchResultActivity) {
            TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ((FragmentActivity) context);
            if (Intrinsics.areEqual(tabFeedManagerLIZ.cl1().LJFF.LIZ, LiveAudienceAvatarConfig.DEFAULT)) {
                C1170320gS3.LIZ = tabFeedManagerLIZ.m9();
            }
        }
        if (LIZIZ(searchEnterParam, null, j, 2) && context != null) {
            if (C1168060gOP.LIZIZ(searchEnterParam).LJII() && (((C1168060gOP.LIZIZ(searchEnterParam).LJIILIIL() && AppContextManager.INSTANCE.isLegou()) || C0UZ2.LIZ(uri)) && uri != null)) {
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null) {
                    ecommerceServiceLIZIZ.LJJJJIZL(context, uri, true);
                    return;
                }
                return;
            }
            Iterator<InterfaceC1170510gSM> it = C0Z83.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1170510gSM next = it.next();
                if (next != null) {
                    next.LJJIJIIJIL();
                }
            }
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8, 1}, 2000L, JatoTrigger.SEARCH_PAGE_LAUNCH);
            final Intent intentLIZ = LIZ(context, searchEnterParam, searchResultParam);
            if (((Boolean) SearchCheckLastShowPageIndexCacheAB.LIZ.getValue()).booleanValue()) {
                C1176270gbe.LJIILIIL = C1176270gbe.LJIIL;
            }
            C1176270gbe.LJIILJJIL = uri;
            if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                String keyword = searchResultParam.getKeyword();
                if (keyword != null && keyword.length() != 0) {
                    C898900Z8b c898900Z8b = C898890Z8a.LIZ;
                    if (c898900Z8b != null) {
                        listLIZ = c898900Z8b.LIZIZ();
                        if (listLIZ != null) {
                            Task.callInBackground(new Callable() { // from class: X.0gvs
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-search_requset_net_trytolocate_cache_first", "");
                                    try {
                                        if (C180200ft.LIZ || SystemClock.elapsedRealtime() - C1188820gvt.LIZ >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                                            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                                            if (companion.isLocationPermissionsGranted()) {
                                                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-search_requset_net_trytolocate_cache_first"), C1188820gvt.LIZIZ);
                                                C1188820gvt.LIZ = SystemClock.elapsedRealtime();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } finally {
                                        if (zTransmitTokenInfo) {
                                            BPEATransmit.restore();
                                        }
                                    }
                                }
                            });
                        }
                    }
                } else {
                    C898900Z8b c898900Z8b2 = C898890Z8a.LIZ;
                    if (c898900Z8b2 != null) {
                        listLIZ = c898900Z8b2.LIZ();
                        if (listLIZ != null && CollectionsKt___CollectionsKt.contains(listLIZ, searchEnterParam.getEnterSearchFrom())) {
                            Task.callInBackground(new Callable() { // from class: X.0gvs
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-search_requset_net_trytolocate_cache_first", "");
                                    try {
                                        if (C180200ft.LIZ || SystemClock.elapsedRealtime() - C1188820gvt.LIZ >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                                            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                                            if (companion.isLocationPermissionsGranted()) {
                                                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-search_requset_net_trytolocate_cache_first"), C1188820gvt.LIZIZ);
                                                C1188820gvt.LIZ = SystemClock.elapsedRealtime();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } finally {
                                        if (zTransmitTokenInfo) {
                                            BPEATransmit.restore();
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "homepage_hot") && !searchEnterParam.isPassiveSearch()) {
                SearchPerformanceDegradationAB.LIZJ("start", "start_to_net", new Runnable() { // from class: X.0gLA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(SearchPerformanceDegradationAB.LIZIZ().LIZ(), "delay_main_thread")) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long jLIZJ = (jCurrentTimeMillis - C1170490gSK.LIZIZ) - SearchPerformanceDegradationAB.LIZIZ().LIZJ();
                            C1170490gSK.LIZIZ = jCurrentTimeMillis;
                            if (jLIZJ >= 1000) {
                                C1170490gSK.LJFF(context, intentLIZ, bundle);
                                return;
                            }
                            return;
                        }
                        C1170490gSK.LJFF(context, intentLIZ, bundle);
                    }
                });
                return;
            } else {
                LJFF(context, intentLIZ, bundle);
                return;
            }
        }
        C1181120gjT.LIZLLL("SearchPageLauncher", "launch failed");
        if (!((Boolean) SearchLaunchIntervalMobExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        SearchIntervalMob searchIntervalMob = new SearchIntervalMob();
        searchIntervalMob.LJJIJIIJI(searchEnterParam.getEnterSearchFrom());
        searchIntervalMob.LJJIJIL(searchEnterParam.getGroupId());
        searchIntervalMob.LJJIJIIJIL(searchEnterParam.getEnterGroupId());
        searchIntervalMob.LJJIFFI(searchEnterParam.getAuthorId());
        searchIntervalMob.LJJJ(searchEnterParam.getPreviousPage());
        searchIntervalMob.LJJLIIIJLLLLLLLZ(searchEnterParam.getPoiId());
        searchIntervalMob.LJJLIIIJJI(searchEnterParam.getSpuId());
        searchIntervalMob.LJJJLL(searchEnterParam.getEnterFromSecond());
        searchIntervalMob.LJJLIIIIJ(searchEnterParam.getHomepageMallSearchStyle());
        if (searchEnterParam.getHomepageMallSearchButton() == null) {
            strValueOf = null;
        } else {
            strValueOf = String.valueOf(searchEnterParam.getHomepageMallSearchButton());
        }
        searchIntervalMob.LJJLI(strValueOf);
        searchIntervalMob.LJJI("launch_type", SearchColdBootHelper.INSTANCE.getLaunchTypeValue());
        Intrinsics.checkNotNull(searchIntervalMob, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        String lifeParams = searchEnterParam.getLifeParams();
        if (lifeParams != null) {
            searchIntervalMob.LJJI("life_params", lifeParams);
        }
        Intrinsics.checkNotNull(searchIntervalMob, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        String searchFrom = searchResultParam.getSearchFrom();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchIntervalMob.LJ("search_from", searchFrom, c8398039t);
        searchIntervalMob.LIZLLL("search_entrance_style", searchEnterParam.getHomepageMallSearchStyle());
        if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "search_widget")) {
            searchIntervalMob.LJ("widget_type", searchEnterParam.getWidgetType(), c8398039t);
            searchIntervalMob.LJ("add_widget_type", searchEnterParam.getAddWidgetType(), c8398039t);
            searchIntervalMob.LJ("widget_tool_type", searchEnterParam.getWidgetToolType(), c8398039t);
            searchIntervalMob.LJ("widget_install_type", searchEnterParam.getWidgetInstallType(), c8398039t);
            searchIntervalMob.LIZLLL("words_content", searchEnterParam.getWordsContent());
        }
        String str = "others_homepage";
        if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "others_homepage")) {
            searchIntervalMob.LIZLLL("homepage_author_id", searchEnterParam.getAuthorId());
            if (C1168140gOX.LJIIIZ(searchEnterParam)) {
                str = "personal_homepage";
            }
            searchIntervalMob.LJJIJIIJI(str);
            searchIntervalMob.LJJJ(searchEnterParam.getPreviousPage());
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            fragmentActivityLJJIJLIJ = iSearchBusinessServiceLIZIZ.LJJIJLIJ();
        }
        searchIntervalMob.LIZLLL("page_type", C1164640gIt.LIZ(fragmentActivityLJJIJLIJ));
        searchIntervalMob.post();
    }
}
