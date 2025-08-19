package com.bytedance.android.annie.api.bridge;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShareInfo {
    public String description;
    public String image;
    public String title;
    public String url;

    public final String getDescription() {
        return this.description;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public ShareInfo() {
        this.title = "";
        this.url = "";
        this.description = "";
        this.image = "";
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.image = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public ShareInfo(String title, String desc, String image, String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(url, "url");
        this.title = title;
        this.description = desc;
        this.image = image;
        this.url = url;
    }
}
