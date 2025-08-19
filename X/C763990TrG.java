package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763990TrG {
    public final boolean LIZ;
    public final UIEvent<String> LIZIZ;
    public final UIEvent<UrlModel> LIZJ;
    public final UIEvent<Boolean> LIZLLL;
    public final boolean LJ;
    public final UIEvent<String> LJFF;
    public final UIEvent<Boolean> LJI;
    public final UIEvent<Boolean> LJII;
    public final UIEvent<Boolean> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763990TrG)) {
            return false;
        }
        C763990TrG c763990TrG = (C763990TrG) obj;
        return this.LIZ == c763990TrG.LIZ && Intrinsics.areEqual(this.LIZIZ, c763990TrG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c763990TrG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c763990TrG.LIZLLL) && this.LJ == c763990TrG.LJ && Intrinsics.areEqual(this.LJFF, c763990TrG.LJFF) && Intrinsics.areEqual(this.LJI, c763990TrG.LJI) && Intrinsics.areEqual(this.LJII, c763990TrG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c763990TrG.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        UIEvent<String> uIEvent = this.LIZIZ;
        int iHashCode = (i + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<UrlModel> uIEvent2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Boolean> uIEvent3 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        UIEvent<String> uIEvent4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<Boolean> uIEvent5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (uIEvent5 == null ? 0 : uIEvent5.hashCode())) * 31;
        UIEvent<Boolean> uIEvent6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (uIEvent6 == null ? 0 : uIEvent6.hashCode())) * 31;
        UIEvent<Boolean> uIEvent7 = this.LJIIIIZZ;
        return iHashCode6 + (uIEvent7 != null ? uIEvent7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCoverStates(isBigCover=");
        sb.append(this.LIZ);
        sb.append(", coverPath=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrlModel=");
        sb.append(this.LIZJ);
        sb.append(", edited=");
        sb.append(this.LIZLLL);
        sb.append(", enableEdited=");
        sb.append(this.LJ);
        sb.append(", recommendCoverPath=");
        sb.append(this.LJFF);
        sb.append(", showLoading=");
        sb.append(this.LJI);
        sb.append(", isLandScapeCover=");
        sb.append(this.LJII);
        sb.append(", expandOrReduceContainer=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C763990TrG(boolean z, boolean z2) {
        this(z, null, null, null, z2, null, null, null, null);
    }

    public static C763990TrG LIZ(C763990TrG c763990TrG, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, int i) {
        boolean z;
        UIEvent<String> uIEvent6;
        UIEvent uIEvent7 = uIEvent5;
        UIEvent uIEvent8 = uIEvent3;
        UIEvent uIEvent9 = uIEvent4;
        UIEvent uIEvent10 = uIEvent2;
        UIEvent uIEvent11 = uIEvent;
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = c763990TrG.LIZ;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            uIEvent11 = c763990TrG.LIZIZ;
        }
        if ((i & 4) != 0) {
            uIEvent10 = c763990TrG.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent8 = c763990TrG.LIZLLL;
        }
        if ((i & 16) != 0) {
            z2 = c763990TrG.LJ;
        }
        UIEvent<Boolean> uIEvent12 = null;
        if ((i & 32) != 0) {
            uIEvent6 = c763990TrG.LJFF;
        } else {
            uIEvent6 = null;
        }
        if ((i & 64) != 0) {
            uIEvent12 = c763990TrG.LJI;
        }
        if ((i & 128) != 0) {
            uIEvent9 = c763990TrG.LJII;
        }
        if ((i & 256) != 0) {
            uIEvent7 = c763990TrG.LJIIIIZZ;
        }
        c763990TrG.getClass();
        return new C763990TrG(z, uIEvent11, uIEvent10, uIEvent8, z2, uIEvent6, uIEvent12, uIEvent9, uIEvent7);
    }

    public C763990TrG(boolean z, UIEvent<String> uIEvent, UIEvent<UrlModel> uIEvent2, UIEvent<Boolean> uIEvent3, boolean z2, UIEvent<String> uIEvent4, UIEvent<Boolean> uIEvent5, UIEvent<Boolean> uIEvent6, UIEvent<Boolean> uIEvent7) {
        this.LIZ = z;
        this.LIZIZ = uIEvent;
        this.LIZJ = uIEvent2;
        this.LIZLLL = uIEvent3;
        this.LJ = z2;
        this.LJFF = uIEvent4;
        this.LJI = uIEvent5;
        this.LJII = uIEvent6;
        this.LJIIIIZZ = uIEvent7;
    }
}
