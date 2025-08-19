package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147410fr6 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147410fr6)) {
            return false;
        }
        C1147410fr6 c1147410fr6 = (C1147410fr6) obj;
        return Intrinsics.areEqual(this.LIZ, c1147410fr6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1147410fr6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1147410fr6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1147410fr6.LIZLLL);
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
        sb.append("CommandRequest(schema=");
        sb.append(this.LIZ);
        sb.append(", schemaType=");
        sb.append(this.LIZIZ);
        sb.append(", objectId=");
        sb.append(this.LIZJ);
        sb.append(", extraParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1147410fr6(String str, Integer num, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
