package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC572210MPo {
    public boolean LIZ;

    public abstract String LIZ();

    public abstract void LIZIZ(Conversation conversation);

    public abstract Boolean LIZLLL(SystemContent.Key key, FragmentActivity fragmentActivity);

    public abstract void LJ(SystemContent.Key key, FragmentActivity fragmentActivity);

    public void LIZJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ = true;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
        String conversationId = conversation.getConversationId();
        String tag = LIZ();
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (conversationId != null) {
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IM_GROUP_FIRST_IN_PREFIX");
            sb.append(conversationId);
            sb.append('_');
            sb.append(tag);
            keva.storeBoolean(StringBuilderCache.release(sb), true);
        }
    }

    public boolean LJFF(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.LIZ) {
            return false;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
        String conversationId = conversation.getConversationId();
        String tag = LIZ();
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (conversationId == null) {
            return false;
        }
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_GROUP_FIRST_IN_PREFIX");
        sb.append(conversationId);
        sb.append('_');
        sb.append(tag);
        if (!(!keva.getBoolean(StringBuilderCache.release(sb), false))) {
            return false;
        }
        return true;
    }
}
