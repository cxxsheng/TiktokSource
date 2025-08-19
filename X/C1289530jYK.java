package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jYK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289530jYK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("drop_fps")
    public final C1289550jYM LIZIZ;

    @SerializedName("drop_fps_weight")
    public final C1289560jYN LIZJ;

    @SerializedName("scene_config")
    public final C962130b2G LIZLLL;

    @SerializedName("block_threshold_frames")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1289530jYK)) {
            return false;
        }
        C1289530jYK c1289530jYK = (C1289530jYK) obj;
        return this.LIZ == c1289530jYK.LIZ && Intrinsics.areEqual(this.LIZIZ, c1289530jYK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1289530jYK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1289530jYK.LIZLLL) && this.LJ == c1289530jYK.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1289550jYM c1289550jYM = this.LIZIZ;
        int iHashCode = (i + (c1289550jYM == null ? 0 : c1289550jYM.hashCode())) * 31;
        C1289560jYN c1289560jYN = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1289560jYN == null ? 0 : c1289560jYN.hashCode())) * 31;
        C962130b2G c962130b2G = this.LIZLLL;
        return ((iHashCode2 + (c962130b2G != null ? c962130b2G.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FpsDropFrameSettingConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", dropFps=");
        sb.append(this.LIZIZ);
        sb.append(", dropFpsWeight=");
        sb.append(this.LIZJ);
        sb.append(", sceneConfig=");
        sb.append(this.LIZLLL);
        sb.append(", blockThresholdFrames=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final C1289550jYM LIZIZ() {
        return this.LIZIZ;
    }

    public final C1289560jYN LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final C962130b2G LJ() {
        return this.LIZLLL;
    }

    public C1289530jYK() {
        this(true, new C1289550jYM(1, 3, 7, 14), new C1289560jYN(0, 1, 1, 1), new C962130b2G(10, 300000, 5000L, 0.25d), 3);
    }

    public C1289530jYK(boolean z, C1289550jYM c1289550jYM, C1289560jYN c1289560jYN, C962130b2G c962130b2G, int i) {
        this.LIZ = z;
        this.LIZIZ = c1289550jYM;
        this.LIZJ = c1289560jYN;
        this.LIZLLL = c962130b2G;
        this.LJ = i;
    }
}
