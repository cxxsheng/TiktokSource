package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959760ayR {

    @SerializedName("log_size")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959760ayR) {
            return CheckNpe.checkEqual(((C959760ayR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadOption:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C959760ayR() {
        this(50);
    }

    public C959760ayR(int i) {
        this.LIZ = i;
    }
}
