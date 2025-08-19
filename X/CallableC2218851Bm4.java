package X;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.1Bm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class CallableC2218851Bm4<V> implements Callable {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ SearchWebGlobalConfigService b;
    public final /* synthetic */ TTWebViewExtension c;
    public final /* synthetic */ Map<String, String> d;

    public CallableC2218851Bm4(SearchWebGlobalConfigService searchWebGlobalConfigService, WebView webView, TTWebViewExtension tTWebViewExtension, Map map) {
        this.a = webView;
        this.b = searchWebGlobalConfigService;
        this.c = tTWebViewExtension;
        this.d = map;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Activity activity;
        Context contextLIZ = C0YDK.LIZ(this.a);
        if ((contextLIZ instanceof FragmentActivity) && (activity = (Activity) contextLIZ) != null && !activity.isFinishing() && !activity.isDestroyed()) {
            this.b.d = new C2219021BmL(this.a, this.c);
            this.b.e = new C2218981BmH(this.d);
            SearchWebGlobalConfigService searchWebGlobalConfigService = this.b;
            C2219021BmL c2219021BmL = searchWebGlobalConfigService.d;
            if (c2219021BmL != null) {
                C2218981BmH c2218981BmH = searchWebGlobalConfigService.e;
                C1181120gjT.LIZ("PClassify", "registerResultListener");
                ((ArrayList) c2219021BmL.p).add(c2218981BmH);
            }
        }
        return Unit.INSTANCE;
    }
}
