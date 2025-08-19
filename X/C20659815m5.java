package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15m5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20659815m5 {

    @SerializedName("invalid_share_info")
    public final boolean LIZ;

    @SerializedName("disable_token")
    public final boolean LIZIZ;

    @SerializedName("is_market_panel")
    public final boolean LIZJ;

    @SerializedName("invalid_deal")
    public final C20659915m6 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20659815m5)) {
            return false;
        }
        C20659815m5 c20659815m5 = (C20659815m5) obj;
        return this.LIZ == c20659815m5.LIZ && this.LIZIZ == c20659815m5.LIZIZ && this.LIZJ == c20659815m5.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20659815m5.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C20659915m6 c20659915m6 = this.LIZLLL;
        return i + (c20659915m6 == null ? 0 : c20659915m6.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfo(invalidShareInfo=");
        sb.append(this.LIZ);
        sb.append(", disableToken=");
        sb.append(this.LIZIZ);
        sb.append(", isMarketPanel=");
        sb.append(this.LIZJ);
        sb.append(", invalidDealData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final C20659915m6 LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C20659815m5() {
        this(false, false, false, null);
    }

    public C20659815m5(boolean z, boolean z2, boolean z3, C20659915m6 c20659915m6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = c20659915m6;
    }
}
