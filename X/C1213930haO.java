package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0haO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213930haO {

    @SerializedName("left_distance")
    public float LIZ;

    @SerializedName("right_distance")
    public float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1213930haO) {
            return CheckNpe.checkEqual(((C1213930haO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScreenshotPanelConfig$PositionConfig:%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C1213930haO() {
        this(0.3f, 0.17f);
    }

    public C1213930haO(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
