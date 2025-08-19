package X;

import android.view.View;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595700NHx implements IECAnnieXComponent {
    public final AnnieXWebKit LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final long LJ;

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final void LIZIZ(byte[] bArr, C603460Nev c603460Nev) {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final void LIZJ(String str, String str2, byte[] bArr) {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void renderTemplate(String url, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void updateData(Map<String, ? extends Object> data, boolean z, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final long getCacheModelCreatedTime() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final long getCacheWebCreatedTime() {
        return this.LJ;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final boolean isHitModelCache() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final boolean isHitWebCache() {
        return this.LIZJ;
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
    public final View getHybridView() {
        return getImplView();
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final View getImplView() {
        return this.LIZ.getWebView();
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void release() {
        this.LIZ.destroy();
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void reload() {
        this.LIZ.reload();
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent, com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    public final void loadUrl(String str) {
        IECAnnieXComponent.DefaultImpls.loadUrl(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerAnnieXMethod(MethodFinder methodFinder) {
        Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.updateGlobalProps(C5632021j.LIZIZ(data));
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent
    public final void LIZ(String url, IECAnnieXLynxLifecycle.Base base) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final <T> void sendJsEvent(String event, T params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.sendEvent(event, params);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        JSBridgeManager jSBridgeManager;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        ContextProviderFactory contextProviderFactory = this.LIZ.getContextProviderFactory();
        if (contextProviderFactory != null && (jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class)) != null) {
            jSBridgeManager.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
        JSBridgeManager jSBridgeManager;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        ContextProviderFactory contextProviderFactory = this.LIZ.getContextProviderFactory();
        if (contextProviderFactory != null && (jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class)) != null) {
            jSBridgeManager.registerMethod(name, provider);
        }
    }

    public C595700NHx(AnnieXWebKit annieXWebKitWrapper, boolean z, boolean z2, long j, long j2) {
        Intrinsics.checkNotNullParameter(annieXWebKitWrapper, "annieXWebKitWrapper");
        this.LIZ = annieXWebKitWrapper;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = j;
        this.LJ = j2;
    }
}
