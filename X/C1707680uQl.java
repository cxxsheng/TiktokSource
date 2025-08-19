package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707680uQl {
    public final InterruptSource LIZ;
    public final Message LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707680uQl)) {
            return false;
        }
        C1707680uQl c1707680uQl = (C1707680uQl) obj;
        return this.LIZ == c1707680uQl.LIZ && Intrinsics.areEqual(this.LIZIZ, c1707680uQl.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Message message = this.LIZIZ;
        return iHashCode + (message == null ? 0 : message.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterruptDHAudioStreamEvent(source=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1707680uQl(InterruptSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = null;
    }
}
