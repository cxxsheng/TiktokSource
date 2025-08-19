package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649780PTx extends AbstractC650230PVq {

    @SerializedName("cur_tone")
    public final float LIZ;

    @SerializedName("standard_tone")
    public final float LIZIZ;

    @SerializedName("score")
    public final float LIZJ;

    @SerializedName("sentence_index")
    public final int LIZLLL;

    @SerializedName("hit_type")
    public final int LJ;

    @SerializedName("sender_user_id")
    public final long LJFF;

    @SerializedName("anchor_id")
    public final long LJI;

    @SerializedName("combo")
    public final int LJII;

    @SerializedName("forward")
    public final int LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;

    public final Object[] LJI() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C649780PTx) {
            return CheckNpe.checkEqual(((C649780PTx) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvMultiMidiSeiModel:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final float LJII() {
        return this.LIZJ;
    }

    public final float LJIIIZ() {
        return this.LIZIZ;
    }

    public final float LJIIJ() {
        return this.LIZ;
    }

    public C649780PTx() {
        this(0.0f, 0.0f, 0.0f, 0, -1, 0L, 0L, -1, 0);
    }

    public final String LIZIZ() {
        if (TextUtils.isEmpty(this.LJIIIZ)) {
            this.LJIIIZ = String.valueOf(this.LJI);
        }
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        if (TextUtils.isEmpty(this.LJIIJ)) {
            this.LJIIJ = String.valueOf(this.LJFF);
        }
        return this.LJIIJ;
    }

    public C649780PTx(float f, float f2, float f3, int i, int i2, long j, long j2, int i3, int i4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = "";
        this.LJIIJ = "";
    }
}
