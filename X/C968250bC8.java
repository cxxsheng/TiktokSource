package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968250bC8 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C968250bC8() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968250bC8)) {
            return false;
        }
        C968250bC8 c968250bC8 = (C968250bC8) obj;
        return Intrinsics.areEqual(this.LIZ, c968250bC8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968250bC8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968250bC8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968250bC8.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchMultiIntentionQuery(gid=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", query=");
        sb.append(this.LIZJ);
        sb.append(", sourceType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968250bC8(String str, String str2, String str3, int i) {
        Integer num;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            num = 0;
        } else {
            num = null;
        }
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
