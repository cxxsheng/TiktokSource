package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0P5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643410P5k {

    @SerializedName("enc_packet_size")
    public final int LIZ;

    @SerializedName("enc_bitrate")
    public final int LIZIZ;

    @SerializedName("enc_channel")
    public final int LIZJ;

    @SerializedName("use_inband_fec")
    public final int LIZLLL;

    @SerializedName("use_dtx")
    public final int LJ;

    @SerializedName("codec_type")
    public final int LJFF;

    @SerializedName("enc_mode")
    public final int LJI;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C643410P5k) {
            return CheckNpe.checkEqual(((C643410P5k) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioEncodeConfigModel:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public C643410P5k(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
