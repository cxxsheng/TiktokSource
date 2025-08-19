package X;

import com.bytedance.lynx.hybrid.webkit.extension.basic.CustomClientExtension;
import com.bytedance.lynx.hybrid.webkit.extension.basic.CustomWebViewClient;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0W8R, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0W8R extends AbstractC822500W8f<C0W8O> {
    public final /* synthetic */ CustomClientExtension g;

    @Override // X.AbstractC822500W8f
    public final boolean LIZIZ() {
        return this.g.d;
    }

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"shouldOverrideUrlLoading", "onPageStarted", "onPageFinished", "onLoadResource", "onPageCommitVisible", "shouldInterceptRequest", "onTooManyRedirects", "onReceivedError", "onReceivedHttpError", "onFormResubmission", "doUpdateVisitedHistory", "onReceivedSslError", "onReceivedClientCertRequest", "onReceivedHttpAuthRequest", "shouldOverrideKeyEvent", "onUnhandledKeyEvent", "onScaleChanged", "onReceivedLoginRequest", "onRenderProcessGone", "onSafeBrowsingHit"})) {
            CustomWebViewClient customWebViewClientLIZIZ = this.g.i.LIZIZ();
            customWebViewClientLIZIZ.c = this;
            LIZLLL(str, customWebViewClientLIZIZ, 9000);
        }
    }

    public C0W8R(CustomClientExtension customClientExtension) {
        this.g = customClientExtension;
    }
}
