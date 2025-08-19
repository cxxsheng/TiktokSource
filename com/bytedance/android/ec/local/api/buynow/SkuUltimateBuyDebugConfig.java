package com.bytedance.android.ec.local.api.buynow;

/* loaded from: classes53.dex */
public final class SkuUltimateBuyDebugConfig {
    public final boolean LIZ = false;
    public final boolean LIZIZ = false;
    public final boolean LIZJ = false;
    public final boolean LIZLLL = false;
    public final boolean LJ = false;
    public final Integer LJFF = null;
    public final boolean LJI = false;

    public final boolean getEnableToastInterceptedTrigger() {
        return this.LJI;
    }

    public final boolean forceOnlineBuyNow() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean forceOnlineSku() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean forceUltimateBuy() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean forceYataSku() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final int getUltimateType(int i) {
        Integer num;
        if (this.LIZ && (num = this.LJFF) != null) {
            return num.intValue();
        }
        return i;
    }
}
