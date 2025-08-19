package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398900Fdl {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockRebuildCondition(role=");
        sb.append(this.LIZIZ);
        sb.append(", groupType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C398900Fdl(Conversation conversation, String str) {
        int role;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ = str;
        Member member = conversation.getMember();
        if (member != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        this.LIZIZ = role;
        this.LIZJ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
    }
}
