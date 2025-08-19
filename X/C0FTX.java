package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTX {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;

    public C0FTX() {
        this(null, null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FTX)) {
            return false;
        }
        C0FTX c0ftx = (C0FTX) obj;
        return Intrinsics.areEqual(this.LIZ, c0ftx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ftx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ftx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ftx.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ftx.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        return iHashCode4 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KmpDuxDialogConfig(adaptNavBarColor=");
        sb.append(this.LIZ);
        sb.append(", removeMinHeight=");
        sb.append(this.LIZIZ);
        sb.append(", maxPanelHeight=");
        sb.append(this.LIZJ);
        sb.append(", autoSwitchDayNight=");
        sb.append(this.LIZLLL);
        sb.append(", useToneBg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FTX(Boolean bool, Boolean bool2, Integer num, Boolean bool3, Boolean bool4, int i) {
        bool = (i & 1) != 0 ? null : bool;
        bool2 = (i & 2) != 0 ? null : bool2;
        num = (i & 4) != 0 ? null : num;
        bool3 = (i & 8) != 0 ? null : bool3;
        bool4 = (i & 16) != 0 ? null : bool4;
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = num;
        this.LIZLLL = bool3;
        this.LJ = bool4;
    }
}
