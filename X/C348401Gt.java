package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C348401Gt {

    @SerializedName("has_widget")
    public final boolean LIZ;

    @SerializedName("ignore_widget_check")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348401Gt) {
            return CheckNpe.checkEqual(((C348401Gt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetInfoRequest:%s,%s", LIZ());
    }

    public C348401Gt() {
        this(false, false);
    }

    public C348401Gt(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
