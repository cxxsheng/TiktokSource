package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.web.IGlobalPropsHandler;
import com.bytedance.ies.bullet.service.webkit.InjectData;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ph4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525590ph4 implements IGlobalPropsHandler {
    public String LIZ;
    public ContextProviderFactory LIZIZ;

    @Override // com.bytedance.ies.bullet.service.base.web.IGlobalPropsHandler
    public final void LIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.LIZIZ = contextProviderFactory;
    }

    public C1525590ph4(WebKitService webKitService) {
        Intrinsics.checkNotNullParameter(webKitService, "webKitService");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IGlobalPropsHandler
    public final void updateGlobalProps(Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        if (globalProps.isEmpty()) {
            this.LIZ = null;
        } else {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(globalProps));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IGlobalPropsHandler
    public final void injectGlobalProps(WebView webView) {
        InjectData injectData;
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (this.LIZ == null) {
            return;
        }
        Object tag = webView.getTag(R.id.nwu);
        if (tag == null) {
            ContextProviderFactory contextProviderFactory = this.LIZIZ;
            if (contextProviderFactory != null && (injectData = (InjectData) contextProviderFactory.provideInstance(InjectData.class)) != null) {
                String str = this.LIZ;
                if (str == null) {
                    str = "{}";
                }
                injectData.LIZ = str;
            } else {
                injectData = new InjectData(this.LIZ, 6);
            }
            webView.getSettings().setJavaScriptEnabled(true);
            webView.addJavascriptInterface(injectData, "__globalprops");
            webView.setTag(R.id.nwu, injectData);
            BulletLogger.INSTANCE.printLog("injectGlobalProps:successfully set", LogLevel.D, "XWebKit");
            return;
        }
        if (!(tag instanceof InjectData)) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("injectGlobalProps:type mismatch, current type is ");
            sb.append(tag.getClass());
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "XWebKit");
            return;
        }
        BulletLogger.INSTANCE.printLog("injectGlobalProps:already set", LogLevel.D, "XWebKit");
        String globalProps = this.LIZ;
        Intrinsics.checkNotNull(globalProps);
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        ((InjectData) tag).LIZ = globalProps;
    }
}
