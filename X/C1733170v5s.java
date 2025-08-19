package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733170v5s {
    public final Message LIZ;
    public final BaseContent LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1733170v5s)) {
            return false;
        }
        C1733170v5s c1733170v5s = (C1733170v5s) obj;
        return Intrinsics.areEqual(this.LIZ, c1733170v5s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1733170v5s.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        BaseContent baseContent = this.LIZIZ;
        return iHashCode + (baseContent == null ? 0 : baseContent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckContent(message=");
        sb.append(this.LIZ);
        sb.append(", baseContent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1733170v5s(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = baseContent;
    }
}
