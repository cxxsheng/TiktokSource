package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846440X2h {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C846440X2h)) {
            return false;
        }
        C846440X2h c846440X2h = (C846440X2h) obj;
        return Intrinsics.areEqual(this.LIZ, c846440X2h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c846440X2h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c846440X2h.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEmojiResData(key=");
        sb.append(this.LIZ);
        sb.append(", resInLight=");
        sb.append(this.LIZIZ);
        sb.append(", resInDark=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C846440X2h(String key, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
