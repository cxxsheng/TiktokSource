package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yO8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859810yO8 extends C1859790yO6 {
    @Override // X.C1859790yO6
    public final UnreadState LIZ(Conversation conversation) {
        String str;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            return new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0);
        }
        if (!ConversationExtKt.LLILZ(conversation) && !ConversationExtKt.LLF(conversation)) {
            if (ConversationExtKt.LLILZIL(conversation)) {
                Map<String, String> localExt = conversation.getLocalExt();
                if (localExt != null) {
                    str = localExt.get("a:s_recommend_group_inivite_card_un_read");
                } else {
                    str = null;
                }
                return new UnreadState(!Intrinsics.areEqual(str, ProfileManager.VERSION) ? 1 : 0, UnreadState.UnreadStyle.Dot, 0, 0);
            }
            if (conversation.isFolded() && ABImFoldedBoxExp.enableGroupType(conversation)) {
                return new UnreadState((int) conversation.getUnreadCount(), UnreadState.UnreadStyle.Dot, 0, 0);
            }
            if (C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversation.getConversationId())) {
                if (conversation.getUnreadCount() > 0) {
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    C20433614qh.LJ().markConversationRead(C1754620veT.LIZ(conversationId).LIZIZ);
                }
                return new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0);
            }
            return super.LIZ(conversation);
        }
        UnreadState unreadStateLIZ = super.LIZ(conversation);
        if (unreadStateLIZ.LIZJ() == UnreadState.UnreadStyle.Number && conversation.isMute() && ConversationExtKt.LLILIL(conversation)) {
            unreadStateLIZ.LJFF(UnreadState.UnreadStyle.Dot);
        }
        return unreadStateLIZ;
    }
}
