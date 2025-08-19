package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776260UQj {

    @SerializedName("drop_frame_thread")
    public final int LIZ;

    @SerializedName("event_default_duration")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776260UQj) {
            return CheckNpe.checkEqual(((C776260UQj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImChatFpsReportUseDropFrameConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C776260UQj() {
        this(3, 100);
    }

    public C776260UQj(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
