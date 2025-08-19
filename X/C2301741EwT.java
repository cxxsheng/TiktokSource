package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301741EwT {
    public final C1883080yzf LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final UIEvent<Boolean> LJI;
    public final C2301731EwS LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301741EwT)) {
            return false;
        }
        C2301741EwT c2301741EwT = (C2301741EwT) obj;
        return Intrinsics.areEqual(this.LIZ, c2301741EwT.LIZ) && Float.compare(this.LIZIZ, c2301741EwT.LIZIZ) == 0 && this.LIZJ == c2301741EwT.LIZJ && this.LIZLLL == c2301741EwT.LIZLLL && Intrinsics.areEqual(this.LJ, c2301741EwT.LJ) && this.LJFF == c2301741EwT.LJFF && Intrinsics.areEqual(this.LJI, c2301741EwT.LJI) && Intrinsics.areEqual(this.LJII, c2301741EwT.LJII);
    }

    public final int hashCode() {
        C1883080yzf c1883080yzf = this.LIZ;
        int iHashCode = (((((((((((c1883080yzf == null ? 0 : c1883080yzf.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        UIEvent<Boolean> uIEvent = this.LJI;
        return ((iHashCode + (uIEvent != null ? uIEvent.hashCode() : 0)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPreviewStates(videoInfo=");
        sb.append(this.LIZ);
        sb.append(", videoRatio=");
        sb.append(this.LIZIZ);
        sb.append(", surfaceReady=");
        sb.append(this.LIZJ);
        sb.append(", firsFrame=");
        sb.append(this.LIZLLL);
        sb.append(", curSysTime=");
        sb.append(this.LJ);
        sb.append(", progress=");
        sb.append(this.LJFF);
        sb.append(", pause=");
        sb.append(this.LJI);
        sb.append(", user=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C2301741EwT LIZ(C2301741EwT c2301741EwT, C1883080yzf c1883080yzf, boolean z, boolean z2, int i, UIEvent uIEvent, int i2) {
        float f;
        String curSysTime;
        UIEvent uIEvent2 = uIEvent;
        int i3 = i;
        boolean z3 = z2;
        boolean z4 = z;
        C1883080yzf c1883080yzf2 = c1883080yzf;
        if ((i2 & 1) != 0) {
            c1883080yzf2 = c2301741EwT.LIZ;
        }
        if ((i2 & 2) != 0) {
            f = c2301741EwT.LIZIZ;
        } else {
            f = 0.0f;
        }
        if ((i2 & 4) != 0) {
            z4 = c2301741EwT.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z3 = c2301741EwT.LIZLLL;
        }
        C2301731EwS user = null;
        if ((i2 & 16) != 0) {
            curSysTime = c2301741EwT.LJ;
        } else {
            curSysTime = null;
        }
        if ((i2 & 32) != 0) {
            i3 = c2301741EwT.LJFF;
        }
        if ((i2 & 64) != 0) {
            uIEvent2 = c2301741EwT.LJI;
        }
        if ((i2 & 128) != 0) {
            user = c2301741EwT.LJII;
        }
        c2301741EwT.getClass();
        Intrinsics.checkNotNullParameter(curSysTime, "curSysTime");
        Intrinsics.checkNotNullParameter(user, "user");
        return new C2301741EwT(c1883080yzf2, f, z4, z3, curSysTime, i3, uIEvent2, user);
    }

    public C2301741EwT(C1883080yzf c1883080yzf, float f, boolean z, boolean z2, String curSysTime, int i, UIEvent<Boolean> uIEvent, C2301731EwS user) {
        Intrinsics.checkNotNullParameter(curSysTime, "curSysTime");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = c1883080yzf;
        this.LIZIZ = f;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = curSysTime;
        this.LJFF = i;
        this.LJI = uIEvent;
        this.LJII = user;
    }
}
