package X;

import android.content.res.AssetManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeSearchDegradeAB;
import com.ss.android.ugc.aweme.discover.commodity.settings.CommodityIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168310gOo {
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static final /* synthetic */ int LIZJ = 0;

    public static String LIZIZ(ECSearchParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        String keyword = searchParam.getKeyword();
        if (keyword != null && keyword.length() != 0) {
            return String.valueOf(LIZ);
        }
        return String.valueOf(LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v90, types: [com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService] */
    /* JADX WARN: Type inference failed for: r0v92, types: [com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47, types: [int] */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r2v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, org.json.JSONObject] */
    public static JSONObject LIZ(FragmentActivity fragmentActivity, ECSearchParam searchParam, IEcMiddlePageBffManager iEcMiddlePageBffManager) {
        FeedModel feedModelLJJ;
        JsonObject jsonObjectLIZ;
        String strLJJJJLL;
        List<String> listLIZIZ;
        List<String> listLIZ;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        ?? LJJIZ;
        boolean zLJIIJ;
        boolean zLJJIJ;
        ?? LIZ2;
        ?? LIZ3;
        int iIntValue;
        JSONArray jSONArrayLJFF;
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        ?? jSONObject = new JSONObject();
        String nonFullConfig = searchParam.getNonFullConfig();
        if (nonFullConfig != null) {
            try {
                C1171090gTI c1171090gTILIZLLL = ((C1171080gTH) new Gson().fromJson(nonFullConfig, C1171080gTH.class)).LIZLLL();
                if (c1171090gTILIZLLL != null && (c1171090gTILIZLLL.LIZ() || c1171090gTILIZLLL.LIZIZ())) {
                    jSONObject.put("seven_page_can_slide", ProfileManager.VERSION);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mid4.req1.saa3", "buglpro7", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "middle_parse_config_error");
            }
        }
        jSONObject.put("enter_from", searchParam.getEnterFrom());
        String enterFromSecond = searchParam.getEnterFromSecond();
        if (enterFromSecond == null) {
            enterFromSecond = "";
        }
        jSONObject.put("enter_from_second", enterFromSecond);
        String previousPage = searchParam.getPreviousPage();
        if (previousPage == null) {
            previousPage = "";
        }
        jSONObject.put("previous_page", previousPage);
        jSONObject.put("search_style", searchParam.getSearchStyle());
        if (fragmentActivity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            jSONObject.put("isKeyBoardShow", SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).jl1());
            jSONObject.put("keyBoardHeight", UIUtils.px2dip(fragmentActivity, KeyboardUtils.getKeyBoardHeightInPx()));
        }
        jSONObject.put("search_entrance_style", searchParam.getSearchEntranceStyle());
        jSONObject.put("is_search_button", searchParam.isSearchButton());
        jSONObject.put("enter_from_method", searchParam.getEnterFromMethod());
        boolean z = true;
        if (AwemeSearchDegradeAB.LIZ("guess_you_search")) {
            jSONObject.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
        }
        ?? jSONObject2 = new JSONObject();
        jSONObject2.put("is_saas", ProfileManager.VERSION);
        String authorId = searchParam.getAuthorId();
        if (authorId == null) {
            authorId = "";
        }
        jSONObject2.put("authorId", authorId);
        jSONObject2.put("middleInfoExtra", searchParam.getMiddlePageParams());
        jSONObject2.put("ecomSceneID", searchParam.getEcomSceneId());
        String groupId = searchParam.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        jSONObject2.put("gid", groupId);
        jSONObject2.put("gs_preload", "0");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", UGCMonitor.TYPE_VIDEO);
        String videoPhWord = searchParam.getVideoPhWord();
        if (videoPhWord == null) {
            videoPhWord = "";
        }
        jSONObject3.put("word", videoPhWord);
        String videoPhWordInfo = searchParam.getVideoPhWordInfo();
        if (videoPhWordInfo != null) {
            JSONObject jSONObject4 = new JSONObject(videoPhWordInfo);
            String strOptString = jSONObject4.optString("word");
            if (strOptString == null) {
                strOptString = "";
            }
            jSONObject3.put("word", strOptString);
            String strOptString2 = jSONObject4.optString("word_id");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            jSONObject3.put("wordId", strOptString2);
            String strOptString3 = jSONObject4.optString("word_log_id");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            jSONObject3.put("wordLogId", strOptString3);
        }
        jSONObject2.put("wordInfo", jSONObject3);
        IntermediateSettingsHistory intermediateSettingsHistory = CommodityIntermediateContainerSettingsHistory.LIZJ;
        JsonElement jsonElement = null;
        if (intermediateSettingsHistory != null) {
            Integer numLIZJ = intermediateSettingsHistory.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 1;
            }
            List<String> listLIZ2 = intermediateSettingsHistory.LIZ();
            if (listLIZ2 == null) {
                listLIZ2 = new ArrayList<>();
            }
            SearchEnterParam searchEnterParam = searchParam.getSearchEnterParam();
            if (searchEnterParam != null) {
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    jSONArrayLJFF = iCommodityBusinessServiceLIZ.LJFF(searchEnterParam, Integer.valueOf(iIntValue), 10, listLIZ2);
                } else {
                    jSONArrayLJFF = null;
                }
                jSONObject2.put("historyData", jSONArrayLJFF);
            }
        }
        jSONObject2.put("clickIntoSearchTime", LIZIZ(searchParam));
        jSONObject2.put("enterSearchInitTime", LIZ);
        if (SettingsManager.getInstance().getIntValue("disable_saas_middle_page_prefetch", 0) != 0) {
            z = false;
        }
        if (z) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ2 != null) {
                LJJIZ = iCommodityBusinessServiceLIZ2.LJJIZ();
            } else {
                LJJIZ = 0;
            }
            jSONObject2.put("ecPrefetchGuessWordsAB", LJJIZ);
            if (LJJIZ != 0 && (LIZ3 = C877770YOu.LIZ()) != 0) {
                LIZ3.LJJJIL(jSONObject2);
            }
            ICommodityBusinessService iCommodityBusinessServiceLIZ3 = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ3 != null) {
                zLJIIJ = iCommodityBusinessServiceLIZ3.LJIIJ();
            } else {
                zLJIIJ = false;
            }
            ICommodityBusinessService iCommodityBusinessServiceLIZ4 = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ4 != null) {
                zLJJIJ = iCommodityBusinessServiceLIZ4.LJJIJ();
            } else {
                zLJJIJ = false;
            }
            if ((zLJIIJ || zLJJIJ) && (LIZ2 = C877770YOu.LIZ()) != 0) {
                LIZ2.LJJIIJ(jSONObject2);
            }
        }
        jSONObject.put("biz", jSONObject2);
        jSONObject.put("isTeenagerMode", ComplianceServiceProvider.teenModeService().isTeenModeON() ? 1 : 0);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        jSONObject.put("isAccessibility", C0HHR.LIZIZ(appContextManager.getApplicationContext()) ? 1 : 0);
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ5 = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ5 == null || (feedModelLJJ = iCommodityBusinessServiceLIZ5.LJJ()) == null) {
            try {
                StringBuilder sb = new StringBuilder();
                AssetManager assets = appContextManager.getApplicationContext().getAssets();
                Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(assets.open("intermediate/search_commodity_fallback.json"))), new ALambdaS910S0100000_26(sb, 407));
                feedModelLJJ = (FeedModel) GsonUtil.getGson().fromJson(sb.toString(), FeedModel.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.mid4.req1.saa3", "gdefcon", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("SearchLog", "read intermediate page config failed.", e2);
                feedModelLJJ = null;
            }
        }
        JSONObject jSONObject5 = new JSONObject();
        if (feedModelLJJ != null && (renderInfo = feedModelLJJ.getRenderInfo()) != null && (renderInfoItem = renderInfo.get(0)) != null) {
            jsonObjectLIZ = renderInfoItem.LIZ();
        } else {
            jsonObjectLIZ = null;
        }
        if (jsonObjectLIZ != null) {
            jsonElement = jsonObjectLIZ.get("meta_data");
        }
        C1168320gOp c1168320gOp = (C1168320gOp) GsonProtectorUtils.fromJson(GsonUtil.getGson(), jsonElement, C1168320gOp.class);
        if (c1168320gOp != null && (listLIZ = c1168320gOp.LIZ()) != null) {
            for (String str : listLIZ) {
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(str);
                if (valueByKey == null) {
                    valueByKey = "";
                }
                jSONObject5.put(str, valueByKey);
            }
        }
        if (c1168320gOp != null && (listLIZIZ = c1168320gOp.LIZIZ()) != null) {
            for (String str2 : listLIZIZ) {
                Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(str2);
                if (valueByKey2 == null) {
                    valueByKey2 = "";
                }
                jSONObject5.put(str2, valueByKey2);
            }
        }
        jSONObject.put("settings", jSONObject5);
        if (Intrinsics.areEqual(searchParam.getEnterFrom(), "others_homepage")) {
            jSONObject.put("isFromMyHomepage", Intrinsics.areEqual(searchParam.getPreviousPage(), "personal_homepage") ? 1 : 0);
            jSONObject.put("authorName", searchParam.getAuthorName());
        }
        jSONObject.put("personal_recommend_status", ComplianceServiceProvider.businessService().isPersonalRecommendOn());
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ6 = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ6 == null || (strLJJJJLL = iCommodityBusinessServiceLIZ6.LJJJJLL()) == null) {
            strLJJJJLL = "off";
        }
        jSONObject.put("is_private_search", strLJJJJLL);
        jSONObject.put("app_session_id", C21689519nm.LIZ.LIZ());
        if (iEcMiddlePageBffManager != 0) {
            iEcMiddlePageBffManager.tryPutBffDataToGlobalProps(jSONObject);
        }
        return jSONObject;
    }
}
