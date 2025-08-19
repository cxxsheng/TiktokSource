package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVI, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVI {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final Conversation LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LVI)) {
            return false;
        }
        C0LVI c0lvi = (C0LVI) obj;
        return Intrinsics.areEqual(this.LIZ, c0lvi.LIZ) && this.LIZIZ == c0lvi.LIZIZ && this.LIZJ == c0lvi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0lvi.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Conversation conversation = this.LIZLLL;
        return iHashCode + (conversation == null ? 0 : conversation.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryUIChatThemeParams(themeExtKey=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", useCache=");
        sb.append(this.LIZJ);
        sb.append(", conv=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LVI(String themeExtKey, int i, boolean z, Conversation conversation) {
        Intrinsics.checkNotNullParameter(themeExtKey, "themeExtKey");
        this.LIZ = themeExtKey;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = conversation;
    }
}
