package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2075807xx {

    @SerializedName("report_rising_threshold")
    public final float LIZ;

    @SerializedName("trigger_battery_temperature")
    public final float LIZIZ;

    @SerializedName("trigger_to_report_time")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2075807xx) {
            return CheckNpe.checkEqual(((C2075807xx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighFeverMonitorConfig:%s,%s,%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C2075807xx() {
        this(2.0f, 35.0f, 120000L);
    }

    public C2075807xx(float f, float f2, long j) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = j;
    }
}
