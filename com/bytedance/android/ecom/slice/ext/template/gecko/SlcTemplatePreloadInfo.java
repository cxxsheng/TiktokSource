package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class SlcTemplatePreloadInfo {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("num")
    public final int LIZJ;

    public final String getName() {
        return this.LIZ;
    }

    public final int getNum() {
        return this.LIZJ;
    }

    public final String getUrl() {
        return this.LIZIZ;
    }

    public SlcTemplatePreloadInfo() {
        this(null, null, 0);
    }

    public SlcTemplatePreloadInfo(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
