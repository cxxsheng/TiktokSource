package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tJ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664480tJ5 {

    @SerializedName("item_display_rule")
    public final int LIZ;

    @SerializedName("bg_color")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1664480tJ5) {
            return CheckNpe.checkEqual(((C1664480tJ5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoDetailCropExperiment$PhotoDetailCropConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1664480tJ5() {
        this(0, 0);
    }

    public C1664480tJ5(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
