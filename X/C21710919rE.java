package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19rE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21710919rE implements InvocationHandler {
    public final C19829212bP a;
    public final ConcurrentHashMap<String, C19828912bM> b = new ConcurrentHashMap<>();

    public C21710919rE(C19829212bP c19829212bP) {
        this.a = c19829212bP;
    }

    public final void LIZ(String str, C19828912bM c19828912bM) {
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getHost());
            sb.append(uri.getPath());
            sb.append("?");
            sb.append(uri.getQuery());
            this.b.put(StringBuilderCache.release(sb), c19828912bM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.19rM] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        IWebViewExtension.TTSafeBrowsingListener tTSafeBrowsingListener;
        String string;
        Map map = (Map) objArr[2];
        Object[] objArr2 = (Object[]) map.get("args");
        Object obj2 = map.get("name");
        if ("loadUrl".equals(obj2)) {
            WebView webView = (WebView) objArr2[0];
            String str = (String) objArr2[1];
            if (C21711019rF.LIZ(webView, str)) {
                this.a.LIZIZ(str);
            }
            return null;
        }
        if ("reload".equals(obj2)) {
            WebView webView2 = (WebView) objArr2[0];
            if (C21711019rF.LIZ(webView2, webView2.getUrl())) {
                this.a.LIZIZ(webView2.getUrl());
            }
            return null;
        }
        if ("shouldOverrideUrlLoading".equals(obj2)) {
            WebView webView3 = (WebView) objArr2[0];
            Object obj3 = objArr2[1];
            if (obj3 instanceof WebResourceRequest) {
                string = ((WebResourceRequest) obj3).getUrl().toString();
            } else {
                string = null;
            }
            if (C21711019rF.LIZ(webView3, string)) {
                this.a.LIZIZ(string);
            }
            return null;
        }
        "shouldInterceptRequest".equals(obj2);
        if ("onPageStarted".equals(obj2)) {
            WebView webView4 = (WebView) objArr2[0];
            final String str2 = (String) objArr2[1];
            if (C21711019rF.LIZ != null && (tTSafeBrowsingListener = C21711019rF.LIZ.get(webView4)) != 0 && !TextUtils.isEmpty(str2)) {
                Uri uri = Uri.parse(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append(uri.getPath());
                sb.append("?");
                sb.append(uri.getQuery());
                C19828912bM c19828912bMRemove = this.b.remove(StringBuilderCache.release(sb));
                if (c19828912bMRemove != null && c19828912bMRemove.LIZ()) {
                    tTSafeBrowsingListener.onSDKSafeBrowsingHit(webView4, str2, new Object() { // from class: X.19rM
                    }, new ValueCallback() { // from class: X.19rK
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj4) {
                            C21710919rE c21710919rE = this.LIZ;
                            String str3 = str2;
                            c21710919rE.getClass();
                            if (((String) obj4).equals("safebrowsing_proceed")) {
                                c21710919rE.a.LJ(str3);
                            }
                        }
                    });
                }
            }
        }
        return null;
    }
}
