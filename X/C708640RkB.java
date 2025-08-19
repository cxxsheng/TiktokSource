package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708640RkB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C708640RkB)) {
            return false;
        }
        C708640RkB c708640RkB = (C708640RkB) obj;
        return Intrinsics.areEqual(this.LIZ, c708640RkB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c708640RkB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c708640RkB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c708640RkB.LIZLLL);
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
        sb.append("CommonAutoMusicMobParams(contentType=");
        sb.append(this.LIZ);
        sb.append(", contentSource=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C708640RkB(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
