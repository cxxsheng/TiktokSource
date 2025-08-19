package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783980UiP {

    @SerializedName("preload_conf")
    public final C0UXY LIZ;

    @SerializedName("coupon_popup_conf")
    public final C784020UiT LIZIZ;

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
        if (!(obj instanceof C783980UiP)) {
            return false;
        }
        C783980UiP c783980UiP = (C783980UiP) obj;
        return Intrinsics.areEqual(this.LIZ, c783980UiP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783980UiP.LIZIZ) && this.LIZJ == c783980UiP.LIZJ && this.LIZLLL == c783980UiP.LIZLLL && this.LJ == c783980UiP.LJ && this.LJFF == c783980UiP.LJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        C0UXY c0uxy = this.LIZ;
        int iHashCode = (c0uxy == null ? 0 : c0uxy.hashCode()) * 31;
        C784020UiT c784020UiT = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c784020UiT != null ? c784020UiT.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        boolean z = this.LJFF;
        int i4 = z;
        if (z != 0) {
            i4 = 1;
        }
        return i3 + i4;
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

    public final long LIZ() {
        return this.LIZJ;
    }

    public C783980UiP() {
        this(null, null, 5L, PageSessionHandleDelay.DEFAULT, 1440L, true);
    }

    public C783980UiP(C0UXY c0uxy, C784020UiT c784020UiT, long j, long j2, long j3, boolean z) {
        this.LIZ = c0uxy;
        this.LIZIZ = c784020UiT;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = z;
    }
}
