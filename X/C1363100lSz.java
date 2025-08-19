package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363100lSz {

    @SerializedName("enable_attach")
    public final Boolean LIZ;

    @SerializedName("enable_temp_dismiss")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1363100lSz)) {
            return false;
        }
        C1363100lSz c1363100lSz = (C1363100lSz) obj;
        return Intrinsics.areEqual(this.LIZ, c1363100lSz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1363100lSz.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpLiveWindowConfig(enableAttach=");
        sb.append(this.LIZ);
        sb.append(", enableTempDismiss=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1363100lSz() {
        this(null, null);
    }

    public C1363100lSz(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
