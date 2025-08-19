package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015980cR7 {

    @SerializedName("bcm_chain_enable")
    public final int LIZ;

    @SerializedName("bcm_chain_android_opt_ac_roll_back")
    public final int LIZIZ;

    @SerializedName("bcm_chain_max_node_count")
    public final int LIZJ;

    @SerializedName("bcm_chain_max_length")
    public final int LIZLLL;

    @SerializedName("bcm_page_fields")
    public final ArrayList<String> LJ;

    @SerializedName("bcm_unit_fields")
    public final ArrayList<String> LJFF;

    @SerializedName("bcm_paths")
    public final ArrayList<String> LJI;

    @SerializedName("bcm_gzip_paths")
    public final ArrayList<String> LJII;

    @SerializedName("sale_channel_enable")
    public final int LJIIIIZZ;

    @SerializedName("bcm_filter_null_roll_back")
    public final int LJIIIZ;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, this.LJII, Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1015980cR7) {
            return CheckNpe.checkEqual(((C1015980cR7) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalLifeBcmChainConfigData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LJIIIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final ArrayList<String> LJFF() {
        return this.LJ;
    }

    public final ArrayList<String> LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final ArrayList<String> LJIIIZ() {
        return this.LJFF;
    }

    public C1015980cR7() {
        this(0, 0, 20, 1024, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), 0, 0);
    }

    public C1015980cR7(int i, int i2, int i3, int i4, ArrayList<String> pageFields, ArrayList<String> unitFields, ArrayList<String> paths, ArrayList<String> gzipPaths, int i5, int i6) {
        Intrinsics.checkNotNullParameter(pageFields, "pageFields");
        Intrinsics.checkNotNullParameter(unitFields, "unitFields");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(gzipPaths, "gzipPaths");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = pageFields;
        this.LJFF = unitFields;
        this.LJI = paths;
        this.LJII = gzipPaths;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
    }
}
