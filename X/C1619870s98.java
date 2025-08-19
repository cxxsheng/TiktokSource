package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619870s98 {

    @SerializedName("version")
    public final String LIZ;

    @SerializedName("factors")
    public final List<byte[]> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1619870s98)) {
            return false;
        }
        C1619870s98 c1619870s98 = (C1619870s98) obj;
        return Intrinsics.areEqual(this.LIZ, c1619870s98.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1619870s98.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<byte[]> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudFactorPBData(version=");
        sb.append(this.LIZ);
        sb.append(", factors=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<byte[]> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1619870s98(String version, List<byte[]> list) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = version;
        this.LIZIZ = list;
    }
}
