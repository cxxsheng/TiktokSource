package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706580uOz {
    public final SessionInfo LIZ;
    public final List<Message> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1706580uOz)) {
            return false;
        }
        C1706580uOz c1706580uOz = (C1706580uOz) obj;
        return Intrinsics.areEqual(this.LIZ, c1706580uOz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1706580uOz.LIZIZ);
    }

    public final int hashCode() {
        SessionInfo sessionInfo = this.LIZ;
        return ((sessionInfo == null ? 0 : sessionInfo.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiChoiceDeleteItemClick(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(", messageList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1706580uOz(SessionInfo sessionInfo, List<Message> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        this.LIZ = sessionInfo;
        this.LIZIZ = messageList;
    }
}
