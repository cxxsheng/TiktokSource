package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0iBB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236740iBB {

    @SerializedName("url")
    public final List<String> LIZ;

    @SerializedName("host")
    public final List<String> LIZIZ;

    @SerializedName("scheme")
    public final List<String> LIZJ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final List<String> LIZLLL;

    @SerializedName("action")
    public final List<String> LJ;

    @SerializedName("data_type")
    public final List<String> LJFF;

    @SerializedName("category")
    public final List<String> LJI;

    @SerializedName("target_pkg")
    public final List<String> LJII;

    @SerializedName("control")
    public final String LJIIIIZZ;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236740iBB) {
            return CheckNpe.checkEqual(((C1236740iBB) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppJumpStatement:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZLLL() {
        return this.LJFF;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public final List<String> LJI() {
        return this.LIZLLL;
    }

    public final List<String> LJII() {
        return this.LJII;
    }

    public final List<String> LJIIIIZZ() {
        return this.LIZJ;
    }

    public final List<String> LJIIIZ() {
        return this.LIZ;
    }

    public C1236740iBB() {
        this(null, null, null, null, null, null, null, null, "internal");
    }

    public C1236740iBB(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = list5;
        this.LJFF = list6;
        this.LJI = list7;
        this.LJII = list8;
        this.LJIIIIZZ = str;
    }
}
