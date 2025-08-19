package com.bytedance.android.ad.security.adlp.res;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* loaded from: classes14.dex */
public interface IAdLpSecResourceProxy {
    void LIZ(String str);

    void LIZIZ(WebView webView);

    void LIZJ(WebView webView);

    WebResourceResponse LIZLLL(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void LJ(WebView webView);

    void destroy(WebView webView);

    public static final class UploadFileStatusException extends Exception {
        public final boolean abort;
        public final boolean success;
        public final long uploadSize;

        public final boolean getAbort() {
            return this.abort;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final long getUploadSize() {
            return this.uploadSize;
        }

        public UploadFileStatusException(boolean z, boolean z2, long j) {
            this.success = z;
            this.abort = z2;
            this.uploadSize = j;
        }
    }
}
