package X;

import com.bytedance.lynx.hybrid.webkit.extension.basic.CustomClientExtension;
import com.bytedance.lynx.hybrid.webkit.extension.basic.CustomWebChromeClient;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0W8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C822650W8u extends AbstractC822500W8f<C1545750qDa> {
    public final /* synthetic */ CustomClientExtension g;

    @Override // X.AbstractC822500W8f
    public final boolean LIZIZ() {
        return this.g.d;
    }

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"onProgressChanged", "onReceivedTitle", "onReceivedIcon", "onReceivedTouchIconUrl", "onShowCustomView", "onHideCustomView", "onCreateWindow", "onRequestFocus", "onCloseWindow", "onJsAlert", "onJsConfirm", "onJsPrompt", "onJsBeforeUnload", "onExceededDatabaseQuota", "onReachedMaxAppCacheSize", "onGeolocationPermissionsShowPrompt", "onGeolocationPermissionsHidePrompt", "onPermissionRequest", "onPermissionRequestCanceled", "onJsTimeout", "onConsoleMessage", "getDefaultVideoPoster", "getVideoLoadingProgressView", "getVisitedHistory", "onShowFileChooser"})) {
            CustomWebChromeClient customWebChromeClientLIZ = this.g.i.LIZ();
            customWebChromeClientLIZ.c = this;
            LIZLLL(str, customWebChromeClientLIZ, 9000);
        }
    }

    public C822650W8u(CustomClientExtension customClientExtension) {
        this.g = customClientExtension;
    }
}
