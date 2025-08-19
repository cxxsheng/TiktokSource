package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04S2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04S2 implements InterfaceC20880516ga {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04S2)) {
            return false;
        }
        C04S2 c04s2 = (C04S2) obj;
        return Intrinsics.areEqual(this.LIZ, c04s2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04s2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04s2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c04s2.LIZLLL) && Intrinsics.areEqual(this.LJ, c04s2.LJ) && Intrinsics.areEqual(this.LJFF, c04s2.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraTrackDict(toast=");
        sb.append(this.LIZ);
        sb.append(", joinFansClubToast=");
        sb.append(this.LIZIZ);
        sb.append(", fromExpandArea=");
        sb.append(this.LIZJ);
        sb.append(", giftSource=");
        sb.append(this.LIZLLL);
        sb.append(", giftShowFrom=");
        sb.append(this.LJ);
        sb.append(", joinActionFrom=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20880516ga
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20880516ga
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC20880516ga
    public final String LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC20880516ga
    public final String getGiftSource() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20880516ga
    public final String getToast() {
        return this.LIZ;
    }

    public C04S2() {
        this(null, null, null, null, null, null);
    }

    public C04S2(String str, String str2, Integer num, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
