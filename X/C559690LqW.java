package X;

import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.LinkedHashSet;

/* renamed from: X.0LqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559690LqW extends C559680LqV {
    public LinkedHashSet<C559700LqX> LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.C559680LqV
    public final String toString() {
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
        sb.append(", searchMembers=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
