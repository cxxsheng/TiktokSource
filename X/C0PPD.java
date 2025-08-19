package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPD {

    @SerializedName("Orientation")
    public C0PPE LIZ;

    @SerializedName("position")
    public C0P9U LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PPD)) {
            return false;
        }
        C0PPD c0ppd = (C0PPD) obj;
        return Intrinsics.areEqual(this.LIZ, c0ppd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ppd.LIZIZ);
    }

    public final int hashCode() {
        C0PPE c0ppe = this.LIZ;
        int iHashCode = (c0ppe == null ? 0 : c0ppe.hashCode()) * 31;
        C0P9U c0p9u = this.LIZIZ;
        return iHashCode + (c0p9u != null ? c0p9u.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevSpatialAudioPositionConfig(orientation=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0PPE LIZ() {
        return this.LIZ;
    }

    public final C0P9U LIZIZ() {
        return this.LIZIZ;
    }

    public C0PPD() {
        this(null, null);
    }

    public C0PPD(C0PPE c0ppe, C0P9U c0p9u) {
        this.LIZ = c0ppe;
        this.LIZIZ = c0p9u;
    }
}
