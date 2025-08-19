package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Pde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653630Pde {
    public final double LIZ;

    @SerializedName("song_score")
    public double LIZIZ;

    @SerializedName("user_pitch")
    public double LIZJ;

    @SerializedName("user_note")
    public final double LIZLLL;

    @SerializedName("user_cent")
    public final double LJ;

    @SerializedName("user_octave")
    public final double LJFF;

    @SerializedName("ref_pitch")
    public final double LJI;

    @SerializedName("ref_note")
    public final double LJII;

    @SerializedName("ref_cent")
    public final double LJIIIIZZ;

    @SerializedName("sentence_index")
    public double LJIIIZ;
    public final double LJIIJ;

    @SerializedName("time")
    public long LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Double.valueOf(this.LJFF), Double.valueOf(this.LJI), Double.valueOf(this.LJII), Double.valueOf(this.LJIIIIZZ), Double.valueOf(this.LJIIIZ), Double.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C653630Pde) {
            return CheckNpe.checkEqual(((C653630Pde) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MidiRecordItemModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LJIIJJI;
    }

    public final double LIZJ() {
        return this.LJI;
    }

    public final double LIZLLL() {
        return this.LJIIIZ;
    }

    public final double LJ() {
        return this.LIZJ;
    }

    public C653630Pde() {
        this(-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, 0L);
    }

    public C653630Pde(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, long j) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
        this.LJ = d5;
        this.LJFF = d6;
        this.LJI = d7;
        this.LJII = d8;
        this.LJIIIIZZ = d9;
        this.LJIIIZ = d10;
        this.LJIIJ = d11;
        this.LJIIJJI = j;
    }
}
