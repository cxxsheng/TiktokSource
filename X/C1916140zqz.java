package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916140zqz {

    @SerializedName("page_render_start_ts")
    public Long LIZ;

    @SerializedName("page_render_cost")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916140zqz)) {
            return false;
        }
        C1916140zqz c1916140zqz = (C1916140zqz) obj;
        return Intrinsics.areEqual(this.LIZ, c1916140zqz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916140zqz.LIZIZ);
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

    public C1916140zqz() {
        this(Long.valueOf(System.currentTimeMillis()), null);
    }

    public final void LIZIZ(Long l) {
        this.LIZIZ = l;
    }

    public final void LIZJ(Long l) {
        this.LIZ = l;
    }

    public C1916140zqz(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
