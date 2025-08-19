package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758690vl2 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758690vl2)) {
            return false;
        }
        C1758690vl2 c1758690vl2 = (C1758690vl2) obj;
        return Intrinsics.areEqual(this.LIZ, c1758690vl2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1758690vl2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1758690vl2.LIZJ);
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
        sb.append("AccessibleDesc(accessibleTitleDesc=");
        sb.append(this.LIZ);
        sb.append(", accessibleCreateTime=");
        sb.append(this.LIZIZ);
        sb.append(", videoAccessibleReadCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758690vl2(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
