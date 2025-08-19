package X;

import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.CustomWebSettings;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.IWebSecureDelegate;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514770pPc {
    public static final Object LIZ = new Object();
    public static final C1514760pPb LIZIZ = new BaseLynxGlobalConfigService() { // from class: X.0pPb
        public static ILynxGlobalConfigService LJJLIIIJLLLLLLLZ() {
            return (ILynxGlobalConfigService) ServiceCenter.Companion.instance().get(ILynxGlobalConfigService.class);
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
        public final List<Class<? extends ISchemaModel>> getExtraModelType() {
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.getExtraModelType();
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
        public final Class<? extends ISchemaModel> getModelType() {
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.getModelType();
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
        public final List<?> createBehaviors(ContextProviderFactory providerFactory) {
            List<?> listCreateBehaviors;
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ == null || (listCreateBehaviors = iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.createBehaviors(providerFactory)) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listCreateBehaviors;
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
        public final ILynxClientDelegate createGlobalClientDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.createGlobalClientDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
        public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.createKitViewLifecycleDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
        public final List<?> createLynxModule(ContextProviderFactory providerFactory) {
            List<?> listCreateLynxModule;
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ == null || (listCreateLynxModule = iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.createLynxModule(providerFactory)) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listCreateLynxModule;
        }

        @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
        public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) {
            Map<String, Object> constants;
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ILynxGlobalConfigService iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ != null && (constants = iLynxGlobalConfigServiceLJJLIIIJLLLLLLLZ.getConstants(providerFactory)) != null) {
                linkedHashMap.putAll(constants);
            }
            linkedHashMap.put("webcast_sdk_version", Integer.valueOf(C468020IGv.LIZ));
            return linkedHashMap;
        }
    };
    public static final C1514780pPd LIZJ = new BaseWebGlobalConfigService() { // from class: X.0pPd
        public static IWebGlobalConfigService LJJLIIIJLLLLLLLZ() {
            return (IWebGlobalConfigService) ServiceCenter.Companion.instance().get(IWebGlobalConfigService.class);
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
        public final List<Class<? extends ISchemaModel>> getExtraModelType() {
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.getExtraModelType();
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
        public final Class<? extends ISchemaModel> getModelType() {
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.getModelType();
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final CustomWebSettings createCustomSettings(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createCustomSettings(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final IJavascriptInterfaceDelegate createJavascriptInterfaceDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createJavascriptInterfaceDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
        public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createKitViewLifecycleDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createWebChromeClientDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final IWebSecureDelegate createWebSecureDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createWebSecureDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createWebViewClientDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.createWebViewLoadUrlInterceptorDelegate(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final IWebJsBridgeConfig provideWebJsBridgeConfig(ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                return iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.provideWebJsBridgeConfig(providerFactory);
            }
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
        public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) {
            Map<String, Object> constants;
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null && (constants = iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.getConstants(providerFactory)) != null) {
                linkedHashMap.putAll(constants);
            }
            linkedHashMap.put("webcast_sdk_version", Integer.valueOf(C468020IGv.LIZ));
            return linkedHashMap;
        }

        @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
        public final void applySettings(WebSettings settings, WebView webView, ContextProviderFactory providerFactory) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
            IWebGlobalConfigService iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            if (iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ != null) {
                iWebGlobalConfigServiceLJJLIIIJLLLLLLLZ.applySettings(settings, webView, providerFactory);
            }
        }
    };

    public static void LIZ(IBDXBridgeContext bridgeContext, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
