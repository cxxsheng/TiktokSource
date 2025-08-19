package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650802Zb {

    @SerializedName("cache_flag")
    public final int LIZ;

    @SerializedName("cache_valid_time")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C650802Zb) {
            return CheckNpe.checkEqual(((C650802Zb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedCacheCfg:%s,%s", LIZ());
    }

    public C650802Zb() {
        this(0, 0);
    }

    public C650802Zb(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
