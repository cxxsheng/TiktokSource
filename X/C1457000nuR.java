package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457000nuR {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("landscape_default")
    public final int LIZIZ;

    @SerializedName("guide_delay")
    public final long LIZJ;

    @SerializedName("duration_configs")
    public final List<C1457030nuU> LIZLLL;

    @SerializedName("background_opacity")
    public final C1457010nuS LJ;

    @SerializedName("full_panel_size")
    public final C959320axj LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1457000nuR)) {
            return false;
        }
        C1457000nuR c1457000nuR = (C1457000nuR) obj;
        return this.LIZ == c1457000nuR.LIZ && this.LIZIZ == c1457000nuR.LIZIZ && this.LIZJ == c1457000nuR.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1457000nuR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1457000nuR.LJ) && Intrinsics.areEqual(this.LJFF, c1457000nuR.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int iHashCode = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        C1457010nuS c1457010nuS = this.LJ;
        int iHashCode2 = (iHashCode + (c1457010nuS == null ? 0 : c1457010nuS.hashCode())) * 31;
        C959320axj c959320axj = this.LJFF;
        return iHashCode2 + (c959320axj != null ? c959320axj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStyle(type=");
        sb.append(this.LIZ);
        sb.append(", landscapeDefault=");
        sb.append(this.LIZIZ);
        sb.append(", guideDelay=");
        sb.append(this.LIZJ);
        sb.append(", durationConfig=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundOpacityConfig=");
        sb.append(this.LJ);
        sb.append(", fullPanelSize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1457010nuS LIZ() {
        return this.LJ;
    }

    public final List<C1457030nuU> LIZIZ() {
        return this.LIZLLL;
    }

    public final C959320axj LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C1457000nuR() {
        this(3, 0, 0L, new ArrayList(), new C1457010nuS(50, 30, 80), new C959320axj(228, BalanceExecutionNormalLow.ID));
    }

    public C1457000nuR(int i, int i2, long j, List<C1457030nuU> durationConfig, C1457010nuS c1457010nuS, C959320axj c959320axj) {
        Intrinsics.checkNotNullParameter(durationConfig, "durationConfig");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = durationConfig;
        this.LJ = c1457010nuS;
        this.LJFF = c959320axj;
    }
}
