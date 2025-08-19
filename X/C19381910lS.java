package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19381910lS {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("display_frequency_per_day")
    public final int LIZIZ;

    @SerializedName("display_interval")
    public final float LIZJ;

    @SerializedName("insert_feed_count")
    public final int LIZLLL;

    @SerializedName("insert_after_count")
    public final int LJ;

    @SerializedName("card_type_list")
    public final String LJFF;

    @SerializedName("max_negative_action_times")
    public final int LJI;

    @SerializedName("max_request_data_empty_times")
    public final int LJII;

    @SerializedName("negative_feedback_time_threshold")
    public final float LJIIIIZZ;

    @SerializedName("interval_after_negative_action")
    public final float LJIIIZ;

    @SerializedName("interval_after_passive_negative_action")
    public final float LJIIJ;

    @SerializedName("interval_after_request_data_empty")
    public final float LJIIJJI;

    public final Object[] LJIIL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Float.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19381910lS) {
            return CheckNpe.checkEqual(((C19381910lS) obj).LJIIL(), LJIIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreationFeedCardCommonExperiment$CardConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIL());
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final float LJI() {
        return this.LJIIIZ;
    }

    public final float LJII() {
        return this.LJIIJ;
    }

    public final float LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final int LJIIJ() {
        return this.LJII;
    }

    public final float LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public C19381910lS() {
        this(false, 1, 1.0f, 2, 4, "1,2", -1, 3, 2.0f, 10.0f, -1.0f, 1.0f);
    }

    public C19381910lS(boolean z, int i, float f, int i2, int i3, String cardTypeList, int i4, int i5, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(cardTypeList, "cardTypeList");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = cardTypeList;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = f2;
        this.LJIIIZ = f3;
        this.LJIIJ = f4;
        this.LJIIJJI = f5;
    }
}
