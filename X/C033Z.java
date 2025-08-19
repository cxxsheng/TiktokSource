package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033Z, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033Z {

    @SerializedName("enable_progress_broadcast")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033Z) {
            return CheckNpe.checkEqual(((C033Z) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCommentProgressEntity:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C033Z() {
        this(0);
    }

    public C033Z(int i) {
        this.LIZ = i;
    }
}
