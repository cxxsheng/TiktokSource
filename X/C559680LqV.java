package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C559680LqV extends AbstractC1857320yK7 {
    public String LIZJ;
    public ConversationCoreInfo LIZLLL;
    public Conversation LJ;
    public long LJFF;
    public Integer LJI;
    public IMUser LJII;

    public final int hashCode() {
        String str = this.LIZJ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupResult(conversationShortId=");
        sb.append(this.LIZJ);
        sb.append(", groupName=");
        ConversationCoreInfo conversationCoreInfo = this.LIZLLL;
        if (conversationCoreInfo != null) {
            name = conversationCoreInfo.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(",lastMsgTs=");
        sb.append(ConversationExtKt.LJJLIIIIJ(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.search.group.GroupResult");
        if (Intrinsics.areEqual(this.LIZJ, ((C559680LqV) obj).LIZJ)) {
            return true;
        }
        return false;
    }
}
