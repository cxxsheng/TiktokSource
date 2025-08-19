package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19382010lT {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("display_frequency_per_day")
    public final int LIZIZ;

    @SerializedName("display_interval")
    public final float LIZJ;

    @SerializedName("insert_position")
    public final int LIZLLL;

    @SerializedName("card_type_list")
    public final String LJ;

    @SerializedName("max_negative_action_times")
    public final int LJFF;

    @SerializedName("max_request_data_empty_times")
    public final int LJI;

    @SerializedName("negative_feedback_time_threshold")
    public final float LJII;

    @SerializedName("interval_after_negative_action")
    public final float LJIIIIZZ;

    @SerializedName("interval_after_passive_negative_action")
    public final float LJIIIZ;

    @SerializedName("interval_after_request_data_empty")
    public final float LJIIJ;

    public final Object[] LJIIJJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19382010lT) {
            return CheckNpe.checkEqual(((C19382010lT) obj).LJIIJJI(), LJIIJJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreationFriendsFeedCardCommonExperiment$CardConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJJI());
    }

    public final String LIZ() {
        return this.LJ;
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

    public final float LJFF() {
        return this.LJIIIIZZ;
    }

    public final float LJI() {
        return this.LJIIIZ;
    }

    public final float LJII() {
        return this.LJIIJ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final float LJIIJ() {
        return this.LJII;
    }

    public C19382010lT() {
        this(false, 1, 1.0f, 5, "5", -1, 3, 2.0f, 10.0f, -1.0f, 1.0f);
    }

    public C19382010lT(boolean z, int i, float f, int i2, String cardTypeList, int i3, int i4, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(cardTypeList, "cardTypeList");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = cardTypeList;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = f2;
        this.LJIIIIZZ = f3;
        this.LJIIIZ = f4;
        this.LJIIJ = f5;
    }
}
