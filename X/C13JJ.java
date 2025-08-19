package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JJ {
    public static final /* synthetic */ int LJIILL = 0;

    @SerializedName("num_beams")
    public final int LIZ;

    @SerializedName("max_length")
    public final int LIZIZ;

    @SerializedName("do_sample")
    public final boolean LIZJ;

    @SerializedName("penalty_alpha")
    public final float LIZLLL;

    @SerializedName("temperature")
    public final float LJ;

    @SerializedName("top_k")
    public final int LJFF;

    @SerializedName("top_p")
    public final float LJI;

    @SerializedName("typical_p")
    public final float LJII;

    @SerializedName("diversity_penalty")
    public final float LJIIIIZZ;

    @SerializedName("repetition_penalty")
    public final float LJIIIZ;

    @SerializedName("length_penalty")
    public final float LJIIJ;

    @SerializedName("random_seed")
    public final int LJIIJJI;

    @SerializedName("is_stream")
    public final boolean LJIIL;

    @SerializedName("bos")
    public final String LJIILIIL;

    @SerializedName("eos")
    public final String LJIILJJIL;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13JJ) {
            return CheckNpe.checkEqual(((C13JJ) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InferenceParameter:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final float LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LJIIJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final float LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJIIJJI;
    }

    public final float LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final float LJIIIZ() {
        return this.LJ;
    }

    public final int LJIIJ() {
        return this.LJFF;
    }

    public final float LJIIJJI() {
        return this.LJI;
    }

    public final float LJIIL() {
        return this.LJII;
    }

    public final boolean LJIILIIL() {
        return this.LJIIL;
    }

    public C13JJ() {
        this(1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, 0.0f, 1.0f, 50, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0, false, "<|im_start|>", "<|im_end|>\n");
    }

    public final Map<String, String> LJIILJJIL() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("bos", this.LJIILIIL), TuplesKt.to("eos", this.LJIILJJIL), TuplesKt.to("max_length", String.valueOf(this.LIZIZ)), TuplesKt.to("do_sample", String.valueOf(this.LIZJ)), TuplesKt.to("num_beams", String.valueOf(this.LIZ)), TuplesKt.to("penalty_alpha", String.valueOf(this.LIZLLL)), TuplesKt.to("temperature", String.valueOf(this.LJ)), TuplesKt.to("top_k", String.valueOf(this.LJFF)), TuplesKt.to("top_p", String.valueOf(this.LJI)), TuplesKt.to("typical_p", String.valueOf(this.LJII)), TuplesKt.to("diversity_penalty", String.valueOf(this.LJIIIIZZ)), TuplesKt.to("repetition_penalty", String.valueOf(this.LJIIIZ)), TuplesKt.to("length_penalty", String.valueOf(this.LJIIJ)), TuplesKt.to("random_seed", String.valueOf(this.LJIIJJI)), TuplesKt.to("is_stream", String.valueOf(this.LJIIL)));
    }

    public C13JJ(int i, int i2, boolean z, float f, float f2, int i3, float f3, float f4, float f5, float f6, float f7, int i4, boolean z2, String bos, String eos) {
        Intrinsics.checkNotNullParameter(bos, "bos");
        Intrinsics.checkNotNullParameter(eos, "eos");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = i3;
        this.LJI = f3;
        this.LJII = f4;
        this.LJIIIIZZ = f5;
        this.LJIIIZ = f6;
        this.LJIIJ = f7;
        this.LJIIJJI = i4;
        this.LJIIL = z2;
        this.LJIILIIL = bos;
        this.LJIILJJIL = eos;
    }
}
