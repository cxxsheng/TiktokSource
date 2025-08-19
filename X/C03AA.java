package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AA {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("zoom_scale")
    public Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03AA)) {
            return false;
        }
        C03AA c03aa = (C03AA) obj;
        return Intrinsics.areEqual(this.LIZ, c03aa.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c03aa.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeedImageDoubleClickConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", zoomScale=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public C03AA() {
        this(0, Float.valueOf(3.0f));
    }

    public C03AA(Integer num, Float f) {
        this.LIZ = num;
        this.LIZIZ = f;
    }
}
