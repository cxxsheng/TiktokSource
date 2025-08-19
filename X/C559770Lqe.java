package X;

import androidx.core.util.Pair;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559770Lqe {
    public final Conversation LIZ;
    public final LinkedHashSet<Pair<IMUser, Integer>> LIZIZ;
    public final List<String> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAggreUserResult(conversation=");
        sb.append(this.LIZ);
        sb.append(", userSet=");
        sb.append(this.LIZIZ);
        sb.append(", useKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        Conversation conversation = this.LIZ;
        if (conversation != null) {
            return Long.valueOf(conversation.getConversationShortId()).hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        Long lValueOf;
        if (this == obj) {
            return true;
        }
        Long lValueOf2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C559770Lqe.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper.GroupAggreUserResult");
        C559770Lqe c559770Lqe = (C559770Lqe) obj;
        Conversation conversation = this.LIZ;
        if (conversation != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            lValueOf = null;
        }
        Conversation conversation2 = c559770Lqe.LIZ;
        if (conversation2 != null) {
            lValueOf2 = Long.valueOf(conversation2.getConversationShortId());
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return true;
        }
        return false;
    }

    public C559770Lqe(Conversation conversation, LinkedHashSet<Pair<IMUser, Integer>> userSet, List<String> useKey) {
        Intrinsics.checkNotNullParameter(userSet, "userSet");
        Intrinsics.checkNotNullParameter(useKey, "useKey");
        this.LIZ = conversation;
        this.LIZIZ = userSet;
        this.LIZJ = useKey;
    }
}
