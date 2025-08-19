package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962260b2T {

    @SerializedName("create_holder_max")
    public final int LIZ;

    @SerializedName("delay_ms_can_scroll")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962260b2T) {
            return CheckNpe.checkEqual(((C962260b2T) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMTabFpsOptV2Setting$Config:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C962260b2T() {
        this(5, 3000);
    }

    public C962260b2T(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
