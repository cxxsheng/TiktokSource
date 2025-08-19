package X;

import android.webkit.WebView;
import com.bytedance.ies.security.processor.AbstractApiProcessor;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525350pgg extends AbstractApiProcessor {
    public static final C1525350pgg LIZ = new C1525350pgg();

    @Override // X.InterfaceC1525320pgd
    public final InterfaceC1525320pgd getChain() {
        return null;
    }

    @Override // com.bytedance.ies.security.processor.AbstractApiProcessor, com.bytedance.ies.security.processor.ILoadURLProcessor
    public final String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            str = C1533240ptP.LIZJ.onLoadUrl(webView, str);
        }
        return super.onLoadUrl(webView, str);
    }

    @Override // com.bytedance.ies.security.processor.AbstractApiProcessor, X.InterfaceC1525310pgc
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            return C1533240ptP.LIZJ.shouldOverrideUrlLoading(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    @Override // com.bytedance.ies.security.processor.AbstractApiProcessor, X.InterfaceC1525290pga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair LIZ(com.lynx.tasm.LynxView r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525350pgg.LIZ(com.lynx.tasm.LynxView, java.lang.String):kotlin.Pair");
    }
}
