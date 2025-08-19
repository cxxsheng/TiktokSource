package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21474318uA {

    @SerializedName("sr_alg_type")
    public final int LIZ;

    @SerializedName("sr_scale_type")
    public final int LIZIZ;

    @SerializedName("sr_max_texture_width")
    public final int LIZJ;

    @SerializedName("sr_max_texture_height")
    public final int LIZLLL;

    @SerializedName("use_bmf_component")
    public final int LJ;

    @SerializedName("use_bmf_direct_invoke")
    public final int LJFF;

    @SerializedName("min_battery_level")
    public final int LJI;

    @SerializedName("support_definitions")
    public final List<String> LJII;

    public C21474318uA() {
        this(0, 0, 0, 0, 0, 0, 0, null, 255, null);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21474318uA) {
            return CheckNpe.checkEqual(((C21474318uA) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdVideoBmfSrConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final List<String> LJI() {
        return this.LJII;
    }

    public final int LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public C21474318uA(int i, int i2, int i3, int i4, int i5, int i6, int i7, List<String> supportDefinitions) {
        Intrinsics.checkNotNullParameter(supportDefinitions, "supportDefinitions");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = supportDefinitions;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21474318uA(int i, int i2, int i3, int i4, int i5, int i6, int i7, List list, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        List list2 = list;
        int i9 = i5;
        int i10 = i3;
        int i11 = i2;
        int i12 = i6;
        int i13 = (i8 & 1) != 0 ? 16 : i;
        i11 = (i8 & 2) != 0 ? 0 : i11;
        i10 = (i8 & 4) != 0 ? 1600 : i10;
        int i14 = (i8 & 8) == 0 ? i4 : 1600;
        i9 = (i8 & 16) != 0 ? 0 : i9;
        i12 = (i8 & 32) != 0 ? 0 : i12;
        int i15 = (i8 & 64) == 0 ? i7 : 0;
        if ((i8 & 128) != 0) {
            List<String> list3 = C908500Zdl.LIZ;
            list2 = C908500Zdl.LIZ;
        }
        this(i13, i11, i10, i14, i9, i12, i15, list2);
    }
}
