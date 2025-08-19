package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.aweme.AiSearchStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0gz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190750gz0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        if ((!NewHubbleHomePageSearchPlan.LIZ() || !ABManager.getInstance().getBooleanValue(true, "ai_original_page_layout_style_in_new_hubble", 31744, true)) && !Intrinsics.areEqual(ABManager.getInstance().getStringValue(true, "ai_original_page_layout_style", 31744, "im_style"), "album_set_style") && !C942103fU.LIZ) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        if ((!NewHubbleHomePageSearchPlan.LIZ() || !ABManager.getInstance().getBooleanValue(true, "ai_original_page_layout_style_in_new_hubble", 31744, true)) && !Intrinsics.areEqual(ABManager.getInstance().getStringValue(true, "ai_original_page_layout_style", 31744, "im_style"), "album_set_style")) {
            return false;
        }
        return true;
    }

    public static void LJFF() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "ai_search_content");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_bottombar_text");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalPageUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalPageUtils", "mobEnterTextEvent", "(Ljava/lang/String;)V", "0");
    }

    public static boolean LJI(Aweme aweme) {
        String str;
        AiSearchStruct aiSearchStruct;
        String str2;
        String str3;
        AiSearchStruct aiSearchStruct2;
        AiSearchStruct aiSearchStruct3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前的shootWay信息为:");
        String str4 = null;
        if (aweme != null) {
            str = aweme.shootWay;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", aiSearchStruct信息为:");
        if (aweme != null) {
            aiSearchStruct = aweme.aiSearchStruct;
        } else {
            aiSearchStruct = null;
        }
        sb.append(aiSearchStruct);
        sb.append(", schema信息为:");
        if (aweme != null && (aiSearchStruct3 = aweme.aiSearchStruct) != null) {
            str2 = aiSearchStruct3.aiSearchShareReplaySchema;
        } else {
            str2 = null;
        }
        sb.append(str2);
        C1200500hEj.LIZIZ("SearchAiOriginalPageUtils", StringBuilderCache.release(sb));
        if (aweme != null) {
            str3 = aweme.shootWay;
        } else {
            str3 = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(str3, "ai_chat_result_publish", false, 2, null)) {
            if (aweme != null && (aiSearchStruct2 = aweme.aiSearchStruct) != null) {
                str4 = aiSearchStruct2.aiSearchShareReplaySchema;
            }
            if (!TextUtils.isEmpty(str4)) {
                if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode()) {
                    return false;
                }
                return true;
            }
        }
        C1200500hEj.LIZIZ("SearchAiOriginalPageUtils", "当前Aweme对象中未包含AI搜原文页必备数据，可能是精简Aweme对象");
        return false;
    }

    public static void LIZ(Context context, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return;
        }
        C2308908uS c2308908uSLIZ = C2308808uR.LIZ(context, curUser.getUid());
        String secUid = curUser.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        c2308908uSLIZ.LIZLLL(secUid);
        c2308908uSLIZ.LIZIZ(str, "enter_from");
        c2308908uSLIZ.LIZIZ(aweme.getRequestId(), "enter_from_request_id");
        c2308908uSLIZ.LIZIZ(aweme.getAid(), "id");
        c2308908uSLIZ.LIZIZ(aweme.getAid(), "source_aid");
        c2308908uSLIZ.LIZIZ(Integer.valueOf(aweme.getAwemeType()), "extra_aweme_type");
        AbstractC2309008uT.LIZ(c2308908uSLIZ, null, 3);
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJLL(0, aweme);
        enterPersonalDetailEvent.LJJJJIZL("click_head");
        if (str == null) {
            str = "";
        }
        enterPersonalDetailEvent.LIZJ = str;
        enterPersonalDetailEvent.LLIIJI = str;
        enterPersonalDetailEvent.LJJLI = aweme.getAuthorUid();
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = "ai_chat_original_page";
        enterPersonalDetailEvent.post();
    }

    public static C1172020gUn LIZJ(String docKey, String authorId, String enterFrom) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(docKey, "docKey");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SearchEnterParam searchEnterParam = new SearchEnterParam(null, enterFrom, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setSearchEnterParam(searchEnterParam);
        C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.SET_SEARCH_KEYWORD);
        c1172030gUo.LJII = NewRequestType.FIRST_BRUSH;
        ResponseType responseType = ResponseType.COMMON;
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        c1172030gUo.LJIIIZ = responseType;
        c1172030gUo.LJIIIIZZ = "/aweme/v1/search/gpt/aisearch/original_page/";
        c1172030gUo.LJIILIIL = "ai_chat_original_page";
        c1172030gUo.LJJIJIL = docKey;
        c1172030gUo.LJJIJL = authorId;
        c1172030gUo.LJIJI = searchEnterParam;
        c1172030gUo.LJIJ = searchResultParam;
        boolean z = C1189260gwb.LIZ;
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1172030gUo.LJJJIL = str;
        if (!C942103fU.LIZ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1172030gUo.LJJJJ = str2;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_original_page_show_double_list", 31744, true)) {
            str4 = "0";
        }
        c1172030gUo.LJJIZ = str4;
        if (LJ()) {
            str3 = "album_set_style";
        } else {
            str3 = "im_style";
        }
        c1172030gUo.LJJIJLIJ = str3;
        return c1172030gUo.LIZIZ();
    }

    public static void LIZIZ(String enterMethod, Aweme aweme, Context context, AccountProxyService.OnLoginCallback callback) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (AccountProxyService.userService().isLogin()) {
            callback.onResultOK();
            return;
        }
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("group_id", aweme.getAid());
        c0vss.LIZ.putString("log_pb", C14KB.LIZIZ(0, aweme.getAid()));
        AccountProxyService.showLogin(context, "ai_search_content", enterMethod, c0vss.LIZ, callback);
    }
}
