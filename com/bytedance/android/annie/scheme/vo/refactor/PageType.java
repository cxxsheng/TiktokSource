package com.bytedance.android.annie.scheme.vo.refactor;

/* loaded from: classes26.dex */
public enum PageType {
    CARD("card"),
    FULLSCREEN("fullscreen"),
    POPUP("popup");

    public final String pageType;

    public final String getPageType() {
        return this.pageType;
    }

    PageType(String str) {
        this.pageType = str;
    }
}
