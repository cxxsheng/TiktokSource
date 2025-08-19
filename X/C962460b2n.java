package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962460b2n {

    @SerializedName("paint_color")
    public final String LIZ;

    @SerializedName("paint_width")
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962460b2n) {
            return CheckNpe.checkEqual(((C962460b2n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaintConfig:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C962460b2n() {
        this("#FFFFFF", 8.0f);
    }

    public C962460b2n(String paintColor, float f) {
        Intrinsics.checkNotNullParameter(paintColor, "paintColor");
        this.LIZ = paintColor;
        this.LIZIZ = f;
    }
}
