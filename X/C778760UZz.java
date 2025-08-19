package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778760UZz {

    @SerializedName("volume")
    public final C778750UZy LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C778760UZz) && Intrinsics.areEqual(this.LIZ, ((C778760UZz) obj).LIZ);
    }

    public final int hashCode() {
        C778750UZy c778750UZy = this.LIZ;
        if (c778750UZy == null) {
            return 0;
        }
        return c778750UZy.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SegmentalVideoModel(volume=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C778750UZy LIZ() {
        return this.LIZ;
    }

    public C778760UZz() {
        this(null);
    }

    public C778760UZz(C778750UZy c778750UZy) {
        this.LIZ = c778750UZy;
    }
}
