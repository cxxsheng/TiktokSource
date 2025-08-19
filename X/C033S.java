package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033S, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033S {

    @SerializedName("camera_retry_start_preview_count")
    public int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033S) {
            return CheckNpe.checkEqual(((C033S) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrtcAndroidCaptureConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C033S() {
        this(0);
    }

    public C033S(int i) {
        this.LIZ = i;
    }
}
