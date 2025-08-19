package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919100zvl {

    @SerializedName("detail_data")
    public final C21379518es LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1919100zvl) && Intrinsics.areEqual(this.LIZ, ((C1919100zvl) obj).LIZ);
    }

    public final int hashCode() {
        C21379518es c21379518es = this.LIZ;
        if (c21379518es == null) {
            return 0;
        }
        return c21379518es.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketOpenData(detailData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21379518es LIZ() {
        return this.LIZ;
    }

    public C1919100zvl() {
        this(null);
    }

    public C1919100zvl(C21379518es c21379518es) {
        this.LIZ = c21379518es;
    }
}
