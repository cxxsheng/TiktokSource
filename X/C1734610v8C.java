package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734610v8C {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734610v8C)) {
            return false;
        }
        C1734610v8C c1734610v8C = (C1734610v8C) obj;
        return Intrinsics.areEqual(this.LIZ, c1734610v8C.LIZ) && this.LIZIZ == c1734610v8C.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1734610v8C.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImOpenEmojiPanelEvent(conversationShortId=");
        sb.append(this.LIZ);
        sb.append(", targetType=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1734610v8C(String conversationShortId, int i) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        this.LIZ = conversationShortId;
        this.LIZIZ = i;
        this.LIZJ = "click_emoji_detail";
    }
}
