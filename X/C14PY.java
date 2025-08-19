package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PY, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PY {

    @SerializedName("platform_id")
    public final String LIZ;

    @SerializedName("mode")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14PY) {
            return CheckNpe.checkEqual(((C14PY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveWebShareMode:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C14PY(String platformId, int i) {
        Intrinsics.checkNotNullParameter(platformId, "platformId");
        this.LIZ = platformId;
        this.LIZIZ = i;
    }
}
