package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959450axw {

    @SerializedName("show_tag")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959450axw) {
            return CheckNpe.checkEqual(((C959450axw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackTag:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C959450axw() {
        this(false);
    }

    public C959450axw(boolean z) {
        this.LIZ = z;
    }
}
