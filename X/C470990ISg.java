package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470990ISg {

    @SerializedName("text_font_size")
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470990ISg) {
            return CheckNpe.checkEqual(((C470990ISg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$TopPureTextUiConfig:%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C470990ISg(float f) {
        this.LIZ = f;
    }
}
