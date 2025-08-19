package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898200zO3 {
    public final C1125400fHb LIZ;
    public final UIEvent<C408750Fte> LIZIZ;
    public final Float LIZJ;
    public final boolean LIZLLL;
    public final C961470b1C LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898200zO3)) {
            return false;
        }
        C1898200zO3 c1898200zO3 = (C1898200zO3) obj;
        return Intrinsics.areEqual(this.LIZ, c1898200zO3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1898200zO3.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1898200zO3.LIZJ) && this.LIZLLL == c1898200zO3.LIZLLL && Intrinsics.areEqual(this.LJ, c1898200zO3.LJ) && this.LJFF == c1898200zO3.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        UIEvent<C408750Fte> uIEvent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        Float f = this.LIZJ;
        return ((((((iHashCode2 + (f != null ? f.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterPlayerStates(surfaceInfo=");
        sb.append(this.LIZ);
        sb.append(", scale=");
        sb.append(this.LIZIZ);
        sb.append(", transitionY=");
        sb.append(this.LIZJ);
        sb.append(", pause=");
        sb.append(this.LIZLLL);
        sb.append(", playInfo=");
        sb.append(this.LJ);
        sb.append(", isLandscape=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1898200zO3(C1125400fHb surfaceInfo, UIEvent<C408750Fte> uIEvent, Float f, boolean z, C961470b1C playInfo, boolean z2) {
        Intrinsics.checkNotNullParameter(surfaceInfo, "surfaceInfo");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        this.LIZ = surfaceInfo;
        this.LIZIZ = uIEvent;
        this.LIZJ = f;
        this.LIZLLL = z;
        this.LJ = playInfo;
        this.LJFF = z2;
    }

    public static C1898200zO3 LIZ(C1898200zO3 c1898200zO3, UIEvent uIEvent, Float f, boolean z, C961470b1C c961470b1C, int i) {
        C1125400fHb surfaceInfo;
        boolean z2;
        C961470b1C playInfo = c961470b1C;
        boolean z3 = z;
        Float f2 = f;
        UIEvent uIEvent2 = uIEvent;
        if ((i & 1) != 0) {
            surfaceInfo = c1898200zO3.LIZ;
        } else {
            surfaceInfo = null;
        }
        if ((i & 2) != 0) {
            uIEvent2 = c1898200zO3.LIZIZ;
        }
        if ((i & 4) != 0) {
            f2 = c1898200zO3.LIZJ;
        }
        if ((i & 8) != 0) {
            z3 = c1898200zO3.LIZLLL;
        }
        if ((i & 16) != 0) {
            playInfo = c1898200zO3.LJ;
        }
        if ((i & 32) != 0) {
            z2 = c1898200zO3.LJFF;
        } else {
            z2 = false;
        }
        c1898200zO3.getClass();
        Intrinsics.checkNotNullParameter(surfaceInfo, "surfaceInfo");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        return new C1898200zO3(surfaceInfo, uIEvent2, f2, z3, playInfo, z2);
    }
}
