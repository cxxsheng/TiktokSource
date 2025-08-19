package com.bytedance.android.ad.rewarded.web;

import android.view.View;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IWebView {
    boolean canGoBack();

    String getCurUrl();

    View getView();

    String getWebViewType();

    boolean goBack();

    void loadUrl(String str);

    void onAdClickSend();

    void pauseWebView();

    void release();

    void reload();

    void resumeWebView();

    void sendJsEvent(String str, JSONObject jSONObject);

    void setMute(boolean z);

    void setOnOverScrollChangeListener(OverScrollByChangeListener overScrollByChangeListener);

    void setUserVisible(boolean z, JSONObject jSONObject);

    void setWebViewClient(IWebViewClient iWebViewClient);
}
