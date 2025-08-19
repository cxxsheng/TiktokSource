package com.bytedance.android.ecom.arch.slice.render;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class SlcTemplateMeta {

    @SerializedName("name")
    public final String name;

    @SerializedName("url")
    public final String url;

    @SerializedName("version")
    public final String version;

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public SlcTemplateMeta() {
        this(null, null, null);
    }

    public final SlcTemplateInfo transformToTemplateInfo() {
        return new SlcTemplateInfo(this.url, this.name, this.version, null, null, 120);
    }

    public SlcTemplateMeta(String str, String str2, String str3) {
        this.name = str;
        this.version = str2;
        this.url = str3;
    }
}
