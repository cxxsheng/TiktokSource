package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783990UiQ {

    @SerializedName("preload_conf")
    public final C0UXZ LIZ;

    @SerializedName("coupon_popup_conf")
    public final C784030UiU LIZIZ;

    @SerializedName("update_period_minute")
    public final long LIZJ;

    @SerializedName("request_minimum_interval")
    public final long LIZLLL;

    @SerializedName("show_red_interval_minute")
    public final long LJ;

    @SerializedName("enable_red_badge")
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783990UiQ)) {
            return false;
        }
        C783990UiQ c783990UiQ = (C783990UiQ) obj;
        return Intrinsics.areEqual(this.LIZ, c783990UiQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783990UiQ.LIZIZ) && this.LIZJ == c783990UiQ.LIZJ && this.LIZLLL == c783990UiQ.LIZLLL && this.LJ == c783990UiQ.LJ && this.LJFF == c783990UiQ.LJFF;
    }

    public final int hashCode() {
        C0UXZ c0uxz = this.LIZ;
        int iHashCode = (c0uxz == null ? 0 : c0uxz.hashCode()) * 31;
        C784030UiU c784030UiU = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c784030UiU != null ? c784030UiU.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        return ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingIconConfig(preloadConf=");
        sb.append(this.LIZ);
        sb.append(", couponPopupConf=");
        sb.append(this.LIZIZ);
        sb.append(", updatePeriod=");
        sb.append(this.LIZJ);
        sb.append(", requestMinimumInterval=");
        sb.append(this.LIZLLL);
        sb.append(", showRedIntervalMinute=");
        sb.append(this.LJ);
        sb.append(", enableRedBadge=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C784030UiU LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final C0UXZ LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C783990UiQ() {
        this(null, null, 5L, PageSessionHandleDelay.DEFAULT, 1440L, true);
    }

    public C783990UiQ(C0UXZ c0uxz, C784030UiU c784030UiU, long j, long j2, long j3, boolean z) {
        this.LIZ = c0uxz;
        this.LIZIZ = c784030UiU;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = z;
    }
}
