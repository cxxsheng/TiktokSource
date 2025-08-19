package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458740nxF {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("priority")
    public final int LIZIZ;

    @SerializedName("rom")
    public final String LIZJ;

    @SerializedName("rom_version")
    public final String LIZLLL;

    @SerializedName("build_version")
    public final int LJ;

    @SerializedName("display_name")
    public final String LJFF;

    @SerializedName("layer_name")
    public final String LJI;

    @SerializedName("layer_flag")
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1458740nxF)) {
            return false;
        }
        C1458740nxF c1458740nxF = (C1458740nxF) obj;
        return this.LIZ == c1458740nxF.LIZ && this.LIZIZ == c1458740nxF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1458740nxF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1458740nxF.LIZLLL) && this.LJ == c1458740nxF.LJ && Intrinsics.areEqual(this.LJFF, c1458740nxF.LJFF) && Intrinsics.areEqual(this.LJI, c1458740nxF.LJI) && this.LJII == c1458740nxF.LJII;
    }

    public final int hashCode() {
        return ((((((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII;
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C1458740nxF() {
        this(false, 0, "", "", -1, "", "", -1);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterRomConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", rom='");
        sb.append(this.LIZJ);
        sb.append("', romVersion='");
        sb.append(this.LIZLLL);
        sb.append("', buildVersion=");
        sb.append(this.LJ);
        sb.append(", displayName='");
        sb.append(this.LJFF);
        sb.append("', layerName='");
        sb.append(this.LJI);
        sb.append("', layerFlag=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1458740nxF(boolean z, int i, String rom, String romVersion, int i2, String displayName, String layerName, int i3) {
        Intrinsics.checkNotNullParameter(rom, "rom");
        Intrinsics.checkNotNullParameter(romVersion, "romVersion");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(layerName, "layerName");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = rom;
        this.LIZLLL = romVersion;
        this.LJ = i2;
        this.LJFF = displayName;
        this.LJI = layerName;
        this.LJII = i3;
    }
}
