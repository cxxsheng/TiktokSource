package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717860uhB {
    public static final /* synthetic */ C1717860uhB LIZ = new C1717860uhB();

    public static int LIZ(Context context, SessionInfo sessionInfo) {
        String localKV;
        AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic;
        Map<Integer, EnterChatResponse> mapLJIILLIIL;
        EnterChatResponse enterChatResponse;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (context != null && (absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) RipsDslKt.getRipsService(context, AbsEnterChatRequestServiceLogic.class, RipsScene.ChatRoom)) != null && (mapLJIILLIIL = absEnterChatRequestServiceLogic.LJIILLIIL()) != null && (enterChatResponse = mapLJIILLIIL.get(1)) != null) {
            C1718600uiN c1718600uiNLJJLJ = enterChatResponse.LJJLJ();
            if (c1718600uiNLJJLJ != null) {
                return c1718600uiNLJJLJ.LIZ();
            }
            return 0;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII != null && (localKV = conversationLJII.getLocalKV("menu_input_style")) != null) {
            return Integer.parseInt(localKV);
        }
        return -1;
    }

    public static boolean LIZIZ(Context context, SessionInfo sessionInfo) {
        boolean z;
        if (sessionInfo == null || sessionInfo.getRecommendQuestion() != null) {
            return false;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().hasRecordedConvMenuStatus(sessionInfo.getConversationId())) {
            if (C1750190vXK.LIZ().getConvLastShowMenu(sessionInfo.getConversationId())) {
                String conversationId = sessionInfo.getConversationId();
                Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has_menu_data_");
                sb.append(conversationId);
                if (uidKeva.getBoolean(StringBuilderCache.release(sb), false)) {
                    z = true;
                }
            }
            z = false;
        } else {
            int iLIZ = LIZ(context, sessionInfo);
            if (iLIZ != InputMenuStyle.SHOW_MENU_CAN_SWITCH_INPUT.getStyle() && iLIZ != InputMenuStyle.SHOW_MENU_NOT_SWITCH_INPUT.getStyle()) {
                if (!PlatformConfManager.LIZIZ(ConfType.MENU_NEW.getType(), sessionInfo.getConversationId())) {
                    z = false;
                }
            }
            z = true;
        }
        if (ABIMDisableActionExp.LIZ() && !sessionInfo.isConsultChat() && ImBanInfoManager.LIZIZ()) {
            return false;
        }
        return z;
    }
}
