package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMAIChatSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711480uWt {
    public static final C1711470uWs LIZ = new Function4<SessionInfo, String, Activity, Boolean, Unit>() { // from class: X.0uWs
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(SessionInfo sessionInfo, String enterMethod, Activity context, Boolean bool) {
            bool.booleanValue();
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(context, "context");
            return Unit.INSTANCE;
        }
    };
    public static final C1711460uWr LIZIZ = new Function4<SessionInfo, String, Activity, Boolean, Unit>() { // from class: X.0uWr
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(SessionInfo sessionInfo, String enterMethod, Activity activity, Boolean bool) {
            IMUser fromUser;
            boolean z;
            Object obj;
            String str;
            SessionInfo sessionInfo2 = sessionInfo;
            Activity context = activity;
            boolean zBooleanValue = bool.booleanValue();
            Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(context, "context");
            if ((sessionInfo2 instanceof SingleSessionInfo) && (fromUser = ((SingleSessionInfo) sessionInfo2).getFromUser()) != null) {
                ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                if (sessionInfo2.getEnterFrom() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                iLegacyServiceLJFF.LJJIIZI(context, fromUser, z, sessionInfo2.isAuthorSupporterChat(), zBooleanValue, false);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo2.getConversationId());
                boolean zLIZ = ImAbNewReportV2Experiment.LIZ();
                String str2 = ProfileManager.VERSION;
                if (zLIZ) {
                    C1711930uXc c1711930uXc = new C1711930uXc(sessionInfo2.getConversationId());
                    if (ABIMAIChatSwitchSetting.LIZ()) {
                        IMUser iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "goSingleChatDetail");
                        if (SingleAIDoubleHelper.LJIIIZ(iMUserLJIJJ)) {
                            if (!SingleAIDoubleHelper.LJIIJ(conversationLJII)) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            c1711930uXc.LIZJ("ai_response_status", str);
                        }
                        if (!SingleAIDoubleHelper.LJII(iMUserLJIJJ)) {
                            str2 = "0";
                        }
                        c1711930uXc.LIZJ("is_have_private_chat_ai", str2);
                    }
                    c1711930uXc.report();
                } else {
                    String conversationId = sessionInfo2.getConversationId();
                    String singleChatFromUserId = sessionInfo2.getSingleChatFromUserId();
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", enterMethod), TuplesKt.to("group_type", ""), TuplesKt.to("user_role", ""));
                    if (ABIMAIChatSwitchSetting.LIZ()) {
                        IMUser iMUserLJIJJ2 = ConversationExtKt.LJIJJ(conversationLJII, "goSingleChatDetail");
                        if (SingleAIDoubleHelper.LJIIIZ(iMUserLJIJJ2)) {
                            if (!SingleAIDoubleHelper.LJIIJ(conversationLJII)) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            mapMutableMapOf.put("ai_response_status", obj);
                        }
                        if (!SingleAIDoubleHelper.LJII(iMUserLJIJJ2)) {
                            str2 = "0";
                        }
                        mapMutableMapOf.put("is_have_private_chat_ai", str2);
                    }
                    C1854550yFe.LLFII(conversationId, singleChatFromUserId, mapMutableMapOf);
                }
            }
            return Unit.INSTANCE;
        }
    };
    public static final C574990Ma6 LIZJ = new Function4<SessionInfo, String, Activity, Boolean, Unit>() { // from class: X.0Ma6
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(SessionInfo sessionInfo, String str, Activity activity, Boolean bool) {
            FragmentActivity fragmentActivity;
            SessionInfo sessionInfo2 = sessionInfo;
            String enterMethod = str;
            Activity context = activity;
            bool.booleanValue();
            Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(context, "context");
            if (sessionInfo2 instanceof GroupSessionInfo) {
                if (Intrinsics.areEqual(sessionInfo2.getEnterFromForMob(), "operation_link")) {
                    enterMethod = sessionInfo2.getEnterFromForMob();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, String> logExtras = sessionInfo2.getLogExtras();
                if (logExtras == null) {
                    logExtras = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(logExtras);
                linkedHashMap.put("to_user_id", "");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo2.getConversationId());
                if (conversationLJII != null) {
                    if (!C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
                        if (ImAbNewReportV2Experiment.LIZ()) {
                            new C1711930uXc(sessionInfo2.getConversationId()).report();
                        } else {
                            GroupSessionInfo groupSessionInfo = (GroupSessionInfo) sessionInfo2;
                            C1854550yFe.LJJLIIIJLLLLLLLZ(groupSessionInfo.getGroupRole(), Boolean.TRUE, conversationLJII.getConversationId(), groupSessionInfo.getGroupType(), enterMethod, linkedHashMap);
                        }
                        C553540Lgb.LIZLLL(conversationLJII, context);
                    } else {
                        if (ImAbNewReportV2Experiment.LIZ()) {
                            new C1711930uXc(sessionInfo2.getConversationId()).report();
                        } else {
                            GroupSessionInfo groupSessionInfo2 = (GroupSessionInfo) sessionInfo2;
                            C1854550yFe.LJJLIIIJLLLLLLLZ(groupSessionInfo2.getGroupRole(), Boolean.FALSE, conversationLJII.getConversationId(), groupSessionInfo2.getGroupType(), enterMethod, linkedHashMap);
                        }
                        IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
                        FragmentManager supportFragmentManager = null;
                        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                        }
                        iMessageListServiceLJI.LJIJJLI(supportFragmentManager, conversationLJII);
                    }
                }
                if (!C1754050vdY.LJ().LIZ.getBoolean("key_group_silent_yellow_dot_showed", false)) {
                    C1754050vdY.LJ().LIZ.storeBoolean("key_group_silent_yellow_dot_showed", true);
                }
            }
            return Unit.INSTANCE;
        }
    };
}
