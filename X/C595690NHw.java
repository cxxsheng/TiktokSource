package X;

import android.view.View;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.AnnieXLynxModelKt;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595690NHw implements IECAnnieXComponent {
    public final AnnieXLynxView LIZ;
    public final AnnieXLynxModel LIZIZ;

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final long getCacheModelCreatedTime() {
        return 0L;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final long getCacheWebCreatedTime() {
        return 0L;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final boolean isHitModelCache() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final boolean isHitWebCache() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void reload() {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void renderTemplate(String url, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void updateData(Map<String, ? extends Object> data, boolean z, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final View getHybridView() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final View getImplView() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent, com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void registerCrashMonitor() {
        IECAnnieXComponent.DefaultImpls.registerCrashMonitor(this);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent, com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void unRegisterCrashMonitor() {
        IECAnnieXComponent.DefaultImpls.unRegisterCrashMonitor(this);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void release() {
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent, com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void loadUrl(String str) {
        IECAnnieXComponent.DefaultImpls.loadUrl(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(data);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerAnnieXMethod(MethodFinder methodFinder) {
        Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.addCustomMethodFinder(methodFinder, 0);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            TemplateData templateDataFromMap = TemplateData.fromMap(data);
            Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
            annieXLynxView.updateGlobalProps(templateDataFromMap);
        }
    }

    public C595690NHw(AnnieXLynxView annieXLynxView, AnnieXLynxModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = annieXLynxView;
        this.LIZIZ = model;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final <T> void sendJsEvent(String event, T params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.sendEvent(event, params, true);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final void LIZ(String url, IECAnnieXLynxLifecycle.Base base) {
        Intrinsics.checkNotNullParameter(url, "url");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            C2388461IVd c2388461IVd = null;
            AnnieXLynxModel annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(this.LIZIZ, url, null, null, null, null, null, null, null, null, false, false, null, null, false, null, 32766, null);
            if (base != null) {
                c2388461IVd = new C2388461IVd(base);
            }
            annieXLynxView.load(annieXLynxModelCopy$default, null, c2388461IVd);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final void LIZIZ(byte[] bArr, C603460Nev c603460Nev) {
        if (bArr == null) {
            return;
        }
        C2388461IVd c2388461IVd = null;
        AnnieXLynxModel annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(this.LIZIZ, null, null, null, null, null, null, null, null, AnnieXLynxModelKt.toComparableByteArray(bArr), true, false, null, null, false, null, 31999, null);
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            if (c603460Nev != null) {
                c2388461IVd = new C2388461IVd(c603460Nev);
            }
            annieXLynxView.load(annieXLynxModelCopy$default, null, c2388461IVd);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        ContextProviderFactory contextProviderFactory;
        JSBridgeManager jSBridgeManager;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null && (contextProviderFactory = (ContextProviderFactory) annieXLynxView.LJIIL(ContextProviderFactory.class)) != null && (jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class)) != null) {
            jSBridgeManager.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
        ContextProviderFactory contextProviderFactory;
        JSBridgeManager jSBridgeManager;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null && (contextProviderFactory = (ContextProviderFactory) annieXLynxView.LJIIL(ContextProviderFactory.class)) != null && (jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class)) != null) {
            jSBridgeManager.registerMethod(name, provider);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final void LIZJ(String str, String str2, byte[] bArr) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2) && bArr != null) {
            AnnieXLynxModel annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(this.LIZIZ, null, null, null, null, null, null, null, null, null, true, false, new AnnieXLynxModel.SSRHydrateConfig(AnnieXLynxModelKt.toComparableByteArray(bArr), str2, TemplateData.fromString(str)), null, false, null, 30207, null);
            AnnieXLynxView annieXLynxView = this.LIZ;
            if (annieXLynxView != null) {
                annieXLynxView.renderSSRHydrate(annieXLynxModelCopy$default);
            }
        }
    }
}
