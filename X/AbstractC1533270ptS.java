package X;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ptS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1533270ptS implements IWebApiProcessorV2 {
    public static final Map<View, InterfaceC1533320ptX> LIZIZ = new ConcurrentHashMap();
    public InterfaceC447401ht LIZ = C1533330ptY.LIZJ;

    public InterfaceC447401ht LIZ() {
        return this.LIZ;
    }

    public final AbstractC1533270ptS LIZLLL() {
        AbstractC1533270ptS abstractC1533270ptS;
        InterfaceC447401ht interfaceC447401htLIZ = LIZ();
        if (!(interfaceC447401htLIZ instanceof AbstractC1533270ptS) || (abstractC1533270ptS = (AbstractC1533270ptS) interfaceC447401htLIZ) == null) {
            return C1533330ptY.LIZJ;
        }
        return abstractC1533270ptS;
    }

    public void LJ(InterfaceC447401ht interfaceC447401ht) {
        this.LIZ = interfaceC447401ht;
    }

    public static String LIZIZ(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        InterfaceC1533320ptX interfaceC1533320ptX = (InterfaceC1533320ptX) ((ConcurrentHashMap) LIZIZ).get(webView);
        if (interfaceC1533320ptX != null) {
            return interfaceC1533320ptX.LIZLLL();
        }
        return null;
    }

    public static InterfaceC1533320ptX LIZJ(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        InterfaceC1533320ptX interfaceC1533320ptX = (InterfaceC1533320ptX) ((ConcurrentHashMap) LIZIZ).get(webView);
        if (interfaceC1533320ptX == null) {
            return C1533310ptW.LIZIZ;
        }
        return interfaceC1533320ptX;
    }

    @Override // com.bytedance.ies.security.processor.IWebApiProcessorV2
    public boolean canGoBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (Intrinsics.areEqual(LIZLLL(), C1533330ptY.LIZJ)) {
            return true;
        }
        return LIZLLL().canGoBack(webView);
    }

    @Override // com.bytedance.ies.security.processor.IWebApiProcessorV2
    public boolean goBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (Intrinsics.areEqual(LIZLLL(), C1533330ptY.LIZJ)) {
            return false;
        }
        return LIZLLL().goBack(webView);
    }

    @Override // com.bytedance.ies.security.processor.ILoadURLProcessorV2
    public String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!Intrinsics.areEqual(LIZLLL(), C1533330ptY.LIZJ)) {
            return LIZLLL().onLoadUrl(webView, str);
        }
        return str;
    }

    @Override // com.bytedance.ies.security.processor.IWebApiProcessorV2
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (Intrinsics.areEqual(LIZLLL(), C1533330ptY.LIZJ)) {
            return false;
        }
        return LIZLLL().shouldOverrideUrlLoading(webView, str);
    }
}
