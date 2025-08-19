package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UT0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UT0 {

    @SerializedName("preload_pre_predict_count")
    public final int LIZ;

    @SerializedName("play_pre_predict_count")
    public final int LIZIZ;

    @SerializedName("enable")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UT0) {
            return CheckNpe.checkEqual(((C0UT0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ADPredictorTriggerConfig:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0UT0() {
        this(1, 1, 0);
    }

    public final boolean LIZLLL() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public C0UT0(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
