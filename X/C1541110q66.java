package X;

import android.app.Activity;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1541110q66 extends BaseWebGlobalConfigService {
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IJavascriptInterfaceDelegate createJavascriptInterfaceDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        InterfaceC1543700qAH interfaceC1543700qAH = (InterfaceC1543700qAH) providerFactory.provideInstance(InterfaceC1543700qAH.class);
        if (interfaceC1543700qAH != null) {
            interfaceC1543700qAH.LJ();
        }
        return super.createJavascriptInterfaceDelegate(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        AbstractC1543270q9a abstractC1543270q9a;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(InterfaceC1541530q6m.class);
        Activity activity = null;
        if ((objProvideInstance instanceof AbstractC1543270q9a) && (abstractC1543270q9a = (AbstractC1543270q9a) objProvideInstance) != null) {
            activity = abstractC1543270q9a.K;
        }
        return new C1544710qBu(providerFactory, activity);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebJsBridgeConfig provideWebJsBridgeConfig(final ContextProviderFactory providerFactory) {
        List<IBridgeMethod> listCreateBridges;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        InterfaceC1512600pM7 interfaceC1512600pM7 = (InterfaceC1512600pM7) providerFactory.provideInstance(InterfaceC1512600pM7.class);
        if (interfaceC1512600pM7 != null && (listCreateBridges = interfaceC1512600pM7.createBridges(providerFactory)) != null && (!listCreateBridges.isEmpty())) {
            for (IBridgeMethod iBridgeMethod : listCreateBridges) {
                if (iBridgeMethod.getAccess() == IBridgeMethod.Access.PUBLIC) {
                    arrayList.add(iBridgeMethod.getName());
                } else if (iBridgeMethod.getAccess() == IBridgeMethod.Access.PROTECT) {
                    arrayList2.add(iBridgeMethod.getName());
                }
            }
        }
        return new BaseWebJsBridgeConfig() { // from class: X.0pa0
            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final String jsObjectName() {
                return "ToutiaoJSBridge";
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final Boolean jsBridgeDebug() {
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend != null) {
                    return Boolean.valueOf(iHostContextDepend.isDebuggable());
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getIgnoreGeckoSafeHost() {
                C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                if (c1542440q8F != null) {
                    return c1542440q8F.LJIJJ();
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getProtectedFunc() {
                arrayList2.add("isAppInstall");
                arrayList2.add("openBrowser");
                arrayList2.add("fetch");
                return arrayList2;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getSafeHost() {
                C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                if (c1542440q8F != null) {
                    return c1542440q8F.LJJI();
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final Map<Authenticator, AuthPriority> addCustomAuthenticator() {
                Boolean boolValueOf;
                InterfaceC1521160pZv interfaceC1521160pZv;
                C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                if (c1542440q8F != null) {
                    boolValueOf = Boolean.valueOf(c1542440q8F.LJIIIIZZ());
                } else {
                    boolValueOf = null;
                }
                if (!C0KXG.LIZ(boolValueOf) || (interfaceC1521160pZv = C1542390q8A.LIZ.LIZ().LJ) == null) {
                    return null;
                }
                return interfaceC1521160pZv.LIZ(providerFactory);
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getPublicFunc() {
                arrayList.add("appInfo");
                arrayList.add("userInfo");
                arrayList.add("close");
                arrayList.add("showToast");
                arrayList.add("adInfo");
                arrayList.add("ad.adInfo");
                arrayList.add("ad.appInfo");
                arrayList.add("ad.sendLog");
                return arrayList;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01de A[PHI: r7
      0x01de: PHI (r7v12 java.lang.String) = (r7v11 java.lang.String), (r7v16 java.lang.String) binds: [B:64:0x0141, B:69:0x01dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fc  */
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applySettings(android.webkit.WebSettings r13, android.webkit.WebView r14, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r15) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1541110q66.applySettings(android.webkit.WebSettings, android.webkit.WebView, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }
}
