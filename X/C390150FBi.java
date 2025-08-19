package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390150FBi {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390150FBi)) {
            return false;
        }
        C390150FBi c390150FBi = (C390150FBi) obj;
        return Intrinsics.areEqual(this.LIZ, c390150FBi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390150FBi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c390150FBi.LIZJ) && this.LIZLLL == c390150FBi.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubcategorySubscribeInfo(subcategoryId=");
        sb.append(this.LIZ);
        sb.append(", subcategoryName=");
        sb.append(this.LIZIZ);
        sb.append(", subChannel=");
        sb.append(this.LIZJ);
        sb.append(", subStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390150FBi() {
        this(null, null, null, 0);
    }

    public C390150FBi(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
