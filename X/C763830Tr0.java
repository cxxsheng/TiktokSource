package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763830Tr0 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final UIEvent<Unit> LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763830Tr0)) {
            return false;
        }
        C763830Tr0 c763830Tr0 = (C763830Tr0) obj;
        return Intrinsics.areEqual(this.LIZ, c763830Tr0.LIZ) && this.LIZIZ == c763830Tr0.LIZIZ && this.LIZJ == c763830Tr0.LIZJ && this.LIZLLL == c763830Tr0.LIZLLL && this.LJ == c763830Tr0.LJ && this.LJFF == c763830Tr0.LJFF && Intrinsics.areEqual(this.LJI, c763830Tr0.LJI) && this.LJII == c763830Tr0.LJII && this.LJIIIIZZ == c763830Tr0.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        UIEvent<Unit> uIEvent = this.LJI;
        return ((((iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniMomentStyleBottomBarStates(name=");
        sb.append(this.LIZ);
        sb.append(", shouldHideNextStep=");
        sb.append(this.LIZIZ);
        sb.append(", shouldHideQuickPublish=");
        sb.append(this.LIZJ);
        sb.append(", shouldShowImageGroupProgressBar=");
        sb.append(this.LIZLLL);
        sb.append(", shouldShowBottomEffect=");
        sb.append(this.LJ);
        sb.append(", shouldShowBottomSaveLocal=");
        sb.append(this.LJFF);
        sb.append(", shouldRefreshBottomPermissionEvent=");
        sb.append(this.LJI);
        sb.append(", setBottomMargin=");
        sb.append(this.LJII);
        sb.append(", slideSlipStickerViewShowed=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C763830Tr0(String name, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, UIEvent<Unit> uIEvent, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = uIEvent;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
    }

    public static C763830Tr0 LIZ(C763830Tr0 c763830Tr0, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, UIEvent uIEvent, boolean z6, boolean z7, int i) {
        String name;
        boolean z8 = z7;
        boolean z9 = z6;
        UIEvent uIEvent2 = uIEvent;
        boolean z10 = z5;
        boolean z11 = z4;
        boolean z12 = z3;
        boolean z13 = z2;
        boolean z14 = z;
        if ((i & 1) != 0) {
            name = c763830Tr0.LIZ;
        } else {
            name = null;
        }
        if ((i & 2) != 0) {
            z14 = c763830Tr0.LIZIZ;
        }
        if ((i & 4) != 0) {
            z13 = c763830Tr0.LIZJ;
        }
        if ((i & 8) != 0) {
            z12 = c763830Tr0.LIZLLL;
        }
        if ((i & 16) != 0) {
            z11 = c763830Tr0.LJ;
        }
        if ((i & 32) != 0) {
            z10 = c763830Tr0.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent2 = c763830Tr0.LJI;
        }
        if ((i & 128) != 0) {
            z9 = c763830Tr0.LJII;
        }
        if ((i & 256) != 0) {
            z8 = c763830Tr0.LJIIIIZZ;
        }
        c763830Tr0.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new C763830Tr0(name, z14, z13, z12, z11, z10, uIEvent2, z9, z8);
    }
}
