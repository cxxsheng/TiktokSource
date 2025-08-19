package X;

import android.view.View;
import com.bytedance.android.ad.rewarded.web.IWebView;
import com.bytedance.android.ad.rewarded.web.IWebViewClient;
import com.bytedance.android.ad.rewarded.web.OverScrollByChangeListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21488418wR implements IWebView {
    public final IWebView a;

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final boolean canGoBack() {
        return this.a.canGoBack();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final String getCurUrl() {
        return this.a.getCurUrl();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final View getView() {
        return this.a.getView();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final String getWebViewType() {
        return this.a.getWebViewType();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final boolean goBack() {
        return this.a.goBack();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void onAdClickSend() {
        this.a.onAdClickSend();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void pauseWebView() {
        this.a.pauseWebView();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void release() {
        this.a.release();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void reload() {
        this.a.reload();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void resumeWebView() {
        this.a.resumeWebView();
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void loadUrl(String str) {
        this.a.loadUrl(str);
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void setMute(boolean z) {
        this.a.setMute(z);
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void setOnOverScrollChangeListener(OverScrollByChangeListener overScrollByChangeListener) {
        this.a.setOnOverScrollChangeListener(overScrollByChangeListener);
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public void setWebViewClient(IWebViewClient iWebViewClient) {
        this.a.setWebViewClient(iWebViewClient);
    }

    public C21488418wR(IWebView impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.a = impl;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void sendJsEvent(String str, JSONObject jSONObject) {
        this.a.sendJsEvent(str, jSONObject);
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public void setUserVisible(boolean z, JSONObject jSONObject) {
        this.a.setUserVisible(z, jSONObject);
    }
}
