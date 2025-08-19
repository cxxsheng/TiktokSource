package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504840JkF {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504840JkF)) {
            return false;
        }
        C504840JkF c504840JkF = (C504840JkF) obj;
        return this.LIZ == c504840JkF.LIZ && Intrinsics.areEqual(this.LIZIZ, c504840JkF.LIZIZ) && this.LIZJ == c504840JkF.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeSubscriptionChangeEvent(type=");
        sb.append(this.LIZ);
        sb.append(", subType=");
        sb.append(this.LIZIZ);
        sb.append(", unsubscribe=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C504840JkF(int i, String str, int i2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
    }
}
