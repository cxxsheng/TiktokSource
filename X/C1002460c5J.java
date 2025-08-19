package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponDevicePerfLevel;
import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002460c5J {
    public static final /* synthetic */ int LJIIL = 0;

    @SerializedName("pythia_level_config")
    public final int LIZ;

    @SerializedName("threshold_high")
    public final float LIZIZ;

    @SerializedName("threshold_medium")
    public final float LIZJ;

    @SerializedName("threshold_wake_net")
    public final int LIZLLL;

    @SerializedName("high_config")
    public final C995630buI LJ;

    @SerializedName("medium_config")
    public final C995630buI LJFF;

    @SerializedName("low_config")
    public final C995630buI LJI;

    @SerializedName("half_screen_shot_enable")
    public final boolean LJII;
    public C995630buI LJIIIIZZ;
    public float LJIIIZ;
    public GrouponDevicePerfLevel LJIIJ;
    public Integer LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1002460c5J)) {
            return false;
        }
        C1002460c5J c1002460c5J = (C1002460c5J) obj;
        return this.LIZ == c1002460c5J.LIZ && Float.compare(this.LIZIZ, c1002460c5J.LIZIZ) == 0 && Float.compare(this.LIZJ, c1002460c5J.LIZJ) == 0 && this.LIZLLL == c1002460c5J.LIZLLL && Intrinsics.areEqual(this.LJ, c1002460c5J.LJ) && Intrinsics.areEqual(this.LJFF, c1002460c5J.LJFF) && Intrinsics.areEqual(this.LJI, c1002460c5J.LJI) && this.LJII == c1002460c5J.LJII;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31;
        C995630buI c995630buI = this.LJ;
        int iHashCode = (iFloatToIntBits + (c995630buI == null ? 0 : c995630buI.hashCode())) * 31;
        C995630buI c995630buI2 = this.LJFF;
        int iHashCode2 = (iHashCode + (c995630buI2 == null ? 0 : c995630buI2.hashCode())) * 31;
        C995630buI c995630buI3 = this.LJI;
        return ((iHashCode2 + (c995630buI3 != null ? c995630buI3.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefineConfig(pythiaLevelConfig=");
        sb.append(this.LIZ);
        sb.append(", thresholdHigh=");
        sb.append(this.LIZIZ);
        sb.append(", thresholdMedium=");
        sb.append(this.LIZJ);
        sb.append(", thresholdWakeNet=");
        sb.append(this.LIZLLL);
        sb.append(", highConfig=");
        sb.append(this.LJ);
        sb.append(", mediumConfig=");
        sb.append(this.LJFF);
        sb.append(", lowConfig=");
        sb.append(this.LJI);
        sb.append(", halfScreenShotEnable=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJII;
    }

    public final C995630buI LIZIZ() {
        return this.LJ;
    }

    public final C995630buI LIZJ() {
        return this.LJI;
    }

    public final C995630buI LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final float LJFF() {
        return this.LIZIZ;
    }

    public final float LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public C1002460c5J() {
        this(PythiaPerfLevel.RECENT.getLevel(), 35.60426f, 20.146318f, 4, null, null, null, false);
    }

    public C1002460c5J(int i, float f, float f2, int i2, C995630buI c995630buI, C995630buI c995630buI2, C995630buI c995630buI3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = i2;
        this.LJ = c995630buI;
        this.LJFF = c995630buI2;
        this.LJI = c995630buI3;
        this.LJII = z;
        this.LJIIIZ = -1.0f;
    }
}
