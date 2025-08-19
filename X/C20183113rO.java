package X;

import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20183113rO {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final IPlayerManager LJIIIIZZ;
    public final AVScene LJIIIZ;

    public C20183113rO() {
        this(false, false, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20183113rO)) {
            return false;
        }
        C20183113rO c20183113rO = (C20183113rO) obj;
        return this.LIZ == c20183113rO.LIZ && this.LIZIZ == c20183113rO.LIZIZ && this.LIZJ == c20183113rO.LIZJ && this.LIZLLL == c20183113rO.LIZLLL && Intrinsics.areEqual(this.LJ, c20183113rO.LJ) && this.LJFF == c20183113rO.LJFF && this.LJI == c20183113rO.LJI && Intrinsics.areEqual(this.LJII, c20183113rO.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20183113rO.LJIIIIZZ) && this.LJIIIZ == c20183113rO.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        IPlayerManager iPlayerManager = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (iPlayerManager == null ? 0 : iPlayerManager.hashCode())) * 31;
        AVScene aVScene = this.LJIIIZ;
        return iHashCode2 + (aVScene != null ? aVScene.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayConfig(globalPlayer=");
        sb.append(this.LIZ);
        sb.append(", mute=");
        sb.append(this.LIZIZ);
        sb.append(", repeat=");
        sb.append(this.LIZJ);
        sb.append(", autoPlay=");
        sb.append(this.LIZLLL);
        sb.append(", objectFit=");
        sb.append(this.LJ);
        sb.append(", rate=");
        sb.append(this.LJFF);
        sb.append(", initTime=");
        sb.append(this.LJI);
        sb.append(", switchStrategy=");
        sb.append(this.LJII);
        sb.append(", sharePlayer=");
        sb.append(this.LJIIIIZZ);
        sb.append(", avScene=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20183113rO(boolean z, boolean z2, String objectFit, String switchStrategy, int i) {
        boolean z3;
        boolean z4;
        int i2;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        z2 = (i & 8) != 0 ? true : z2;
        objectFit = (i & 16) != 0 ? "fill" : objectFit;
        if ((i & 32) != 0) {
            i2 = 166;
        } else {
            i2 = 0;
        }
        switchStrategy = (i & 128) != 0 ? "none" : switchStrategy;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        Intrinsics.checkNotNullParameter(switchStrategy, "switchStrategy");
        this.LIZ = z3;
        this.LIZIZ = z;
        this.LIZJ = z4;
        this.LIZLLL = z2;
        this.LJ = objectFit;
        this.LJFF = i2;
        this.LJI = 0;
        this.LJII = switchStrategy;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
