package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602310rgo {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("is_danmaku_open")
    public boolean LIZ;

    @SerializedName("line_count")
    public int LIZIZ;

    @SerializedName("speed_coefficient")
    public float LIZJ;

    @SerializedName("font_size_coefficient")
    public float LIZLLL;

    @SerializedName("alpha")
    public float LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1602310rgo) {
            return CheckNpe.checkEqual(((C1602310rgo) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleDanmakuSetting:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final void LJI(float f) {
        this.LJ = f;
    }

    public final void LJII(boolean z) {
        this.LIZ = z;
    }

    public final void LJIIIIZZ(float f) {
        this.LIZLLL = f;
    }

    public final void LJIIIZ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIJ(float f) {
        this.LIZJ = f;
    }

    public C1602310rgo(boolean z, int i, float f, float f2, float f3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
    }
}
