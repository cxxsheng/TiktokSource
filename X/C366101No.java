package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01No, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366101No {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366101No)) {
            return false;
        }
        C366101No c366101No = (C366101No) obj;
        return this.LIZ == c366101No.LIZ && Intrinsics.areEqual(this.LIZIZ, c366101No.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectTabInfo(index=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C366101No() {
        this(-1, null);
    }

    public C366101No(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
