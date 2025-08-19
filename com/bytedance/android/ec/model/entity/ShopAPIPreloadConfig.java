package com.bytedance.android.ec.model.entity;

/* loaded from: classes7.dex */
public final class ShopAPIPreloadConfig {
    public static final /* synthetic */ int LJI = 0;
    public final ShopAPIPreloadType LIZ;
    public final Boolean LIZIZ;
    public Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public Boolean LJFF;

    public final Boolean getEnableReinitValid() {
        return this.LJFF;
    }

    public final Integer getInvalidSec() {
        return this.LIZLLL;
    }

    public final ShopAPIPreloadType getPreloadType() {
        return this.LIZ;
    }

    public final Integer getReinitValidDur() {
        return this.LJ;
    }

    public final Boolean getShouldPrefetch() {
        return this.LIZIZ;
    }

    public final Integer getValidDur() {
        return this.LIZJ;
    }

    public final void setEnableReinitValid(Boolean bool) {
        this.LJFF = bool;
    }

    public final void setValidDur(Integer num) {
        this.LIZJ = num;
    }

    public ShopAPIPreloadConfig(ShopAPIPreloadType shopAPIPreloadType, Boolean bool, Integer num, Integer num2, Integer num3, Boolean bool2) {
        this.LIZ = shopAPIPreloadType;
        this.LIZIZ = bool;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = bool2;
    }
}
