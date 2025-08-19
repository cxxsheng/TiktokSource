package com.bytedance.android.ec.model.third;

/* loaded from: classes53.dex */
public final class TaobaoParam {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String getAuthorId() {
        return this.LIZJ;
    }

    public final String getCommodityType() {
        return this.LIZ;
    }

    public final String getGroupId() {
        return this.LIZIZ;
    }

    public final String getPreviousPage() {
        return this.LIZLLL;
    }

    public TaobaoParam(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
