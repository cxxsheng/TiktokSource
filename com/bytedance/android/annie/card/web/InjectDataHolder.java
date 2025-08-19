package com.bytedance.android.annie.card.web;

import android.webkit.JavascriptInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class InjectDataHolder {
    public volatile String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    @JavascriptInterface
    public final String getGlobalProps() {
        return this.LIZ;
    }

    @JavascriptInterface
    public final String getInitialProps() {
        return this.LIZIZ;
    }

    @JavascriptInterface
    public final String getInjectInitData() {
        return this.LIZJ;
    }

    public InjectDataHolder(String initialProps, String injectInitData) {
        Intrinsics.checkNotNullParameter(initialProps, "initialProps");
        Intrinsics.checkNotNullParameter(injectInitData, "injectInitData");
        this.LIZ = "{}";
        this.LIZIZ = initialProps;
        this.LIZJ = injectInitData;
    }
}
