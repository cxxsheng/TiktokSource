package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0llt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374820llt {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("default_high_panel")
    public final boolean LIZIZ;

    @SerializedName("high_panel_height")
    public final float LIZJ;

    @SerializedName("low_panel_height")
    public final float LIZLLL;

    @SerializedName("drag_threshold")
    public final float LJ;

    @SerializedName("preview_change")
    public final boolean LJFF;

    @SerializedName("ignore_slideup_firstline_limit")
    public final boolean LJI;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374820llt) {
            return CheckNpe.checkEqual(((C1374820llt) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericEffectPanelDragConfig:%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final float LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public C1374820llt() {
        this(false, false, 0.0f, 0.0f, 0.5f, false, false);
    }

    public C1374820llt(boolean z, boolean z2, float f, float f2, float f3, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = z3;
        this.LJI = z4;
    }
}
