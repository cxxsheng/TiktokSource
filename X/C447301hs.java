package X;

import android.webkit.WebView;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C447301hs extends AbstractC1533270ptS {
    public static final C447301hs LIZJ = new C447301hs();
    public static final Map<String, C447101hq> LIZLLL = new ConcurrentHashMap();
    public static long LJ;
    public static InterfaceC447401ht LJFF;

    @Override // X.AbstractC1533270ptS
    public final InterfaceC447401ht LIZ() {
        return LJFF;
    }

    static {
        ActivityStack.addAppBackGroundListener(new ActivityStack.OnAppBackGroundListener() { // from class: X.01hr
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                C447301hs.LIZJ.getClass();
                Task.callInBackground(new Callable() { // from class: X.01hp
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        if (System.currentTimeMillis() - C447301hs.LJ >= 100) {
                            C447301hs.LJ = System.currentTimeMillis();
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C447301hs.LIZLLL;
                            if (concurrentHashMap.size() > 20) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                                    if (((C447101hq) entry.getValue()).LIZIZ > System.currentTimeMillis()) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                Iterator it = linkedHashMap.keySet().iterator();
                                while (it.hasNext()) {
                                    ((ConcurrentHashMap) C447301hs.LIZLLL).remove(it.next());
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    @Override // X.AbstractC1533270ptS
    public final void LJ(InterfaceC447401ht interfaceC447401ht) {
        LJFF = interfaceC447401ht;
    }

    public static Object LJFF(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZLLL;
        C447101hq c447101hq = (C447101hq) concurrentHashMap.get(str);
        if (c447101hq != null) {
            if (c447101hq.LIZIZ < System.currentTimeMillis()) {
                concurrentHashMap.remove(str);
                return null;
            }
            Object obj = c447101hq.LIZ;
            if (obj != null) {
                return obj;
            }
        }
        return null;
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean canGoBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cgb:");
        Object objLIZIZ = AbstractC1533270ptS.LIZIZ(webView);
        if (objLIZIZ == null) {
            objLIZIZ = Integer.valueOf(System.identityHashCode(webView));
        }
        sb.append(objLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = (Boolean) LJFF(strRelease);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zCanGoBack = LIZLLL().canGoBack(webView);
        ((ConcurrentHashMap) LIZLLL).put(strRelease, new C447101hq(Boolean.valueOf(zCanGoBack), System.currentTimeMillis() + 100));
        return zCanGoBack;
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean goBack(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gb:");
        Object objLIZIZ = AbstractC1533270ptS.LIZIZ(webView);
        if (objLIZIZ == null) {
            objLIZIZ = Integer.valueOf(System.identityHashCode(webView));
        }
        sb.append(objLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = (Boolean) LJFF(strRelease);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zGoBack = LIZLLL().goBack(webView);
        ((ConcurrentHashMap) LIZLLL).put(strRelease, new C447101hq(Boolean.valueOf(zGoBack), System.currentTimeMillis() + 100));
        return zGoBack;
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.ILoadURLProcessorV2
    public final String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("olu:");
        sb.append(str);
        Object objLIZIZ = AbstractC1533270ptS.LIZIZ(webView);
        if (objLIZIZ == null) {
            objLIZIZ = Integer.valueOf(System.identityHashCode(webView));
        }
        sb.append(objLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        String str2 = (String) LJFF(strRelease);
        if (str2 != null) {
            return str2;
        }
        String strOnLoadUrl = LIZLLL().onLoadUrl(webView, str);
        if (strOnLoadUrl != null) {
            ((ConcurrentHashMap) LIZLLL).put(strRelease, new C447101hq(strOnLoadUrl, System.currentTimeMillis() + 100));
        }
        return strOnLoadUrl;
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("soul:");
        Object objLIZIZ = AbstractC1533270ptS.LIZIZ(webView);
        if (objLIZIZ == null) {
            objLIZIZ = Integer.valueOf(System.identityHashCode(webView));
        }
        sb.append(objLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = (Boolean) LJFF(strRelease);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zShouldOverrideUrlLoading = LIZLLL().shouldOverrideUrlLoading(webView, str);
        ((ConcurrentHashMap) LIZLLL).put(strRelease, new C447101hq(Boolean.valueOf(zShouldOverrideUrlLoading), System.currentTimeMillis() + 100));
        return zShouldOverrideUrlLoading;
    }
}
