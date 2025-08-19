package X;

import com.bytedance.lynx.webview.TTWebSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570050qqm implements InterfaceC1570150qqw {
    public static final C1570050qqm LIZ = new C1570050qqm();

    @Override // X.InterfaceC1570150qqw
    public final void preconnectUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (TTWebSdk.isTTWebView()) {
            TTWebSdk.preconnectUrl(url, 5);
        }
    }
}
