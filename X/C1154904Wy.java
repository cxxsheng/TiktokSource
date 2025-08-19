package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1154904Wy {

    @SerializedName("duration")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1154904Wy) {
            return CheckNpe.checkEqual(((C1154904Wy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateRequireMaterial:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1154904Wy() {
        this(0);
    }

    public C1154904Wy(int i) {
        this.LIZ = i;
    }
}
