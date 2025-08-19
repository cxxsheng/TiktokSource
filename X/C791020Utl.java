package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Utl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791020Utl {

    @SerializedName("image_url")
    public final C01QG LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C791020Utl) && Intrinsics.areEqual(this.LIZ, ((C791020Utl) obj).LIZ);
    }

    public final int hashCode() {
        C01QG c01qg = this.LIZ;
        if (c01qg == null) {
            return 0;
        }
        return c01qg.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CellMode(imageUrl=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01QG LIZ() {
        return this.LIZ;
    }

    public C791020Utl() {
        this(null);
    }

    public C791020Utl(C01QG c01qg) {
        this.LIZ = c01qg;
    }
}
