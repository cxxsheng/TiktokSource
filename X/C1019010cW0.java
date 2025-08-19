package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019010cW0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1019010cW0)) {
            return false;
        }
        C1019010cW0 c1019010cW0 = (C1019010cW0) obj;
        return Intrinsics.areEqual(this.LIZ, c1019010cW0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1019010cW0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1019010cW0.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrandUIData(brandIcon=");
        sb.append(this.LIZ);
        sb.append(", brandName=");
        sb.append(this.LIZIZ);
        sb.append(", activityTag=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1019010cW0() {
        this(null, null, null);
    }

    public C1019010cW0(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
