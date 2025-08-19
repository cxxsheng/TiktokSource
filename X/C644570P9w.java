package X;

import O.O;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644570P9w {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public byte[] LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;

    public C644570P9w() {
        this(0);
    }

    public final String toString() {
        return O.C("XplayRTCEngineConfig(rtcExtInfo=", this.LIZ, ", appId=", this.LIZIZ, ", vendor=", Integer.valueOf(this.LIZJ), ", vendorName=", this.LIZLLL, ", appSignature=", Arrays.toString(this.LJ), ", channelId=", this.LJFF, ", token=", this.LJI, ", userId=", this.LJII, ", interactId=", this.LJIIIIZZ, ", interactIdMode=", Integer.valueOf(this.LJIIIZ), ", businessId=", this.LJIIJ, ')');
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        byte[] bArr = this.LJ;
        if (bArr != null) {
            iHashCode = Arrays.hashCode(bArr);
        } else {
            iHashCode = 0;
        }
        return ((((((((((((iHashCode2 + iHashCode) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode();
    }

    public C644570P9w(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = 0;
        this.LIZLLL = "";
        this.LJ = null;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = 0;
        this.LJIIJ = "";
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C644570P9w.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.api.xplay.XplayRTCEngineConfig");
        C644570P9w c644570P9w = (C644570P9w) obj;
        if (!Intrinsics.areEqual(this.LIZ, c644570P9w.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c644570P9w.LIZIZ) || this.LIZJ != c644570P9w.LIZJ || !Intrinsics.areEqual(this.LIZLLL, c644570P9w.LIZLLL)) {
            return false;
        }
        byte[] bArr = this.LJ;
        if (bArr != null) {
            byte[] bArr2 = c644570P9w.LJ;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (c644570P9w.LJ != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LJFF, c644570P9w.LJFF) && Intrinsics.areEqual(this.LJI, c644570P9w.LJI) && Intrinsics.areEqual(this.LJII, c644570P9w.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c644570P9w.LJIIIIZZ) && this.LJIIIZ == c644570P9w.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c644570P9w.LJIIJ)) {
            return true;
        }
        return false;
    }
}
