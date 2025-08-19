package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WS7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WS7 {

    @SerializedName("host_name")
    public final String LIZ;

    @SerializedName("max_length")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WS7) {
            return CheckNpe.checkEqual(((C0WS7) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameImageUploadConfig:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C0WS7() {
        this("imagex.bytedanceapi.com", 3072L);
    }

    public C0WS7(String hostName, long j) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        this.LIZ = hostName;
        this.LIZIZ = j;
    }
}
