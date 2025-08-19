package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideLocalSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20537715Hw {
    public static OpenPushContinuesChatStrategy LIZIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return OpenPushContinuesChatStrategy.LJ.getValue();
        }
        return LIZ(conversationLJII);
    }

    public static OpenPushContinuesChatStrategy LIZ(Conversation conversation) {
        if (conversation == null) {
            StringBuilder sb = StringBuilderCache.get();
            ImContinuesChatOpenPushTipDialog.Companion.getClass();
            sb.append(ImContinuesChatOpenPushTipDialog.logTag);
            sb.append(OpenPushContinuesChatStrategy.LIZIZ);
            sb.append(" conversation is null, so not show");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return OpenPushContinuesChatStrategy.LJ.getValue();
        }
        StreakState streakStateLJIJJ = C20553215Nv.LIZIZ.LJIJJ(conversation.getConversationId());
        if (streakStateLJIJJ != StreakState.RECOVER) {
            Lazy lazy = IMContinuesChatPushGuideLocalSetting.LIZIZ;
            if (!((C1748360vUN) lazy.getValue()).LJ()) {
                if (streakStateLJIJJ != StreakState.LIGHT && !((C1748360vUN) lazy.getValue()).LIZJ()) {
                    return OpenPushContinuesChatStrategy.LJ.getValue();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb2.append(ImContinuesChatOpenPushTipDialog.logTag);
                sb2.append(OpenPushContinuesChatStrategy.LIZIZ);
                sb2.append(" stratege is normalOpenPushContinuesChatStrategy");
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return OpenPushContinuesChatStrategy.LIZJ.getValue();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        ImContinuesChatOpenPushTipDialog.Companion.getClass();
        sb3.append(ImContinuesChatOpenPushTipDialog.logTag);
        sb3.append(OpenPushContinuesChatStrategy.LIZIZ);
        sb3.append(" stratege is recoverOpenPushContinuesChatStrategy");
        IMLog.LIZ(StringBuilderCache.release(sb3));
        return OpenPushContinuesChatStrategy.LIZLLL.getValue();
    }
}
