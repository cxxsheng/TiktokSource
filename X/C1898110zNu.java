package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898110zNu {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final UIEvent<Pair<Integer, C1897960zNf>> LIZLLL;
    public final UIEvent<Pair<Integer, C1897960zNf>> LJ;
    public final UIEvent<Pair<Integer, C1897960zNf>> LJFF;
    public final UIEvent<Pair<Integer, C1897960zNf>> LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898110zNu)) {
            return false;
        }
        C1898110zNu c1898110zNu = (C1898110zNu) obj;
        return this.LIZ == c1898110zNu.LIZ && Intrinsics.areEqual(this.LIZIZ, c1898110zNu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1898110zNu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1898110zNu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1898110zNu.LJ) && Intrinsics.areEqual(this.LJFF, c1898110zNu.LJFF) && Intrinsics.areEqual(this.LJI, c1898110zNu.LJI) && Intrinsics.areEqual(this.LJII, c1898110zNu.LJII);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        UIEvent<Pair<Integer, C1897960zNf>> uIEvent = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Pair<Integer, C1897960zNf>> uIEvent2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Pair<Integer, C1897960zNf>> uIEvent3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<Pair<Integer, C1897960zNf>> uIEvent4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterListStates(show=");
        sb.append(this.LIZ);
        sb.append(", addDetailBtnText=");
        sb.append(this.LIZIZ);
        sb.append(", detailBtnState=");
        sb.append(this.LIZJ);
        sb.append(", add=");
        sb.append(this.LIZLLL);
        sb.append(", delete=");
        sb.append(this.LJ);
        sb.append(", change=");
        sb.append(this.LJFF);
        sb.append(", select=");
        sb.append(this.LJI);
        sb.append(", abstract=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1898110zNu(boolean z, String str, Integer num, UIEvent<Pair<Integer, C1897960zNf>> uIEvent, UIEvent<Pair<Integer, C1897960zNf>> uIEvent2, UIEvent<Pair<Integer, C1897960zNf>> uIEvent3, UIEvent<Pair<Integer, C1897960zNf>> uIEvent4, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = uIEvent;
        this.LJ = uIEvent2;
        this.LJFF = uIEvent3;
        this.LJI = uIEvent4;
        this.LJII = str2;
    }

    public static C1898110zNu LIZ(C1898110zNu c1898110zNu, boolean z, String str, Integer num, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, String str2, int i) {
        String str3 = str2;
        UIEvent uIEvent5 = uIEvent4;
        UIEvent uIEvent6 = uIEvent3;
        UIEvent uIEvent7 = uIEvent2;
        UIEvent uIEvent8 = uIEvent;
        Integer num2 = num;
        String str4 = str;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = c1898110zNu.LIZ;
        }
        if ((i & 2) != 0) {
            str4 = c1898110zNu.LIZIZ;
        }
        if ((i & 4) != 0) {
            num2 = c1898110zNu.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent8 = c1898110zNu.LIZLLL;
        }
        if ((i & 16) != 0) {
            uIEvent7 = c1898110zNu.LJ;
        }
        if ((i & 32) != 0) {
            uIEvent6 = c1898110zNu.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent5 = c1898110zNu.LJI;
        }
        if ((i & 128) != 0) {
            str3 = c1898110zNu.LJII;
        }
        c1898110zNu.getClass();
        return new C1898110zNu(z2, str4, num2, uIEvent8, uIEvent7, uIEvent6, uIEvent5, str3);
    }
}
