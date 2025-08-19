package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299040jnf {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299040jnf)) {
            return false;
        }
        C1299040jnf c1299040jnf = (C1299040jnf) obj;
        return this.LIZ == c1299040jnf.LIZ && Intrinsics.areEqual(this.LIZIZ, c1299040jnf.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiftChatListEvent(height=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1299040jnf(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
