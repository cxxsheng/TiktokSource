package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810310x6I {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1810310x6I)) {
            return false;
        }
        C1810310x6I c1810310x6I = (C1810310x6I) obj;
        return Intrinsics.areEqual(this.LIZ, c1810310x6I.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1810310x6I.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1810310x6I.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1810310x6I.LIZLLL) && Intrinsics.areEqual(this.LJ, c1810310x6I.LJ) && Intrinsics.areEqual(this.LJFF, c1810310x6I.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomGameItem(appId=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", desc=");
        sb.append(this.LIZLLL);
        sb.append(", shareImg=");
        sb.append(this.LJ);
        sb.append(", isNew=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1810310x6I(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = bool;
    }
}
