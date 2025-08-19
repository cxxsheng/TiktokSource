package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981430bXO {

    @SerializedName("release_strategy")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C981430bXO) {
            return CheckNpe.checkEqual(((C981430bXO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2MultiTabFeedLynxHolderReleaseExp$Config:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C981430bXO() {
        this(0);
    }

    public C981430bXO(int i) {
        this.LIZ = i;
    }
}
