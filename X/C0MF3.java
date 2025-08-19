package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MF3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MF3 {
    public final int LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MF3)) {
            return false;
        }
        C0MF3 c0mf3 = (C0MF3) obj;
        return this.LIZ == c0mf3.LIZ && Intrinsics.areEqual(this.LIZIZ, c0mf3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mf3.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        return ((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationResultType(msgType=");
        sb.append(this.LIZ);
        sb.append(", aweType=");
        sb.append(this.LIZIZ);
        sb.append(", hint=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MF3(int i, Integer num, String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = hint;
    }
}
