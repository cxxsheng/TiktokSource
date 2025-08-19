package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeSearchDegradeAB;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.CrossDeviceSearchHistoryExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.CrossDeviceSearchHistoryNumExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchMap;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168530gPA implements InterfaceC1168590gPG {
    public static final C1168530gPA LIZ = new C1168530gPA();
    public static volatile JSONObject LIZIZ;

    @Override // X.InterfaceC1168590gPG
    public final TemplateData LJ(SearchEnterParam enterParam) {
        IntermediateSettingsHistory intermediateSettingsHistoryLJIIIZ;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#generalGetTemplateData");
        }
        try {
            InterfaceC1168100gOT interfaceC1168100gOTLIZIZ = C1168060gOP.LIZIZ(enterParam);
            TemplateData templateDataEmpty = TemplateData.empty();
            Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty(...)");
            ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(enterParam);
            if ((iSearchHistoryManagerLJ instanceof ICrossDeviceSearchHistoryManager) && (intermediateSettingsHistoryLJIIIZ = interfaceC1168100gOTLIZIZ.LJIIIZ()) != null) {
                List<String> listLIZ = intermediateSettingsHistoryLJIIIZ.LIZ();
                if (listLIZ == null) {
                    listLIZ = new ArrayList<>();
                }
                SearchHistoryHelper.LIZLLL((ICrossDeviceSearchHistoryManager) iSearchHistoryManagerLJ, listLIZ, CrossDeviceSearchHistoryNumExperiment.LIZ(), templateDataEmpty);
            }
            return templateDataEmpty;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#generalGetTemplateData");
            }
        }
    }

    @Override // X.InterfaceC1168590gPG
    public final Map<String, Object> LIZLLL(SearchEnterParam enterParam) {
        Object obj;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#generalGetGlobalProps");
        }
        try {
            Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(JsonExtKt.toMap(LIZ.LJI(enterParam)));
            mutableMap.put("biz", LJFF(enterParam));
            if (LIZIZ == null) {
                LIZIZ = C1168500gP7.LIZLLL(C1168060gOP.LIZIZ(enterParam).LJIL());
            }
            JSONObject jSONObject = LIZIZ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            mutableMap.put("settings", jSONObject);
            mutableMap.put("isAnnieX", 1);
            mutableMap.put("use_native_performance", 1);
            mutableMap.put("deep_think", Integer.valueOf(SearchInputBarAiConfig.LIZ().getEnable() ? 1 : 0));
            boolean zIsEnable = SearchEntranceService.INSTANCE.getSearchC2VariableCollector().isEnable();
            String str = ProfileManager.VERSION;
            if (!zIsEnable) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            mutableMap.put("enable_new_dc_sar", obj);
            if (!SearchLiveStatusTouchPrefetch.LIZ()) {
                str = "0";
            }
            mutableMap.put("search_history_enable_frequent", str);
            return mutableMap;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#generalGetGlobalProps");
            }
        }
    }

    @Deprecated(message = "直接使用 getGlobalProps 即可，放在这里需要多一次类型转换")
    public final JSONObject LJI(SearchEnterParam searchEnterParam) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        Object enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        Object obj = "";
        if (enterSearchFrom == null) {
            enterSearchFrom = "";
        }
        jSONObject.put("enter_from", enterSearchFrom);
        Object enterFromSecond = searchEnterParam.getEnterFromSecond();
        if (enterFromSecond == null) {
            enterFromSecond = "";
        }
        jSONObject.put("enter_from_second", enterFromSecond);
        Object previousPage = searchEnterParam.getPreviousPage();
        if (previousPage == null) {
            previousPage = "";
        }
        jSONObject.put("previous_page", previousPage);
        Object searchStyle = searchEnterParam.getSearchStyle();
        if (searchStyle != null) {
            obj = searchStyle;
        }
        jSONObject.put("search_style", obj);
        if (AwemeSearchDegradeAB.LIZ("guess_you_search")) {
            jSONObject.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("clickMagnifyingGlassTime", C1168500gP7.LIZIZ(searchEnterParam));
        jSONObject2.put("commentPanelIsOpened", searchEnterParam.getCommentPanelIsOpened());
        jSONObject2.put("isFirstLaunchSearch", C890070Yp8.LIZ);
        jSONObject2.put("isTouchPrefetch", searchEnterParam.getGsTouchPrefetch() ? 1 : 0);
        jSONObject2.put("isIntermediatePrefetch", searchEnterParam.getIntermediatePrefetch() ? 1 : 0);
        jSONObject2.put("isTouchPrefetchCoin", searchEnterParam.getCoinTouchPrefetch() ? 1 : 0);
        jSONObject2.put("isTouchPrefetchHot", searchEnterParam.getHotTouchPrefetch() ? 1 : 0);
        jSONObject.put("log", jSONObject2);
        jSONObject.put("isTeenagerMode", ComplianceServiceProvider.teenModeService().isTeenModeON() ? 1 : 0);
        jSONObject.put("personal_recommend_status", ComplianceServiceProvider.businessService().isPersonalRecommendOn());
        jSONObject.put("is_private_search", PrivacySearchManager.LIZ());
        String keyword = searchEnterParam.getKeyword();
        if (keyword != null && keyword.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("is_passive_search", i ^ 1);
        jSONObject.put("enable_more_history_page", CrossDeviceSearchHistoryExperiment.LIZ() ? 1 : 0);
        jSONObject.put("history_default_display_num", CrossDeviceSearchHistoryNumExperiment.LIZ());
        jSONObject.put("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        jSONObject.put("mob_params_extra", searchEnterParam.getMobParamsExtra());
        return jSONObject;
    }

    public static JSONObject LJFF(SearchEnterParam searchEnterParam) throws JSONException {
        Aweme awemeById;
        Object obj;
        JSONObject jSONObject;
        Object obj2;
        PlayProgressStruct playProgressStruct;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int iIntValue;
        int iIntValue2;
        Integer numLIZIZ;
        JSONObject jSONObject2 = new JSONObject();
        InterfaceC1168100gOT interfaceC1168100gOTLIZIZ = C1168060gOP.LIZIZ(searchEnterParam);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Object objValueOf = null;
        if (iAwemeServiceLJIJI != null) {
            awemeById = iAwemeServiceLJIJI.getAwemeById(searchEnterParam.getGroupId());
        } else {
            awemeById = null;
        }
        Object authorId = searchEnterParam.getAuthorId();
        String str = "";
        if (authorId == null) {
            authorId = "";
        }
        jSONObject2.put("authorId", authorId);
        Object hotListKeyword = searchEnterParam.getHotListKeyword();
        if (hotListKeyword == null) {
            hotListKeyword = "";
        }
        jSONObject2.put("hotlist_keyword", hotListKeyword);
        Object hotListParam = searchEnterParam.getHotListParam();
        if (hotListParam == null) {
            hotListParam = "";
        }
        jSONObject2.put("hotlist_param", hotListParam);
        jSONObject2.put("middleInfoExtra", searchEnterParam.getIntermediatePageParams());
        Object objConsumeGid = searchEnterParam.consumeGid();
        if (objConsumeGid == null) {
            objConsumeGid = "";
        }
        jSONObject2.put("gid", objConsumeGid);
        Object obj3 = "0";
        if (!SearchAdvanceNetRequestPresenter.LJII) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject2.put("gs_preload", obj);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", UGCMonitor.TYPE_VIDEO);
        String videoPhWord = searchEnterParam.getVideoPhWord();
        if (videoPhWord == null) {
            videoPhWord = "";
        }
        jSONObject3.put("word", videoPhWord);
        String videoPhWordInfo = searchEnterParam.getVideoPhWordInfo();
        if (videoPhWordInfo != null) {
            try {
                jSONObject = new JSONObject(videoPhWordInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.int7.dy.dat.SingleFeedDataProvider", "getBiz", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("word");
            if (strOptString == null) {
                strOptString = "";
            }
            jSONObject3.put("word", strOptString);
            String strOptString2 = jSONObject.optString("word_id");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            jSONObject3.put("wordId", strOptString2);
            String strOptString3 = jSONObject.optString("word_log_id");
            if (strOptString3 != null) {
                str = strOptString3;
            }
            jSONObject3.put("wordLogId", str);
            jSONObject3.put("box_impr_id", jSONObject.optString("box_impr_id"));
        }
        jSONObject2.put("wordInfo", jSONObject3);
        ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(searchEnterParam);
        if (!(iSearchHistoryManagerLJ instanceof ICrossDeviceSearchHistoryManager)) {
            IntermediateSettingsHistory intermediateSettingsHistoryLJIIIZ = interfaceC1168100gOTLIZIZ.LJIIIZ();
            if (intermediateSettingsHistoryLJIIIZ != null && (numLIZIZ = intermediateSettingsHistoryLJIIIZ.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 10;
            }
            if (intermediateSettingsHistoryLJIIIZ != null) {
                Integer numLIZJ = intermediateSettingsHistoryLJIIIZ.LIZJ();
                if (numLIZJ != null) {
                    iIntValue2 = numLIZJ.intValue();
                } else {
                    iIntValue2 = 1;
                }
                List<String> listLIZ = intermediateSettingsHistoryLJIIIZ.LIZ();
                if (listLIZ == null) {
                    listLIZ = new ArrayList<>();
                }
                Intrinsics.checkNotNull(iSearchHistoryManagerLJ);
                jSONObject2.put("historyData", C1167210gN2.LIZJ(iSearchHistoryManagerLJ, "", Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue), null, listLIZ, null, false, false));
            }
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectLIZIZ = VideoInfoExtraHelper.LIZIZ(searchEnterParam.getVideoInfoExtra(), null);
            if (jSONObjectLIZIZ != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            jSONObject4.putOpt("log_info_for_server", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject4.putOpt("log_info_for_tracker", VideoInfoExtraHelper.LIZ(searchEnterParam));
            jSONObject4.putOpt("feed_total_play_duration", C1167410gNM.LIZIZ(searchEnterParam));
            jSONObject2.put("log_info", jSONObject4);
            jSONObject2.put("feed_total_play_duration", C1167410gNM.LIZIZ(searchEnterParam));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.int7.dy.dat.SingleFeedDataProvider", "getBiz", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "generateLynxGlobalPropsExceptionn");
        }
        jSONObject2.put("disable_recom_search", GuessSearchSwitchHelper.LIZ() ? 1 : 0);
        if (C1167890gO8.LIZ) {
            jSONObject2.put("disable_get_guess_search_data_object", 1);
        }
        VideoInfoExtraHelper.LIZLLL(searchEnterParam, jSONObject2);
        NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
        jSONObject2.putOpt("business_id", SearchAdvanceNetRequestPresenter.LIZ(searchEnterParam, searchEnterParam.getEnterSearchFrom()));
        if (awemeById != null && (playProgressStruct = awemeById.playProgress) != null) {
            objValueOf = Long.valueOf(playProgressStruct.playProgress);
        }
        jSONObject2.putOpt("video_play_duration", objValueOf);
        jSONObject2.putOpt("from_group_id", searchEnterParam.getAwemeId());
        jSONObject2.putOpt("history_search_query", SearchAdvanceNetRequestPresenter.LIZJ(searchEnterParam, false));
        String widgetSearchExtra = searchEnterParam.getWidgetSearchExtra();
        if (widgetSearchExtra != null) {
            try {
                jSONObject2.putOpt("widget_search_suggest", new JSONObject(widgetSearchExtra));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.int7.dy.dat.SingleFeedDataProvider", "getBiz", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e3);
            }
        }
        int iLIZ = C855730Xaq.LIZJ.LIZ(0, "show_search_feed");
        if (iLIZ <= 0) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        jSONObject2.putOpt("enable_middle_page_guess", obj2);
        if (iLIZ == 1) {
            obj3 = ProfileManager.VERSION;
        }
        jSONObject2.putOpt("middle_page_landing_guess", obj3);
        if (SearchTransferFeedPrefetchMap.INSTANCE.LIZ()) {
            jSONObject2.put("disable_guess_prefetch", 1);
        }
        return jSONObject2;
    }

    @Override // X.InterfaceC893620Yur
    public final TemplateData LIZ(Context context, C893960YvP c893960YvP) {
        return C1168540gPB.LJ(this, context, c893960YvP);
    }

    @Override // X.InterfaceC893620Yur
    public final Map<String, Object> LIZIZ(Context context, C893960YvP c893960YvP) {
        return C1168540gPB.LIZJ(this, context, c893960YvP);
    }

    @Override // X.InterfaceC893620Yur
    public final Map<String, Object> LIZJ(DynamicCardContext dynamicCardContext, C893960YvP c893960YvP) {
        return C1168540gPB.LIZLLL(dynamicCardContext, c893960YvP);
    }
}
