package X;

import Y.ACallableS121S0200000_26;
import Y.ACallableS409S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.reflect.TypeToken;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.transcode.net.TranscodingApi;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchSchemaMonitorEvent;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxListenerRefHolder;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics;
import com.ss.android.ugc.aweme.discover.mob.SearchMetricsParam;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.settings.SearchTransferSetting;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.MusicLyricMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OnLoadMoreRequestMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OpenDetailVideoListMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OpenFullSongMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OpenMixVideoMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.PlayMusicBridge;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.PlayMusicStatusMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.PreDownloadResourceMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.SearchMusicActionBridge;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.UpdateGeneralSearchBackgroundMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenSearchVideoDetailMethod;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.SearchCommand;
import com.ss.android.ugc.aweme.search.abtest.settings.PitayaSource;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.ai.router.SearchAiRouterInterceptor;
import com.ss.android.ugc.aweme.search.ai.router.SearchOriginalPageRouterInterceptor;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper;
import com.ss.android.ugc.aweme.search.interceptor.SearchInterceptor;
import com.ss.android.ugc.aweme.search.interceptor.SearchSwitchTabInterceptor;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.WebFeedbackResponse;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import com.ss.android.ugc.aweme.search.preload.Api;
import com.ss.android.ugc.aweme.search.preload.SearchForecastDataResponse;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetGuideHelper;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetOperator;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0gwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1189040gwF implements ISearchService {
    public WeakReference<Activity> LIZIZ;

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void B(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void LJJIII(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void LLIILZL(Aweme aweme, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void LLJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public IJavaMethod LLLFZ(IESJsBridge iESJsBridge) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void LLLIILIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public List<Aweme> LLLILZJ(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public IJavaMethod LLLLJ(IESJsBridge iESJsBridge) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public String LLLLLLZZ(Aweme aweme) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void LLLLZLLIL(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public boolean LLZIL(Aweme aweme, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public void O(Context context, MentionTextView mentionTextView, Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public IJavaMethod Y(IESJsBridge iESJsBridge) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y0O F() {
        return C0Y06.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1070720drP LL() {
        return new InterfaceC1070720drP() { // from class: X.0gwI
            @Override // X.InterfaceC1070720drP
            public final void LIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                SearchCommand.LIZLLL(uri);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1220510hl0 LLILZ() {
        return SearchLynxListenerRefHolder.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1169670gR0 LLJILJILJ() {
        return SearchIntermediatePrefetcher.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchResultStatistics LLLZ() {
        return SearchResultStatistics.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final WeakReference<Activity> Q() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchCaptionHelper z() {
        return C1217350hfu.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public List<Class<? extends IDLXBridgeMethod>> I() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC20711315uO LLIIIZ() {
        return new InterfaceC20711315uO() { // from class: X.1BkQ
            @Override // X.InterfaceC20711315uO
            public final Task<WebFeedbackResponse> requestFeedback(int i, String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                TranscodingApi.LIZ.getClass();
                return TranscodingApi.Companion.LIZ().requestFeedback(i, content);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLI() {
        return C1176270gbe.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLILI() {
        C2249061Cth.LIZ(SearchResultActivity.class, "aweme://search");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZ() {
        SearchHistoryManager.LJI("").LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIIJ() {
        EventBusWrapper.post(new Object() { // from class: X.0YaO
        });
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ItemMobParam r() {
        C878160YQh.LIZ.getClass();
        return C878160YQh.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String E() {
        SearchCommonMobParam searchCommonMobParamLIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            return searchCommonMobParamLIZ.LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchEnterParam LLIIIILZ() {
        Activity activity;
        WeakReference<Activity> weakReference = this.LIZIZ;
        if (weakReference == null || (activity = weakReference.get()) == null || !(activity instanceof FragmentActivity)) {
            return null;
        }
        return C1168140gOX.LJIJJLI((FragmentActivity) activity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String n() {
        SearchCommonMobParam searchCommonMobParamLIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            return searchCommonMobParamLIZ.LIZLLL;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String[] LLLLLIL() {
        C1189080gwJ c1189080gwJ;
        Lazy lazy = SearchTransferSetting.LIZ;
        try {
            c1189080gwJ = (C1189080gwJ) SettingsManager.getInstance().getValue("search_transfer_settings", C1189080gwJ.class);
            if (c1189080gwJ == null) {
                c1189080gwJ = (C1189080gwJ) SearchTransferSetting.LIZ.getValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.set1.sea357", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            c1189080gwJ = (C1189080gwJ) SearchTransferSetting.LIZ.getValue();
        }
        if (c1189080gwJ != null) {
            return c1189080gwJ.LIZ();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLLIL() {
        CrashlyticsWrapper.log("SearchLog", "registerSearchInterceptors");
        SmartRouter.addInterceptor(new SearchInterceptor());
        SmartRouter.addInterceptor(new SearchOriginalPageRouterInterceptor());
        SmartRouter.addInterceptor(new SearchAiRouterInterceptor());
        SmartRouter.addInterceptor(new SearchOriginalPageRouterInterceptor());
        SmartRouter.addInterceptor(new SearchSwitchTabInterceptor());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLJ(Activity activity) {
        return activity instanceof SearchResultActivity;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIZ(WeakReference<Activity> weakReference) {
        this.LIZIZ = weakReference;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZLLIL(int i) {
        EventBusWrapper.post(new C1175990gbC(i));
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IBridgeMethod V(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new C1215750hdK(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean W(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return Intrinsics.areEqual(SearchResultActivity.class.getName(), className);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchId(String str) {
        ISearchContext.LIZ.getClass();
        C0YET.LIZIZ(str);
        return C1176270gbe.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void p(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1166420gLl.LIZ(e, "getABTestParams");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendFollowEvent(C1191630h0Q searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        SearchResultStatistics.INSTANCE.sendFollowEvent(searchParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZI(String enterFrom) {
        SearchResultActivity searchResultActivity;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        boolean zLIZJ = false;
        if (Intrinsics.areEqual(enterFrom, "search_page")) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof SearchResultActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                try {
                    SearchIntermediateViewModel.Companion.getClass();
                    SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
                    int i = SearchResultActivityStack.LIZJ;
                    boolean zLIZ = SearchWidgetGuideHelper.LIZ();
                    if (i == 1 && searchIntermediateViewModelLIZIZ.Bl1() && zLIZ) {
                        zLIZJ = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("search activity_count: ");
                    sb.append(i);
                    sb.append(", shouldShow: ");
                    sb.append(zLIZJ);
                    C1181130gjU.LIZJ("search_widget", StringBuilderCache.release(sb));
                    return zLIZJ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.sea104", "shosseawidgu", "java/lang/Exception", ProfileManager.VERSION);
                    C1181130gjU.LIZIZ("search_widget", "search widget guide dialog error.", null);
                }
            }
        } else if (Intrinsics.areEqual(enterFrom, "search_result_page")) {
            Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity2 instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity2) != null) {
                try {
                    zLIZJ = SearchWidgetOperator.LIZJ(searchResultActivity);
                    return zLIZJ;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.w.sea104", "shosseawidgu", "java/lang/Exception", ProfileManager.VERSION);
                    C1181130gjU.LIZIZ("search_widget", "search widget guide dialog error.", null);
                    return zLIZJ;
                }
            }
        }
        return zLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public List<IBridgeMethod> v(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1178680gfX(providerFactory), new PlayMusicBridge(providerFactory), new OpenFullSongMethod(providerFactory), new SearchMusicActionBridge(providerFactory), new MusicLyricMethod(providerFactory), new PlayMusicStatusMethod(providerFactory), new C1192640h23(providerFactory), new UpdateGeneralSearchBackgroundMethod(providerFactory), new C1191510h0E(providerFactory), new OpenMixVideoMethod(providerFactory), new OpenSearchVideoDetailMethod(providerFactory), new PreDownloadResourceMethod(providerFactory), new C1189100gwL(providerFactory), new C1167110gMs(providerFactory), new OpenDetailVideoListMethod(providerFactory), new OnLoadMoreRequestMethod(providerFactory)});
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLJI(Context context, User user) {
        if (user != null) {
            return "";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJI(String tagId, boolean z) {
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        SearchResultStatistics.INSTANCE.sendChallengeFavouriteEvent("search_favourite", "challenge", tagId, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void X(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (activity instanceof SearchResultActivity) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
            ((SearchResultActivity) activity).unRegisterActivityOnKeyDownListener(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (activity instanceof SearchResultActivity) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
            ((SearchResultActivity) activity).registerActivityOnKeyDownListener(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View m(int i, ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C1181120gjT.LIZ("search", "inflateLayoutFromCache from real service");
        return SearchPerformanceHelper.LIZJ(i, root);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZJ(DMTJsBridge dmtJsBridge, WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        SearchCrossPlatformServiceImpl.LIZ().LIZJ(dmtJsBridge, contextRef);
        final IESJsBridge iesJsBridge = dmtJsBridge.getIesJsBridge();
        Intrinsics.checkNotNull(iesJsBridge);
        dmtJsBridge.registerJavaMethod("onSearchWebviewClose", new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0Keu
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject != null) {
                    try {
                        EventBusWrapper.post(new C527020Kev(jSONObject));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.onw", "h", "java/lang/Exception", ProfileManager.VERSION);
                        if (iReturn != null) {
                            iReturn.onFailed(0, e.getMessage());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Map<String, String> LLZL(Context context, Aweme aweme) {
        Activity activity = ViewUtils.getActivity(context);
        if ((activity instanceof FragmentActivity) && activity != null && C1IUN.LIZJ.LJLLJ(activity)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (aweme != null && !TextUtils.isEmpty(aweme.getRequestId())) {
                eventMapBuilderNewBuilder.appendParam("search_id", aweme.getRequestId());
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            return mapBuilder;
        }
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Intent LLLIIIL(Context context, Uri uri) {
        Intent intentLJJJJIZL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
        SearchCommand.LIZ(uri, c1179030gg6NewBuilder);
        Task.callInBackground(new ACallableS409S0100000_22(uri, 0));
        SearchEnterParam searchEnterParamLJ = c1179030gg6NewBuilder.LJ();
        Task.callInBackground(new ACallableS121S0200000_26(context, uri, searchEnterParamLJ, 10));
        SearchResultParam searchResultParam = new SearchResultParam();
        SearchCommand.LIZIZ(uri, searchResultParam);
        SearchCommand.LJ(searchEnterParamLJ);
        searchResultParam.setSearchEnterParam(searchEnterParamLJ);
        if (C1168060gOP.LIZIZ(searchEnterParamLJ).LJII()) {
            ECSearchSchemaMonitorEvent.LJJIFFI = uri;
            if ((C1168060gOP.LIZIZ(searchEnterParamLJ).LJIILIIL() && AppContextManager.INSTANCE.isLegou()) || C0UZ2.LIZ(uri)) {
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ == null || (intentLJJJJIZL = ecommerceServiceLIZIZ.LJJJJIZL(context, uri, false)) == null) {
                    return new Intent();
                }
                return intentLJJJJIZL;
            }
        }
        C1176270gbe.LJIILJJIL = uri;
        return C1170490gSK.LIZ(context, searchEnterParamLJ, searchResultParam);
    }

    public static String LJI(String str, String str2) {
        PitayaSource pitayaSource;
        boolean z;
        boolean z2;
        int i = C228800nj.LIZ;
        boolean z3 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    pitayaSource = PitayaSource.NONE;
                } else {
                    pitayaSource = PitayaSource.BOTH;
                }
            } else {
                pitayaSource = PitayaSource.SCHEMA;
            }
        } else {
            pitayaSource = PitayaSource.NATIVE;
        }
        String strLIZ = "";
        if (str == null) {
            str = "";
        }
        if (pitayaSource == PitayaSource.NONE) {
            return str;
        }
        if (C1171560gU3.LIZ().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && pitayaSource != PitayaSource.SCHEMA) {
            strLIZ = C1171560gU3.LIZ();
        } else if (pitayaSource != PitayaSource.NATIVE) {
            if (str2 != null && str2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                try {
                    Map map = (Map) JsonParseUtils.LIZJ(str2, Map.class);
                    Intrinsics.checkNotNull(map);
                    if (map.get("pitaya_upload_info") instanceof Map) {
                        Object orDefault = map.getOrDefault("aweme_ecom_search_refresh", "");
                        if (orDefault == null) {
                            orDefault = "";
                        }
                        if (orDefault instanceof String) {
                            strLIZ = (String) orDefault;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.abs26", "trucliengex", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (strLIZ.length() != 0) {
            z3 = false;
        }
        if (!z3 && !Intrinsics.areEqual(strLIZ, "{}")) {
            try {
                Object objLIZJ = JsonParseUtils.LIZJ(str, Map.class);
                Intrinsics.checkNotNullExpressionValue(objLIZJ, "parseObject(...)");
                Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) objLIZJ);
                mutableMap.put("pitaya_upload_info", strLIZ);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mutableMap));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.abs26", "trucliengex", "java/lang/Exception", ProfileManager.VERSION);
                return str;
            }
        }
        return str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SmartRoute LLIIII(Context context, Uri uri) throws NumberFormatException {
        long longOrNull;
        int intOrNull;
        Float fValueOf;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//search/visual");
        VisualSearchParams visualSearchParams = new VisualSearchParams(null, null, null, null, null, null, null, "result", 0, Float.valueOf(-1.0f), null, null, 0, 0, Boolean.FALSE, null, null, 0, 0L, null, null, null, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null);
        for (String str : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str);
            if (str != null) {
                int i = 0;
                switch (str.hashCode()) {
                    case -2027784327:
                        if (str.equals("entrance_tag_name")) {
                            visualSearchParams.setEntranceTagName(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -2012801195:
                        if (str.equals("log_extra")) {
                            visualSearchParams.setLogExtra(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1825241156:
                        if (str.equals("scan_type")) {
                            if (queryParameter == null) {
                                queryParameter = "scan";
                            }
                            visualSearchParams.setScanType(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1722342419:
                        if (str.equals("src_image_uri")) {
                            visualSearchParams.setSrcImageUri(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1627316141:
                        if (str.equals("pic_guide_id")) {
                            visualSearchParams.setPicGuideId(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1363192095:
                        if (!str.equals("show_selector") || queryParameter == null) {
                            break;
                        } else {
                            visualSearchParams.setShowSelector(Integer.valueOf(Integer.parseInt(queryParameter)));
                            break;
                        }
                    case -1330710590:
                        if (str.equals("enter_from_second")) {
                            visualSearchParams.setEnterFromSecond(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1329896569:
                        if (str.equals("second_jump_schema")) {
                            visualSearchParams.setSecondJumpSchema(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1136768507:
                        if (str.equals("tos_uri")) {
                            visualSearchParams.setTosUri(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -1064592803:
                        if (str.equals("is_pic_inflow")) {
                            visualSearchParams.setPicInflow(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -988488720:
                        if (str.equals("pic_id")) {
                            visualSearchParams.setPicId(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -818786127:
                        if (str.equals("enter_from")) {
                            visualSearchParams.setEnterFrom(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -670443801:
                        if (str.equals("multi_query_word")) {
                            visualSearchParams.setMultiQueryWord(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -663864344:
                        if (str.equals("vision_suggest_words_extra")) {
                            visualSearchParams.setVSearchWordsExtra(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -659357102:
                        if (str.equals("search_keyword")) {
                            visualSearchParams.setSearchKeyword(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -539642911:
                        if (str.equals("search_from")) {
                            visualSearchParams.setSearchFrom(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -539164773:
                        if (str.equals("search_vtag")) {
                            try {
                                SearchJson searchJson = SearchJson.LIZ;
                                Type type = new TypeToken<SearchVTagInfo>() { // from class: X.0gwK
                                }.getType();
                                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                searchJson.getClass();
                                visualSearchParams.setSearchVTag((SearchVTagInfo) SearchJson.LIZJ(queryParameter, type));
                                break;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis1.vis8", "busearou", "java/lang/Throwable", ProfileManager.VERSION);
                                break;
                            }
                        } else {
                            break;
                        }
                    case -519093959:
                        if (str.equals("qrcode_enter_method")) {
                            visualSearchParams.setQrcodeEnterMethod(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -341876678:
                        if (str.equals("mmobject_tag")) {
                            visualSearchParams.setMmobjectTag(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case -98316480:
                        if (str.equals("src_image")) {
                            visualSearchParams.setScanData(new ScanHistory("", 0L, queryParameter, null, null));
                            break;
                        } else {
                            break;
                        }
                    case 65571485:
                        if (str.equals("guide_type")) {
                            visualSearchParams.setGuideType(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 149257503:
                        if (str.equals("reality_tag_name")) {
                            visualSearchParams.setPauseTagName(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 342046177:
                        if (str.equals("log_map")) {
                            try {
                                SearchJson searchJson2 = SearchJson.LIZ;
                                Type type2 = new TypeToken<HashMap<String, String>>() { // from class: X.08Bj
                                }.getType();
                                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                searchJson2.getClass();
                                visualSearchParams.setLogMap((HashMap) SearchJson.LIZJ(queryParameter, type2));
                                break;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis1.vis8", "busearou", "java/lang/Throwable", ProfileManager.VERSION);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 506361563:
                        if (str.equals("group_id")) {
                            visualSearchParams.setGroupId(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 571504293:
                        if (str.equals("is_suggest_text_mode")) {
                            if (queryParameter != null) {
                                i = Integer.parseInt(queryParameter);
                            }
                            visualSearchParams.setSuggestMode(i);
                            break;
                        } else {
                            break;
                        }
                    case 598786099:
                        if (str.equals("click_search_at")) {
                            if (queryParameter == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter)) == null) {
                                longOrNull = 0L;
                            }
                            visualSearchParams.setClickSearchAt(longOrNull);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 883893994:
                        if (str.equals("page_type")) {
                            if (queryParameter == null) {
                                queryParameter = "result";
                            }
                            visualSearchParams.setPageType(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1343770743:
                        if (str.equals("scan_tab_name")) {
                            visualSearchParams.setScanTabName(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1423644382:
                        if (str.equals("search_id_for_sync")) {
                            visualSearchParams.setSearchIdForSync(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1475600463:
                        if (str.equals("author_id")) {
                            visualSearchParams.setAuthorId(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1562729164:
                        if (str.equals("item_play_time")) {
                            if (queryParameter == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) == null) {
                                intOrNull = 0;
                            }
                            visualSearchParams.setItemPlayTime(intOrNull);
                            break;
                        } else {
                            break;
                        }
                    case 1628352091:
                        if (str.equals("page_ratio")) {
                            if (queryParameter == null || (fValueOf = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParameter)) == null) {
                                fValueOf = Float.valueOf(-1.0f);
                            }
                            visualSearchParams.setPageRatio(fValueOf);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 1714294028:
                        if (str.equals("no_page_ratio_2")) {
                            if (queryParameter != null) {
                                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(queryParameter));
                            } else {
                                boolValueOf = null;
                            }
                            visualSearchParams.setNoPageRatio2(boolValueOf);
                            break;
                        } else {
                            break;
                        }
                    case 1725632734:
                        if (str.equals("multi_query_original_url")) {
                            visualSearchParams.setMultiQueryOriginalUrl(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1857362071:
                        if (str.equals("outer_btm")) {
                            visualSearchParams.setOuterBtm(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1909548113:
                        if (str.equals("open_search_page")) {
                            visualSearchParams.setOpenSearchPage(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1917216863:
                        if (str.equals("multi_query_thumbnail_url")) {
                            visualSearchParams.setMultiQueryThumbnailUrl(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1940614327:
                        if (str.equals("scan_balance_status")) {
                            visualSearchParams.setScanBalanceStatus(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 1999616042:
                        if (str.equals("federation_info")) {
                            visualSearchParams.setFederationInfo(queryParameter);
                            break;
                        } else {
                            break;
                        }
                    case 2067290311:
                        if (!str.equals("show_bg") || queryParameter == null) {
                            break;
                        } else {
                            visualSearchParams.setShowBg(Integer.valueOf(Integer.parseInt(queryParameter)));
                            break;
                        }
                }
            }
        }
        smartRouteBuildRoute.withParam("visual_search_params", visualSearchParams);
        return smartRouteBuildRoute;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0309 A[PHI: r14
      0x0309: PHI (r14v7 java.lang.String) = (r14v2 java.lang.String), (r14v8 java.lang.String) binds: [B:158:0x0307, B:156:0x0304] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0311 A[PHI: r14
      0x0311: PHI (r14v6 java.lang.String) = (r14v2 java.lang.String), (r14v7 java.lang.String) binds: [B:158:0x0307, B:160:0x030f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0314 A[PHI: r14 r15
      0x0314: PHI (r14v3 java.lang.String) = (r14v6 java.lang.String), (r14v7 java.lang.String) binds: [B:162:0x0312, B:160:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r15v2 java.lang.String) = (r15v5 java.lang.String), (r15v6 java.lang.String) binds: [B:162:0x0312, B:160:0x030f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x031a A[PHI: r14 r15
      0x031a: PHI (r14v5 java.lang.String) = (r14v3 java.lang.String), (r14v6 java.lang.String) binds: [B:164:0x0318, B:162:0x0312] A[DONT_GENERATE, DONT_INLINE]
      0x031a: PHI (r15v4 java.lang.String) = (r15v2 java.lang.String), (r15v5 java.lang.String) binds: [B:164:0x0318, B:162:0x0312] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0347 A[PHI: r2
      0x0347: PHI (r2v39 java.lang.String) = (r2v23 java.lang.String), (r2v40 java.lang.String) binds: [B:181:0x0345, B:179:0x0342] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x034d A[PHI: r2
      0x034d: PHI (r2v38 java.lang.String) = (r2v23 java.lang.String), (r2v39 java.lang.String) binds: [B:181:0x0345, B:183:0x034b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0357 A[PHI: r2 r16 r17 r23
      0x0357: PHI (r2v36 java.lang.String) = (r2v24 java.lang.String), (r2v37 java.lang.String) binds: [B:222:0x03e2, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]
      0x0357: PHI (r16v13 org.json.JSONArray) = (r16v1 org.json.JSONArray), (r16v14 org.json.JSONArray) binds: [B:222:0x03e2, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]
      0x0357: PHI (r17v13 java.lang.String) = (r17v1 java.lang.String), (r17v14 java.lang.String) binds: [B:222:0x03e2, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]
      0x0357: PHI (r23v13 java.lang.String) = (r23v1 java.lang.String), (r23v14 java.lang.String) binds: [B:222:0x03e2, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x035f A[PHI: r2 r16 r17 r23
      0x035f: PHI (r2v25 java.lang.String) = (r2v36 java.lang.String), (r2v37 java.lang.String) binds: [B:190:0x035d, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]
      0x035f: PHI (r16v2 org.json.JSONArray) = (r16v13 org.json.JSONArray), (r16v14 org.json.JSONArray) binds: [B:190:0x035d, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]
      0x035f: PHI (r17v2 java.lang.String) = (r17v13 java.lang.String), (r17v14 java.lang.String) binds: [B:190:0x035d, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]
      0x035f: PHI (r23v2 java.lang.String) = (r23v13 java.lang.String), (r23v14 java.lang.String) binds: [B:190:0x035d, B:188:0x0355] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0363 A[PHI: r2 r16 r17 r18 r23
      0x0363: PHI (r2v35 java.lang.String) = (r2v25 java.lang.String), (r2v36 java.lang.String) binds: [B:192:0x0361, B:190:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x0363: PHI (r16v12 org.json.JSONArray) = (r16v2 org.json.JSONArray), (r16v13 org.json.JSONArray) binds: [B:192:0x0361, B:190:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x0363: PHI (r17v12 java.lang.String) = (r17v2 java.lang.String), (r17v13 java.lang.String) binds: [B:192:0x0361, B:190:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x0363: PHI (r18v18 java.lang.String) = (r18v8 java.lang.String), (r18v19 java.lang.String) binds: [B:192:0x0361, B:190:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x0363: PHI (r23v12 java.lang.String) = (r23v2 java.lang.String), (r23v13 java.lang.String) binds: [B:192:0x0361, B:190:0x035d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x036b A[PHI: r2 r16 r17 r18 r23
      0x036b: PHI (r2v34 java.lang.String) = (r2v25 java.lang.String), (r2v35 java.lang.String) binds: [B:192:0x0361, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036b: PHI (r16v11 org.json.JSONArray) = (r16v2 org.json.JSONArray), (r16v12 org.json.JSONArray) binds: [B:192:0x0361, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036b: PHI (r17v11 java.lang.String) = (r17v2 java.lang.String), (r17v12 java.lang.String) binds: [B:192:0x0361, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036b: PHI (r18v17 java.lang.String) = (r18v8 java.lang.String), (r18v18 java.lang.String) binds: [B:192:0x0361, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036b: PHI (r23v11 java.lang.String) = (r23v2 java.lang.String), (r23v12 java.lang.String) binds: [B:192:0x0361, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x036f A[PHI: r2 r16 r17 r18 r23 r24
      0x036f: PHI (r2v26 java.lang.String) = (r2v34 java.lang.String), (r2v35 java.lang.String) binds: [B:196:0x036d, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036f: PHI (r16v3 org.json.JSONArray) = (r16v11 org.json.JSONArray), (r16v12 org.json.JSONArray) binds: [B:196:0x036d, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036f: PHI (r17v3 java.lang.String) = (r17v11 java.lang.String), (r17v12 java.lang.String) binds: [B:196:0x036d, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036f: PHI (r18v9 java.lang.String) = (r18v17 java.lang.String), (r18v18 java.lang.String) binds: [B:196:0x036d, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036f: PHI (r23v3 java.lang.String) = (r23v11 java.lang.String), (r23v12 java.lang.String) binds: [B:196:0x036d, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x036f: PHI (r24v2 java.lang.String) = (r24v10 java.lang.String), (r24v11 java.lang.String) binds: [B:196:0x036d, B:194:0x0369] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0377 A[PHI: r2 r16 r17 r18 r23 r24
      0x0377: PHI (r2v33 java.lang.String) = (r2v26 java.lang.String), (r2v34 java.lang.String) binds: [B:198:0x0375, B:196:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r16v10 org.json.JSONArray) = (r16v3 org.json.JSONArray), (r16v11 org.json.JSONArray) binds: [B:198:0x0375, B:196:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r17v10 java.lang.String) = (r17v3 java.lang.String), (r17v11 java.lang.String) binds: [B:198:0x0375, B:196:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r18v16 java.lang.String) = (r18v9 java.lang.String), (r18v17 java.lang.String) binds: [B:198:0x0375, B:196:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r23v10 java.lang.String) = (r23v3 java.lang.String), (r23v11 java.lang.String) binds: [B:198:0x0375, B:196:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r24v9 java.lang.String) = (r24v2 java.lang.String), (r24v10 java.lang.String) binds: [B:198:0x0375, B:196:0x036d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x037b A[PHI: r2 r16 r17 r18 r23 r24 r25
      0x037b: PHI (r2v32 java.lang.String) = (r2v26 java.lang.String), (r2v33 java.lang.String) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x037b: PHI (r16v9 org.json.JSONArray) = (r16v3 org.json.JSONArray), (r16v10 org.json.JSONArray) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x037b: PHI (r17v9 java.lang.String) = (r17v3 java.lang.String), (r17v10 java.lang.String) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x037b: PHI (r18v15 java.lang.String) = (r18v9 java.lang.String), (r18v16 java.lang.String) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x037b: PHI (r23v9 java.lang.String) = (r23v3 java.lang.String), (r23v10 java.lang.String) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x037b: PHI (r24v8 java.lang.String) = (r24v2 java.lang.String), (r24v9 java.lang.String) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x037b: PHI (r25v7 java.lang.String) = (r25v1 java.lang.String), (r25v8 java.lang.String) binds: [B:198:0x0375, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0383 A[PHI: r2 r16 r17 r18 r23 r24 r25
      0x0383: PHI (r2v27 java.lang.String) = (r2v32 java.lang.String), (r2v33 java.lang.String) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r16v4 org.json.JSONArray) = (r16v9 org.json.JSONArray), (r16v10 org.json.JSONArray) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r17v4 java.lang.String) = (r17v9 java.lang.String), (r17v10 java.lang.String) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r18v10 java.lang.String) = (r18v15 java.lang.String), (r18v16 java.lang.String) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r23v4 java.lang.String) = (r23v9 java.lang.String), (r23v10 java.lang.String) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r24v3 java.lang.String) = (r24v8 java.lang.String), (r24v9 java.lang.String) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r25v2 java.lang.String) = (r25v7 java.lang.String), (r25v8 java.lang.String) binds: [B:202:0x0381, B:200:0x0379] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0387 A[PHI: r2 r16 r17 r18 r23 r24 r25 r26
      0x0387: PHI (r2v31 java.lang.String) = (r2v27 java.lang.String), (r2v32 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r16v8 org.json.JSONArray) = (r16v4 org.json.JSONArray), (r16v9 org.json.JSONArray) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r17v8 java.lang.String) = (r17v4 java.lang.String), (r17v9 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r18v14 java.lang.String) = (r18v10 java.lang.String), (r18v15 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r23v8 java.lang.String) = (r23v4 java.lang.String), (r23v9 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r24v7 java.lang.String) = (r24v3 java.lang.String), (r24v8 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r25v6 java.lang.String) = (r25v2 java.lang.String), (r25v7 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]
      0x0387: PHI (r26v5 java.lang.String) = (r26v1 java.lang.String), (r26v6 java.lang.String) binds: [B:204:0x0385, B:202:0x0381] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x038d A[PHI: r2 r16 r17 r18 r23 r24 r25 r26
      0x038d: PHI (r2v30 java.lang.String) = (r2v27 java.lang.String), (r2v31 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r16v7 org.json.JSONArray) = (r16v4 org.json.JSONArray), (r16v8 org.json.JSONArray) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r17v7 java.lang.String) = (r17v4 java.lang.String), (r17v8 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r18v13 java.lang.String) = (r18v10 java.lang.String), (r18v14 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r23v7 java.lang.String) = (r23v4 java.lang.String), (r23v8 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r24v6 java.lang.String) = (r24v3 java.lang.String), (r24v7 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r25v5 java.lang.String) = (r25v2 java.lang.String), (r25v6 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x038d: PHI (r26v4 java.lang.String) = (r26v1 java.lang.String), (r26v5 java.lang.String) binds: [B:204:0x0385, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03c7 A[PHI: r2 r3 r16 r17 r18 r23 r24 r25 r26
      0x03c7: PHI (r2v28 java.lang.String) = (r2v30 java.lang.String), (r2v31 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r3v7 java.lang.String) = (r3v9 java.lang.String), (r3v10 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r16v5 org.json.JSONArray) = (r16v7 org.json.JSONArray), (r16v8 org.json.JSONArray) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r17v5 java.lang.String) = (r17v7 java.lang.String), (r17v8 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r18v11 java.lang.String) = (r18v13 java.lang.String), (r18v14 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r23v5 java.lang.String) = (r23v7 java.lang.String), (r23v8 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r24v4 java.lang.String) = (r24v6 java.lang.String), (r24v7 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r25v3 java.lang.String) = (r25v5 java.lang.String), (r25v6 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r26v2 java.lang.String) = (r26v4 java.lang.String), (r26v5 java.lang.String) binds: [B:208:0x038e, B:206:0x038b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03d8 A[PHI: r2 r23
      0x03d8: PHI (r2v24 java.lang.String) = (r2v38 java.lang.String), (r2v39 java.lang.String) binds: [B:185:0x034f, B:183:0x034b] A[DONT_GENERATE, DONT_INLINE]
      0x03d8: PHI (r23v1 java.lang.String) = (r23v15 java.lang.String), (r23v16 java.lang.String) binds: [B:185:0x034f, B:183:0x034b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.search.ISearchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(android.content.Context r35, org.json.JSONObject r36) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1189040gwF.q(android.content.Context, org.json.JSONObject):void");
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZ(int i, String str, View view) {
        C1176270gbe.LIZ(i, str, view);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final AbstractPreloadForecastContext LLLZZ(final String keyword, final String searchSource, final String scene, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new AbstractPreloadForecastContext(keyword, searchSource, scene, str, str2) { // from class: X.0gL4
            public final String LJFF;
            public Task<SearchForecastDataResponse> LJI;

            @Override // com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext
            public final Task<SearchForecastDataResponse> LIZIZ() {
                return this.LJI;
            }

            @Override // com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext
            public final Task<SearchForecastDataResponse> LIZ() {
                String str3 = this.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call, prefetchType: ");
                sb.append(this.LIZLLL);
                C1181130gjU.LIZJ(str3, StringBuilderCache.release(sb));
                Api.LIZ.getClass();
                Task<SearchForecastDataResponse> taskFetchSchema = C1166010gL6.LIZIZ.fetchSchema(getKeyword(), 1);
                this.LJI = taskFetchSchema;
                return taskFetchSchema;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(keyword, searchSource, scene, str, str2);
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(searchSource, "searchSource");
                Intrinsics.checkNotNullParameter(scene, "scene");
                this.LJFF = "BaseForecastPrefetchContext";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendEnterPersonalDetailForAddFriend(int i, String keyword, int i2, String str, String uid, String enterMethod, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String strLIZIZ = C0YSV.LIZIZ(enterMethod);
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        String strLIZ = C0YSV.LIZ(i2);
        enterPersonalDetailEvent.LIZJ = strLIZ;
        enterPersonalDetailEvent.LLIIJI = strLIZ;
        enterPersonalDetailEvent.LJJLIIIJILLIZJL = str;
        enterPersonalDetailEvent.LJJLI = uid;
        enterPersonalDetailEvent.LJJIL = str2;
        if (bool != null) {
            enterPersonalDetailEvent.LLILLL = bool;
        }
        SearchMetricsParam searchMetricsParam = new SearchMetricsParam();
        searchMetricsParam.setOrder(i);
        searchMetricsParam.setSearchKeyword(keyword);
        searchMetricsParam.setRid(str);
        searchMetricsParam.setEnterFrom("find_friends");
        searchMetricsParam.setEnterMethod(strLIZIZ);
        searchMetricsParam.installToMetrics(enterPersonalDetailEvent);
        enterPersonalDetailEvent.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d6  */
    @Override // com.ss.android.ugc.aweme.search.ISearchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean N(android.view.MotionEvent r21, android.view.View r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, java.lang.String r24, java.lang.String r25, boolean r26, boolean r27, kotlin.jvm.functions.Function5<? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1189040gwF.N(android.view.MotionEvent, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function5):boolean");
    }
}
