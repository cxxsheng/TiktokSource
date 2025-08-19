package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ezJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114060ezJ {

    @SerializedName("enter_times")
    public final int LIZ;

    @SerializedName("stay_time")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1114060ezJ) {
            return CheckNpe.checkEqual(((C1114060ezJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletAppWidgetGuideV2Config:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1114060ezJ() {
        this(2, 60);
    }

    public C1114060ezJ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
