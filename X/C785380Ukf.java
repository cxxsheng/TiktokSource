package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ukf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785380Ukf {

    @SerializedName("delay_time")
    public final double LIZ;

    @SerializedName("request_count")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785380Ukf) {
            return CheckNpe.checkEqual(((C785380Ukf) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextPushGuideConfig:%s,%s", LIZIZ());
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C785380Ukf() {
        this(3.0d, 1);
    }

    public C785380Ukf(double d, int i) {
        this.LIZ = d;
        this.LIZIZ = i;
    }
}
