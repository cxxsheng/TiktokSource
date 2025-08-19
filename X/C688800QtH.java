package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688800QtH {
    public final CameraShootMode LIZ;
    public final CameraShootMode LIZIZ;
    public final Float LIZJ;
    public final int LIZLLL;
    public final CameraShootMode LJ;
    public final AVMusic LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C688800QtH)) {
            return false;
        }
        C688800QtH c688800QtH = (C688800QtH) obj;
        return this.LIZ == c688800QtH.LIZ && this.LIZIZ == c688800QtH.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c688800QtH.LIZJ) && this.LIZLLL == c688800QtH.LIZLLL && this.LJ == c688800QtH.LJ && Intrinsics.areEqual(this.LJFF, c688800QtH.LJFF) && Intrinsics.areEqual(this.LJI, c688800QtH.LJI);
    }

    public final int hashCode() {
        CameraShootMode cameraShootMode = this.LIZ;
        int iHashCode = (cameraShootMode == null ? 0 : cameraShootMode.hashCode()) * 31;
        CameraShootMode cameraShootMode2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (cameraShootMode2 == null ? 0 : cameraShootMode2.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (f == null ? 0 : f.hashCode())) * 31) + this.LIZLLL) * 31;
        CameraShootMode cameraShootMode3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (cameraShootMode3 == null ? 0 : cameraShootMode3.hashCode())) * 31;
        AVMusic aVMusic = this.LJFF;
        int iHashCode5 = (iHashCode4 + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31;
        Boolean bool = this.LJI;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchExtra(toCameraMode=");
        sb.append(this.LIZ);
        sb.append(", fromCameraMode=");
        sb.append(this.LIZIZ);
        sb.append(", currentZoom=");
        sb.append(this.LIZJ);
        sb.append(", changeType=");
        sb.append(this.LIZLLL);
        sb.append(", fromParentCameraMode=");
        sb.append(this.LJ);
        sb.append(", avMusic=");
        sb.append(this.LJFF);
        sb.append(", fromLivephotoState=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C688800QtH() {
        this(null, null, null, 0, null, null, null);
    }

    public C688800QtH(CameraShootMode cameraShootMode, CameraShootMode cameraShootMode2, Float f, int i, CameraShootMode cameraShootMode3, AVMusic aVMusic, Boolean bool) {
        this.LIZ = cameraShootMode;
        this.LIZIZ = cameraShootMode2;
        this.LIZJ = f;
        this.LIZLLL = i;
        this.LJ = cameraShootMode3;
        this.LJFF = aVMusic;
        this.LJI = bool;
    }
}
