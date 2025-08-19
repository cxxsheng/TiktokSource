package X;

import Y.ACallableS397S0100000_10;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import bolts.Task;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ptR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533260ptR extends AbstractC1533270ptS {
    public static final C1533260ptR LIZJ = new C1533260ptR();
    public static InterfaceC447401ht LIZLLL;

    @Override // X.AbstractC1533270ptS
    public final InterfaceC447401ht LIZ() {
        return LIZLLL;
    }

    @Override // X.AbstractC1533270ptS
    public final void LJ(InterfaceC447401ht interfaceC447401ht) {
        LIZLLL = interfaceC447401ht;
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean canGoBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform() || LJFF(webView)) {
            return true;
        }
        return LIZLLL().canGoBack(webView);
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean goBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform() || LJFF(webView)) {
            return false;
        }
        return LIZLLL().goBack(webView);
    }

    public static boolean LJFF(WebView webView) {
        Context context;
        Activity activity;
        if (webView.getContext() instanceof MutableContextWrapper) {
            Context context2 = webView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.content.MutableContextWrapper");
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = webView.getContext();
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform() || TextUtils.isEmpty(str) || LJFF(webView)) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return false;
        }
        return LIZLLL().shouldOverrideUrlLoading(webView, str);
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.ILoadURLProcessorV2
    public final String onLoadUrl(WebView webView, String str) {
        Object context;
        String stringExtra;
        String stringExtra2;
        SSWebView sSWebView;
        String secLinkScene;
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform() && !TextUtils.isEmpty(str) && !LJFF(webView)) {
            Intrinsics.checkNotNull(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || SecLinkServiceImpl.LJIIJJI().LIZ(str)) {
                return str;
            }
            if (webView instanceof InterfaceC1533320ptX) {
                context = webView;
            } else {
                if (webView.getContext() instanceof MutableContextWrapper) {
                    Context context2 = webView.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.content.MutableContextWrapper");
                    context = ((ContextWrapper) context2).getBaseContext();
                } else {
                    context = webView.getContext();
                }
                if (context == null || !(context instanceof InterfaceC1533320ptX)) {
                    if ((webView instanceof SSWebView) && (sSWebView = (SSWebView) webView) != null && (secLinkScene = sSWebView.getSecLinkScene()) != null) {
                        context = new C1533310ptW(secLinkScene);
                    } else if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        Intent intent = activity.getIntent();
                        if (intent != null && (stringExtra2 = intent.getStringExtra("rn_scene")) != null) {
                            context = new C1533310ptW(stringExtra2);
                        } else {
                            Intent intent2 = activity.getIntent();
                            if (intent2 != null && (stringExtra = intent2.getStringExtra("sec_link_scene")) != null) {
                                context = new C1533310ptW(stringExtra);
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("scene:");
                                sb.append(context.getClass().getSimpleName());
                                String strRelease = StringBuilderCache.release(sb);
                                LIZJ.getClass();
                                Task.callInBackground(new ACallableS397S0100000_10(webView, 22));
                                context = new C1533310ptW(strRelease);
                            }
                        }
                    } else {
                        Task.callInBackground(new ACallableS397S0100000_10(webView, 22));
                        context = new C1533310ptW("default");
                    }
                }
            }
            webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0ptV
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    v.removeOnAttachStateChangeListener(this);
                    ((ConcurrentHashMap) AbstractC1533270ptS.LIZIZ).remove(v);
                }
            });
            ((ConcurrentHashMap) AbstractC1533270ptS.LIZIZ).put(webView, context);
            return LIZLLL().onLoadUrl(webView, str);
        }
        return str;
    }
}
