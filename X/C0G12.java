package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G12, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G12 {
    public final String LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G12)) {
            return false;
        }
        C0G12 c0g12 = (C0G12) obj;
        return Intrinsics.areEqual(this.LIZ, c0g12.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g12.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendWordsModel(name=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G12() {
        this(null, null);
    }

    public C0G12(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
