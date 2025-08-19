package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710500uVJ {
    public final Conversation LIZ;
    public final String LIZIZ = "GroupChatRoomRootLogic.onSuccess";
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1710500uVJ)) {
            return false;
        }
        C1710500uVJ c1710500uVJ = (C1710500uVJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1710500uVJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1710500uVJ.LIZIZ) && this.LIZJ == c1710500uVJ.LIZJ;
    }

    public final int hashCode() {
        Conversation conversation = this.LIZ;
        return ((((conversation == null ? 0 : conversation.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationAsyncFullLiveWrapper(conversation=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", validTimes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1710500uVJ(int i, Conversation conversation) {
        this.LIZ = conversation;
        this.LIZJ = i;
    }
}
