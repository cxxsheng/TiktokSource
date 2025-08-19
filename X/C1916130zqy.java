package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916130zqy {

    @SerializedName("page_render_start_ts")
    public Long LIZ;

    @SerializedName("page_render_cost")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916130zqy)) {
            return false;
        }
        C1916130zqy c1916130zqy = (C1916130zqy) obj;
        return Intrinsics.areEqual(this.LIZ, c1916130zqy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916130zqy.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPageRenderTimingInfo(pageRenderStartTs=");
        sb.append(this.LIZ);
        sb.append(", pageRenderCost=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C1916130zqy() {
        this(Long.valueOf(System.currentTimeMillis()), null);
    }

    public final void LIZIZ(Long l) {
        this.LIZIZ = l;
    }

    public final void LIZJ(Long l) {
        this.LIZ = l;
    }

    public C1916130zqy(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
