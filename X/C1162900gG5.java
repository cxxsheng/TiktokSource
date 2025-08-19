package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162900gG5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1162900gG5)) {
            return false;
        }
        C1162900gG5 c1162900gG5 = (C1162900gG5) obj;
        return Intrinsics.areEqual(this.LIZ, c1162900gG5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1162900gG5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1162900gG5.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeSearchEvent(key=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", externalGroupId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1162900gG5(String key, String str, String str2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
