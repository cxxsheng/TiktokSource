package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabJumpCenter;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabViewModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178680gfX extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String strOptString;
        C1178160geh c1178160geh;
        NextLiveData<C1175870gb0> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString2 = params.optString("enterMethod");
            String strOptString3 = params.optString("keyword");
            String strOptString4 = params.optString("type");
            String strOptString5 = params.optString("tokenType");
            String strOptString6 = params.optString("clickMoreMethod");
            int iOptInt = params.optInt("open_new_page", 0);
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI((FragmentActivity) currentActivity);
            if (searchEnterParamLJIJJLI == null) {
                searchEnterParamLJIJJLI = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
            }
            String strOptString7 = params.optString("group_id");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            if (strOptString7.length() == 0) {
                strOptString = searchEnterParamLJIJJLI.getGroupId();
            } else {
                strOptString = params.optString("group_id");
            }
            String strLJ = "";
            Activity currentActivity2 = appMonitor.getCurrentActivity();
            if (currentActivity2 != null && (currentActivity2 instanceof SearchResultActivity)) {
                c1178160geh = (C1178160geh) ViewModelProviders.of((FragmentActivity) currentActivity2).get(C1178160geh.class);
                SearchIntermediateViewModel.Companion.getClass();
                Integer value = SearchIntermediateViewModel.Companion.LIZIZ((FragmentActivity) currentActivity2).tl1().getValue();
                strLJ = C1165780gKj.LJ(value != null ? value.intValue() : 0);
                Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
            } else {
                c1178160geh = null;
            }
            if (TextUtils.equals("click_more_general_list", strOptString2)) {
                EventBusWrapper.post(new C1175990gbC(C1165780gKj.LIZIZ(strOptString4)));
                if (strOptString5 != null && strOptString5.length() != 0 && c1178160geh != null) {
                    c1178160geh.a = strOptString5;
                }
                if (strOptString6 != null && strOptString6.length() != 0 && c1178160geh != null) {
                    c1178160geh.b = strOptString6;
                }
            } else if (TextUtils.equals("related_search_keywords", strOptString2)) {
                SearchResultParam searchResultParam = new SearchResultParam();
                searchResultParam.setSearchFrom("related_search_keywords");
                searchResultParam.setKeyword(strOptString3);
                Activity currentActivity3 = appMonitor.getCurrentActivity();
                Intrinsics.checkNotNull(searchResultParam);
                searchEnterParamLJIJJLI.setCloseTransition(4);
                C1170490gSK.LIZLLL(currentActivity3, searchResultParam, searchEnterParamLJIJJLI, null, null, 0L, 56);
            } else if (TextUtils.equals("comment_search_second", strOptString2)) {
                String strOptString8 = params.optString("query_id");
                SearchResultParam searchResultParam2 = new SearchResultParam();
                searchResultParam2.setSearchFrom("comment_search_second");
                searchResultParam2.setKeyword(strOptString3);
                searchResultParam2.setQrecQueryId(strOptString8);
                Intrinsics.checkNotNull(searchResultParam2);
                EventBusWrapper.post(new C884830Ygg(searchResultParam2));
            } else if (TextUtils.equals(strLJ, strOptString4)) {
                if (iOptInt == 0) {
                    SearchResultParam searchResultParam3 = new SearchResultParam();
                    searchResultParam3.setSearchFrom(strOptString2);
                    searchResultParam3.setKeyword(strOptString3);
                    searchResultParam3.setEnterMethod(strOptString2);
                    Intrinsics.checkNotNull(searchResultParam3);
                    EventBusWrapper.post(new C884830Ygg(searchResultParam3));
                } else {
                    SearchResultParam searchResultParam4 = new SearchResultParam();
                    searchResultParam4.setEnterMethod(strOptString2);
                    searchResultParam4.setSearchFrom(strOptString2);
                    searchResultParam4.setKeyword(strOptString3);
                    SearchEnterParam searchEnterParamCopy = searchEnterParamLJIJJLI.copy(searchEnterParamLJIJJLI.sugHint, searchEnterParamLJIJJLI.enterSearchFrom, searchEnterParamLJIJJLI.enterBarFrom, searchEnterParamLJIJJLI.enterFromSecond, searchEnterParamLJIJJLI.previousPage, strOptString, searchEnterParamLJIJJLI.enterGroupId, searchEnterParamLJIJJLI.trendingWordsFrom, searchEnterParamLJIJJLI.poiId, searchEnterParamLJIJJLI.isAnchor, searchEnterParamLJIJJLI.anchorId, searchEnterParamLJIJJLI.authorId, searchEnterParamLJIJJLI.ruleId, searchEnterParamLJIJJLI.authorName, searchEnterParamLJIJJLI.showContent, searchEnterParamLJIJJLI.showContentGid, searchEnterParamLJIJJLI.displayHint, searchEnterParamLJIJJLI.searchHint, searchEnterParamLJIJJLI.searchHintIcon, searchEnterParamLJIJJLI.hintIconText, searchEnterParamLJIJJLI.hintIconTagType, searchEnterParamLJIJJLI.hintIconRecommendReason, searchEnterParamLJIJJLI.searchHintWordId, searchEnterParamLJIJJLI.searchHintWordLogId, searchEnterParamLJIJJLI.shouldShowScanView, searchEnterParamLJIJJLI.shouldShowSug, true, searchEnterParamLJIJJLI.shouldHideSearchTitleBar, searchEnterParamLJIJJLI.pageTitle, searchEnterParamLJIJJLI.onlyShowTargetTable, searchEnterParamLJIJJLI.forceUseOldSearchResultPage, searchEnterParamLJIJJLI.shouldHideTabList, searchEnterParamLJIJJLI.videoPhWord, searchEnterParamLJIJJLI.videoPhWordInfo, searchEnterParamLJIJJLI.hotListKeyword, searchEnterParamLJIJJLI.hotListParam, searchEnterParamLJIJJLI.feedPlayDuration, searchEnterParamLJIJJLI.feedPlayDurationForTotal, searchEnterParamLJIJJLI.commentSearchId, searchEnterParamLJIJJLI.searchStyle, searchEnterParamLJIJJLI.passThroughMarketingInfo, searchEnterParamLJIJJLI.intermediatePageParams, searchEnterParamLJIJJLI.skipHistoryWordStoreEnterMethod, searchEnterParamLJIJJLI.showKeyboard, searchEnterParamLJIJJLI.targetTabName, searchEnterParamLJIJJLI.commentText, searchEnterParamLJIJJLI.isEntity, searchEnterParamLJIJJLI.widgetType, searchEnterParamLJIJJLI.widgetId, searchEnterParamLJIJJLI.addWidgetType, searchEnterParamLJIJJLI.addWidgetFromTokenType, searchEnterParamLJIJJLI.widgetFromTokenType, searchEnterParamLJIJJLI.widgetToolType, searchEnterParamLJIJJLI.widgetInstallType, searchEnterParamLJIJJLI.wordsContent, searchEnterParamLJIJJLI.widgetSearchExtra, searchEnterParamLJIJJLI.tabStatus, searchEnterParamLJIJJLI.initialTabStatus, searchEnterParamLJIJJLI.closeTransition, searchEnterParamLJIJJLI.closeLastActFadeAnim, searchEnterParamLJIJJLI.entranceChannelLogData, searchEnterParamLJIJJLI.sendPullSearchSuccess, searchEnterParamLJIJJLI.extra, searchEnterParamLJIJJLI.showLoadingWhenLoadPlugin, searchEnterParamLJIJJLI.isChallengeHashtag, searchEnterParamLJIJJLI.ecomSceneId, searchEnterParamLJIJJLI.homepageMallSearchStyle, searchEnterParamLJIJJLI.homepageMallSearchButton, searchEnterParamLJIJJLI.ecommercePassThroughParams, searchEnterParamLJIJJLI.apiParam, searchEnterParamLJIJJLI.searchJson, searchEnterParamLJIJJLI.searchConfig, searchEnterParamLJIJJLI.entranceTab, searchEnterParamLJIJJLI.ecomMarketAddress, searchEnterParamLJIJJLI.shouldKeepOneCommodityTab, searchEnterParamLJIJJLI.shouldShieldSommodityToolbarFunction, searchEnterParamLJIJJLI.searchChannel, searchEnterParamLJIJJLI.pendantParams, searchEnterParamLJIJJLI.searchCount, searchEnterParamLJIJJLI.lastScene, searchEnterParamLJIJJLI.commentPanelIsOpened, searchEnterParamLJIJJLI.fromGid, searchEnterParamLJIJJLI.fromGroupId, searchEnterParamLJIJJLI.groupResultId, searchEnterParamLJIJJLI.wordSource, searchEnterParamLJIJJLI.reason, searchEnterParamLJIJJLI.pictureUrl, searchEnterParamLJIJJLI.pageName, searchEnterParamLJIJJLI.nationalTaskParams, searchEnterParamLJIJJLI.mobParamsExtra, searchEnterParamLJIJJLI.generalSearchMultiColumnCount, searchEnterParamLJIJJLI.videoInfoExtra, searchEnterParamLJIJJLI.sugExtra, searchEnterParamLJIJJLI.pageType, searchEnterParamLJIJJLI.floatScreen, searchEnterParamLJIJJLI.shouldSetBackgroundWhenPartShow, searchEnterParamLJIJJLI.isLife7Page, searchEnterParamLJIJJLI.showLifeFloatingBar, searchEnterParamLJIJJLI.customStyle, searchEnterParamLJIJJLI.keyword, searchEnterParamLJIJJLI.isHalfScreenPhotoSearch, searchEnterParamLJIJJLI.spuId, searchEnterParamLJIJJLI.awemeLifeChannel, searchEnterParamLJIJJLI.richSugPoiId, searchEnterParamLJIJJLI.challengeHashtagId, searchEnterParamLJIJJLI.awemeId, searchEnterParamLJIJJLI.clientEngineExtra, searchEnterParamLJIJJLI.clientServerExtra, searchEnterParamLJIJJLI.experienceExtra, searchEnterParamLJIJJLI.sourceBtmToken, searchEnterParamLJIJJLI.preEnterMethod, searchEnterParamLJIJJLI.gsTouchPrefetch, searchEnterParamLJIJJLI.intermediatePrefetch, searchEnterParamLJIJJLI.coinTouchPrefetch, searchEnterParamLJIJJLI.hotTouchPrefetch, searchEnterParamLJIJJLI.liveStatusTouchPrefetch, searchEnterParamLJIJJLI.penetrateParams, searchEnterParamLJIJJLI.wordsPosition, searchEnterParamLJIJJLI.isFirstOpenContainerPage, searchEnterParamLJIJJLI.isHalfScreen, searchEnterParamLJIJJLI.lifeHomepageFreshType, searchEnterParamLJIJJLI.saleChannel, searchEnterParamLJIJJLI.isMoreCompilation, searchEnterParamLJIJJLI.lifeHistoryKey, searchEnterParamLJIJJLI.isLifeActivity, searchEnterParamLJIJJLI.clientServerParams, searchEnterParamLJIJJLI.lifeLogConfig, searchEnterParamLJIJJLI.lifePageConfigKey, searchEnterParamLJIJJLI.defaultLifeTab, searchEnterParamLJIJJLI.clickTime, searchEnterParamLJIJJLI.routerTime, searchEnterParamLJIJJLI.searchFrom, searchEnterParamLJIJJLI.enterMethod, searchEnterParamLJIJJLI.transitionAnimationType, searchEnterParamLJIJJLI.danmuIsShow, searchEnterParamLJIJJLI.fixedTabMap, searchEnterParamLJIJJLI.productType, searchEnterParamLJIJJLI.seriesInfo, searchEnterParamLJIJJLI.pageUiConfig, searchEnterParamLJIJJLI.passThroughParams, searchEnterParamLJIJJLI.coldBack2Feed, searchEnterParamLJIJJLI.openVosPanel, searchEnterParamLJIJJLI.searchEventParamsExtra, searchEnterParamLJIJJLI.searchHybridInfoString, searchEnterParamLJIJJLI.aiVoiceString, searchEnterParamLJIJJLI.hubbleNewFrameworkParamString, searchEnterParamLJIJJLI.lifeLogicExtra, searchEnterParamLJIJJLI.lifeMallDiscounts);
                    Activity currentActivity4 = appMonitor.getCurrentActivity();
                    Intrinsics.checkNotNull(searchResultParam4);
                    searchEnterParamCopy.setCloseTransition(4);
                    C1170490gSK.LIZLLL(currentActivity4, searchResultParam4, searchEnterParamCopy, null, null, 0L, 56);
                }
            } else if (iOptInt == 0) {
                SearchTabJumpCenter.INSTANCE.getClass();
                SearchTabViewModel searchTabViewModelLIZ = SearchTabJumpCenter.LIZ();
                if (searchTabViewModelLIZ != null && (nextLiveDataYk1 = searchTabViewModelLIZ.Yk1()) != null) {
                    Intrinsics.checkNotNull(strOptString4);
                    Intrinsics.checkNotNull(strOptString2);
                    nextLiveDataYk1.setValue(new C1175870gb0(strOptString4, strOptString2, false, null, 12));
                }
            } else {
                SearchResultParam searchResultParam5 = new SearchResultParam();
                searchResultParam5.setEnterMethod(strOptString2);
                searchResultParam5.setSearchFrom(strOptString2);
                searchResultParam5.setKeyword(strOptString3);
                if (strOptString4 != null) {
                    strLJ = strOptString4;
                }
                SearchEnterParam searchEnterParamCopy2 = searchEnterParamLJIJJLI.copy(searchEnterParamLJIJJLI.sugHint, searchEnterParamLJIJJLI.enterSearchFrom, searchEnterParamLJIJJLI.enterBarFrom, searchEnterParamLJIJJLI.enterFromSecond, searchEnterParamLJIJJLI.previousPage, strOptString, searchEnterParamLJIJJLI.enterGroupId, searchEnterParamLJIJJLI.trendingWordsFrom, searchEnterParamLJIJJLI.poiId, searchEnterParamLJIJJLI.isAnchor, searchEnterParamLJIJJLI.anchorId, searchEnterParamLJIJJLI.authorId, searchEnterParamLJIJJLI.ruleId, searchEnterParamLJIJJLI.authorName, searchEnterParamLJIJJLI.showContent, searchEnterParamLJIJJLI.showContentGid, searchEnterParamLJIJJLI.displayHint, searchEnterParamLJIJJLI.searchHint, searchEnterParamLJIJJLI.searchHintIcon, searchEnterParamLJIJJLI.hintIconText, searchEnterParamLJIJJLI.hintIconTagType, searchEnterParamLJIJJLI.hintIconRecommendReason, searchEnterParamLJIJJLI.searchHintWordId, searchEnterParamLJIJJLI.searchHintWordLogId, searchEnterParamLJIJJLI.shouldShowScanView, searchEnterParamLJIJJLI.shouldShowSug, true, searchEnterParamLJIJJLI.shouldHideSearchTitleBar, searchEnterParamLJIJJLI.pageTitle, searchEnterParamLJIJJLI.onlyShowTargetTable, searchEnterParamLJIJJLI.forceUseOldSearchResultPage, searchEnterParamLJIJJLI.shouldHideTabList, searchEnterParamLJIJJLI.videoPhWord, searchEnterParamLJIJJLI.videoPhWordInfo, searchEnterParamLJIJJLI.hotListKeyword, searchEnterParamLJIJJLI.hotListParam, searchEnterParamLJIJJLI.feedPlayDuration, searchEnterParamLJIJJLI.feedPlayDurationForTotal, searchEnterParamLJIJJLI.commentSearchId, searchEnterParamLJIJJLI.searchStyle, searchEnterParamLJIJJLI.passThroughMarketingInfo, searchEnterParamLJIJJLI.intermediatePageParams, searchEnterParamLJIJJLI.skipHistoryWordStoreEnterMethod, searchEnterParamLJIJJLI.showKeyboard, strLJ, searchEnterParamLJIJJLI.commentText, searchEnterParamLJIJJLI.isEntity, searchEnterParamLJIJJLI.widgetType, searchEnterParamLJIJJLI.widgetId, searchEnterParamLJIJJLI.addWidgetType, searchEnterParamLJIJJLI.addWidgetFromTokenType, searchEnterParamLJIJJLI.widgetFromTokenType, searchEnterParamLJIJJLI.widgetToolType, searchEnterParamLJIJJLI.widgetInstallType, searchEnterParamLJIJJLI.wordsContent, searchEnterParamLJIJJLI.widgetSearchExtra, searchEnterParamLJIJJLI.tabStatus, searchEnterParamLJIJJLI.initialTabStatus, searchEnterParamLJIJJLI.closeTransition, searchEnterParamLJIJJLI.closeLastActFadeAnim, searchEnterParamLJIJJLI.entranceChannelLogData, searchEnterParamLJIJJLI.sendPullSearchSuccess, searchEnterParamLJIJJLI.extra, searchEnterParamLJIJJLI.showLoadingWhenLoadPlugin, searchEnterParamLJIJJLI.isChallengeHashtag, searchEnterParamLJIJJLI.ecomSceneId, searchEnterParamLJIJJLI.homepageMallSearchStyle, searchEnterParamLJIJJLI.homepageMallSearchButton, searchEnterParamLJIJJLI.ecommercePassThroughParams, searchEnterParamLJIJJLI.apiParam, searchEnterParamLJIJJLI.searchJson, searchEnterParamLJIJJLI.searchConfig, searchEnterParamLJIJJLI.entranceTab, searchEnterParamLJIJJLI.ecomMarketAddress, searchEnterParamLJIJJLI.shouldKeepOneCommodityTab, searchEnterParamLJIJJLI.shouldShieldSommodityToolbarFunction, searchEnterParamLJIJJLI.searchChannel, searchEnterParamLJIJJLI.pendantParams, searchEnterParamLJIJJLI.searchCount, searchEnterParamLJIJJLI.lastScene, searchEnterParamLJIJJLI.commentPanelIsOpened, searchEnterParamLJIJJLI.fromGid, searchEnterParamLJIJJLI.fromGroupId, searchEnterParamLJIJJLI.groupResultId, searchEnterParamLJIJJLI.wordSource, searchEnterParamLJIJJLI.reason, searchEnterParamLJIJJLI.pictureUrl, searchEnterParamLJIJJLI.pageName, searchEnterParamLJIJJLI.nationalTaskParams, searchEnterParamLJIJJLI.mobParamsExtra, searchEnterParamLJIJJLI.generalSearchMultiColumnCount, searchEnterParamLJIJJLI.videoInfoExtra, searchEnterParamLJIJJLI.sugExtra, searchEnterParamLJIJJLI.pageType, searchEnterParamLJIJJLI.floatScreen, searchEnterParamLJIJJLI.shouldSetBackgroundWhenPartShow, searchEnterParamLJIJJLI.isLife7Page, searchEnterParamLJIJJLI.showLifeFloatingBar, searchEnterParamLJIJJLI.customStyle, searchEnterParamLJIJJLI.keyword, searchEnterParamLJIJJLI.isHalfScreenPhotoSearch, searchEnterParamLJIJJLI.spuId, searchEnterParamLJIJJLI.awemeLifeChannel, searchEnterParamLJIJJLI.richSugPoiId, searchEnterParamLJIJJLI.challengeHashtagId, searchEnterParamLJIJJLI.awemeId, searchEnterParamLJIJJLI.clientEngineExtra, searchEnterParamLJIJJLI.clientServerExtra, searchEnterParamLJIJJLI.experienceExtra, searchEnterParamLJIJJLI.sourceBtmToken, searchEnterParamLJIJJLI.preEnterMethod, searchEnterParamLJIJJLI.gsTouchPrefetch, searchEnterParamLJIJJLI.intermediatePrefetch, searchEnterParamLJIJJLI.coinTouchPrefetch, searchEnterParamLJIJJLI.hotTouchPrefetch, searchEnterParamLJIJJLI.liveStatusTouchPrefetch, searchEnterParamLJIJJLI.penetrateParams, searchEnterParamLJIJJLI.wordsPosition, searchEnterParamLJIJJLI.isFirstOpenContainerPage, searchEnterParamLJIJJLI.isHalfScreen, searchEnterParamLJIJJLI.lifeHomepageFreshType, searchEnterParamLJIJJLI.saleChannel, searchEnterParamLJIJJLI.isMoreCompilation, searchEnterParamLJIJJLI.lifeHistoryKey, searchEnterParamLJIJJLI.isLifeActivity, searchEnterParamLJIJJLI.clientServerParams, searchEnterParamLJIJJLI.lifeLogConfig, searchEnterParamLJIJJLI.lifePageConfigKey, searchEnterParamLJIJJLI.defaultLifeTab, searchEnterParamLJIJJLI.clickTime, searchEnterParamLJIJJLI.routerTime, searchEnterParamLJIJJLI.searchFrom, searchEnterParamLJIJJLI.enterMethod, searchEnterParamLJIJJLI.transitionAnimationType, searchEnterParamLJIJJLI.danmuIsShow, searchEnterParamLJIJJLI.fixedTabMap, searchEnterParamLJIJJLI.productType, searchEnterParamLJIJJLI.seriesInfo, searchEnterParamLJIJJLI.pageUiConfig, searchEnterParamLJIJJLI.passThroughParams, searchEnterParamLJIJJLI.coldBack2Feed, searchEnterParamLJIJJLI.openVosPanel, searchEnterParamLJIJJLI.searchEventParamsExtra, searchEnterParamLJIJJLI.searchHybridInfoString, searchEnterParamLJIJJLI.aiVoiceString, searchEnterParamLJIJJLI.hubbleNewFrameworkParamString, searchEnterParamLJIJJLI.lifeLogicExtra, searchEnterParamLJIJJLI.lifeMallDiscounts);
                Activity currentActivity5 = appMonitor.getCurrentActivity();
                Intrinsics.checkNotNull(searchResultParam5);
                searchEnterParamCopy2.setCloseTransition(4);
                C1170490gSK.LIZLLL(currentActivity5, searchResultParam5, searchEnterParamCopy2, null, null, 0L, 56);
            }
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.sea369", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "SearchKeywordChangeMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1178680gfX(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "searchKeywordChange";
    }
}
