package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty;
import com.ss.android.ugc.aweme.im.sdk.module.session.like.DmFlavorHelper;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0yO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859800yO7 implements UnreadCountCalculator {
    public final C1859790yO6 LIZ = new C1859790yO6();
    public final C1859820yO9 LIZIZ = new C1859820yO9();
    public final C1859810yO8 LIZJ = new C1859810yO8();

    @Override // com.bytedance.im.core.client.UnreadCountCalculator
    public final void updateBizUnreadCountCallBack() {
        C1754050vdY.LJ().LIZ.storeBoolean("group_reverse_fans", false);
    }

    @Override // com.bytedance.im.core.client.UnreadCountCalculator
    public final boolean forceUpdateBizUnreadCount() {
        String string = C1754050vdY.LJ().LIZ.getString("group_chat_reverse_type", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localGroupReverseType:");
        sb.append(string);
        IMLog.i(StringBuilderCache.release(sb));
        return C1754050vdY.LJ().LIZ.getBoolean("group_reverse_fans", false);
    }

    @Override // com.bytedance.im.core.client.UnreadCountCalculator
    public final long calculateUnreadCount(Conversation conversation) {
        UnreadState unreadStateLIZ;
        if (conversation == null) {
            return 0L;
        }
        if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            unreadStateLIZ = this.LIZIZ.LIZ(conversation);
        } else if (conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            unreadStateLIZ = this.LIZJ.LIZ(conversation);
        } else {
            unreadStateLIZ = this.LIZ.LIZ(conversation);
        }
        if (unreadStateLIZ.LIZJ() != UnreadState.UnreadStyle.Number) {
            return 0L;
        }
        return unreadStateLIZ.LIZLLL();
    }

    @Override // com.bytedance.im.core.client.UnreadCountCalculator
    public final boolean shouldShowNotify(Conversation conversation) {
        Gson gson = C1743770vMy.LIZ;
        if (conversation != null) {
            DmFlavorHelper dmFlavorHelper = C1743770vMy.LIZIZ;
            dmFlavorHelper.getClass();
            if (!conversation.isMute()) {
                long jLongValue = 0;
                long j = dmFlavorHelper.LIZ.getLong("last_dot_read_time", 0L);
                LastMessageProperty lastMessagePropertyLJIIIIZZ = C1743770vMy.LJIIIIZZ(conversation);
                if (lastMessagePropertyLJIIIIZZ != null) {
                    Long create_at = lastMessagePropertyLJIIIIZZ.getCreate_at();
                    if (create_at != null) {
                        jLongValue = create_at.longValue();
                    }
                    long j2 = jLongValue * 1000;
                    if (!lastMessagePropertyLJIIIIZZ.getHasMarkRead() && j2 > j) {
                        return C1712640uYl.LIZIZ(lastMessagePropertyLJIIIIZZ.getKey());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
