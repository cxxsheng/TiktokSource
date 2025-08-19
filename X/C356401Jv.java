package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356401Jv {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("timer_sample_rate")
    public final float LIZIZ;

    @SerializedName("fps_sample_rate")
    public final float LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C356401Jv) {
            return CheckNpe.checkEqual(((C356401Jv) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GcSampleConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C356401Jv() {
        this(true, 0.5f, 0.05f);
    }

    public C356401Jv(boolean z, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
