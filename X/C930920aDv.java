package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930920aDv {
    public String LIZ = null;
    public String LIZIZ = null;
    public String LIZJ = null;
    public String LIZLLL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C930920aDv)) {
            return false;
        }
        C930920aDv c930920aDv = (C930920aDv) obj;
        return Intrinsics.areEqual(this.LIZ, c930920aDv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c930920aDv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c930920aDv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c930920aDv.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHighlightData(hashTagName=");
        sb.append(this.LIZ);
        sb.append(", hashTagId=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(", highlightId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
