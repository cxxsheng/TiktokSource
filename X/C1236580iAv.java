package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236580iAv {

    @SerializedName("sample_rate")
    public final int LIZ;

    @SerializedName("warning_page_show")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236580iAv) {
            return CheckNpe.checkEqual(((C1236580iAv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1236580iAv() {
        this(0, false);
    }

    public C1236580iAv(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
