package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964430b5y {

    @SerializedName("color")
    public final String LIZ;

    @SerializedName("corner_radius")
    public final float LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964430b5y) {
            return CheckNpe.checkEqual(((C964430b5y) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameStyle:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public C964430b5y(String color, float f) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = color;
        this.LIZIZ = f;
    }
}
