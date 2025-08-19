package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784020UiT {

    @SerializedName("preview_cache_expired_minute")
    public final Long LIZ;

    @SerializedName("popup_expired_minute")
    public final Long LIZIZ;

    @SerializedName("clear_kv_interval")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784020UiT)) {
            return false;
        }
        C784020UiT c784020UiT = (C784020UiT) obj;
        return Intrinsics.areEqual(this.LIZ, c784020UiT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c784020UiT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784020UiT.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponPopupConf(cacheExpiredMinute=");
        sb.append(this.LIZ);
        sb.append(", popUpExpiredMinute=");
        sb.append(this.LIZIZ);
        sb.append(", clearKVIntervalSecond=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C784020UiT() {
        this(5L, 1440L, 5000L);
    }

    public C784020UiT(Long l, Long l2, Long l3) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
    }
}
