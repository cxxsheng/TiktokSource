package com.bytedance.android.ad.security.adlp.res;

import X.AbstractC822500W8f;
import X.C1572190quE;
import X.C822450W8a;
import X.C822540W8j;
import X.C822550W8k;
import android.webkit.WebView;
import com.bytedance.webx.core.webview.WebViewContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AdLpSecResourceExtension extends AbstractC822500W8f<WebViewContainer> {
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 2));
    public final C822550W8k h = new C822550W8k(this);
    public final AdLpSecResourceManager i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final WebView f5257m;

    public final IAdLpSecResourceProxy LJ() {
        return (IAdLpSecResourceProxy) this.g.getValue();
    }

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        C1572190quE.LIZ("AdLpSecResourceExtension", "onCreateExtendable");
        C822450W8a extendable = (C822450W8a) LIZ();
        Intrinsics.checkExpressionValueIsNotNull(extendable, "extendable");
        C822540W8j.LIZ(extendable.getExtendableWebViewClient(), this.h);
        LJ().LIZIZ(this.f5257m);
    }

    public AdLpSecResourceExtension(AdLpSecResourceManager adLpSecResourceManager, String str, String str2, String str3, WebView webView) {
        this.i = adLpSecResourceManager;
        this.j = str;
        this.k = str2;
        this.l = str3;
        this.f5257m = webView;
    }
}
