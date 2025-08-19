package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02M7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02M7 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02M7)) {
            return false;
        }
        C02M7 c02m7 = (C02M7) obj;
        return Intrinsics.areEqual(this.LIZ, c02m7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02m7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTagsVO(desc=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02M7() {
        this(null, null);
    }

    public C02M7(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
