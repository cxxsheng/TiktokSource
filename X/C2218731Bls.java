package X;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.SccType;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;

/* renamed from: X.1Bls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218731Bls implements IWebViewExtension.TTSafeBrowsingListener {
    public final /* synthetic */ SearchSynthesisBulletActivity LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ IKitViewService LIZJ;

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
    public final /* synthetic */ void onSDKSafeBrowsingHit(WebView webView, String str, C21711719rM c21711719rM, ValueCallback valueCallback) {
        IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113.CC.$default$onSDKSafeBrowsingHit(this, webView, str, c21711719rM, valueCallback);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
    public final void onTTSafeBrowsingHit(String str, boolean z, int i, int i2, String str2) {
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
    public final void onTTSafeBrowsingHitV2(String str, boolean z, int i, int i2, String str2, ValueCallback<String> valueCallback) {
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
    public final /* synthetic */ boolean shouldSkipCheck(WebView webView, String str) {
        return IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113.CC.$default$shouldSkipCheck(this, webView, str);
    }

    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
    public final void onSafeBrowsingCallback(String str, String str2) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
        IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113.CC.$default$onSafeBrowsingCallback(this, str, str2);
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -277441513) {
                if (iHashCode != -145082709) {
                    if (iHashCode == 491543816 && str2.equals("safebrowsing_show") && TranscodeSccOptimize.LIZ() && (searchSynthesisBulletActivity3 = this.LIZ) != null) {
                        searchSynthesisBulletActivity3.U4(str, SccType.PAGE, this.LIZIZ, this.LIZJ);
                        return;
                    }
                    return;
                }
                if (!str2.equals("safebrowsing_show_forbid") || !TranscodeSccOptimize.LIZ() || (searchSynthesisBulletActivity2 = this.LIZ) == null) {
                    return;
                }
                searchSynthesisBulletActivity2.U4(str, SccType.PAGE_FORBID, this.LIZIZ, this.LIZJ);
                return;
            }
            if (!str2.equals("safebrowsing_not_show_interstitial") || !TranscodeSccOptimize.LIZ() || (searchSynthesisBulletActivity = this.LIZ) == null) {
                return;
            }
            searchSynthesisBulletActivity.U4(str, SccType.SILENT, this.LIZIZ, this.LIZJ);
        }
    }

    public C2218731Bls(IKitViewService iKitViewService, SearchSynthesisBulletActivity searchSynthesisBulletActivity, String str) {
        this.LIZ = searchSynthesisBulletActivity;
        this.LIZIZ = str;
        this.LIZJ = iKitViewService;
    }
}
