package com.bytedance.android.ec.model.third;

/* loaded from: classes53.dex */
public final class ThirdParam {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final TaobaoParam LJFF;
    public final TrackParam LJI;

    public final String getCommodityId() {
        return this.LIZIZ;
    }

    public final String getH5Url() {
        return this.LIZJ;
    }

    public final String getOpenUrl() {
        return this.LJ;
    }

    public final long getPromotionSource() {
        return this.LIZ;
    }

    public final String getSmallAppUrl() {
        return this.LIZLLL;
    }

    public final TaobaoParam getTaobaoParam() {
        return this.LJFF;
    }

    public final TrackParam getTrackParam() {
        return this.LJI;
    }

    public ThirdParam(long j, String str, String str2, String str3, String str4, TaobaoParam taobaoParam, TrackParam trackParam) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = taobaoParam;
        this.LJI = trackParam;
    }
}
