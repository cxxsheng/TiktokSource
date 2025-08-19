package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984830bcs {

    @SerializedName("release_strategy")
    public final int LIZ;

    @SerializedName("back_pre_render")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C984830bcs) {
            return CheckNpe.checkEqual(((C984830bcs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2FeedLynxHolderReleaseExp$Config:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C984830bcs() {
        this(0, 0);
    }

    public C984830bcs(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
