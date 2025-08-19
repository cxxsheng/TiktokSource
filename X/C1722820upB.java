package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMAIChatSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBtmLogSetting;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722820upB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SessionInfo sessionInfo, int i, Context context, Integer num) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (sessionInfo == null) {
            return;
        }
        if (i != 4) {
            if (i != 5) {
                str = "";
            } else {
                str = "audio";
            }
        } else {
            str = "text";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", sessionInfo.getEnterMethodForMob());
        c1849320y7D.LJJIFFI("enter_from", sessionInfo.getEnterFromForMob());
        c1849320y7D.LJJIFFI("chat_type", C1854550yFe.LJJ(sessionInfo));
        c1849320y7D.LJJIFFI("conversation_id", sessionInfo.getConversationId());
        c1849320y7D.LJJIFFI("to_user_id", sessionInfo.getSingleChatFromUserId());
        c1849320y7D.LJJIFFI("process_id", C1854550yFe.LJJIIZ(sessionInfo.getConversationId()));
        c1849320y7D.LJJIFFI("input_status", str);
        c1849320y7D.LJI(num, "msg_cnt");
        c1849320y7D.LJIL(sessionInfo.getRelationTag(), "relation_tag");
        c1849320y7D.LJJIFFI("session_id", C1854550yFe.LJJIIZ(sessionInfo.getConversationId()));
        List<Integer> list = ZoomUtils.LIZ;
        Map<String, Float> mapLJIIJ = PlatformAbility.LIZIZ.getFont().LJIIJ(context);
        if (mapLJIIJ != null) {
            for (Map.Entry<String, Float> entry : mapLJIIJ.entrySet()) {
                c1849320y7D.LJI(entry.getValue(), entry.getKey());
            }
        }
        IMUser iMUserLJIJJ = null;
        if (sessionInfo.isSingleChat()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            boolean zLJFF = SingleAIDoubleHelper.LJFF(conversationLJII);
            boolean zLIZ = ABIMAIChatSwitchSetting.LIZ();
            String str4 = ProfileManager.VERSION;
            if (zLIZ) {
                if (conversationLJII != null) {
                    iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "logEnterChatSuccess");
                }
                if (SingleAIDoubleHelper.LJIIIZ(iMUserLJIJJ)) {
                    if (!SingleAIDoubleHelper.LJIIJ(conversationLJII)) {
                        str3 = "0";
                    } else {
                        str3 = ProfileManager.VERSION;
                    }
                    c1849320y7D.LJJIFFI("ai_response_status", str3);
                }
                zLJFF = SingleAIDoubleHelper.LJII(iMUserLJIJJ);
            }
            if (!zLJFF) {
                str4 = "0";
            }
            c1849320y7D.LJJIFFI("is_have_private_chat_ai", str4);
        }
        Map<String, String> logExtras = sessionInfo.getLogExtras();
        if (logExtras != null && (str2 = logExtras.get("from_homepage_familiar")) != null) {
            c1849320y7D.LJJIFFI("from_homepage_familiar", str2);
        }
        if (ABIMBtmLogSetting.LIZ()) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
            Activity topActivity = ActivityStack.getTopActivity();
            c1736950vByLIZJ.getClass();
            PageFinder pageFinderVia = PageFinder.via(C1754270vdu.LIZIZ().LJJJIL(topActivity, false, true));
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b17614.c0.d0", pageFinderVia);
            c1849320y7D.LJI(mapCreateReportParams.get("btm"), "btm");
            c1849320y7D.LJI(mapCreateReportParams.get("btm_pre"), "btm_pre");
            c1849320y7D.LJI(mapCreateReportParams.get("btm_ppre"), "btm_ppre");
        }
        C1866710yZG.LJFF("enter_chat_success", c1849320y7D.builder());
    }
}
