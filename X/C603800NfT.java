package X;

import android.view.View;
import com.bytedance.android.ec.adapter.api.browser.IExternalAnnieComponent;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0NfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603800NfT implements IECLiveHybridComponent {
    public final View LIZ;
    public final /* synthetic */ Ref.ObjectRef<IExternalAnnieComponent> LIZIZ;

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final View getImplView() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerCrashMonitor() {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void reload() {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void unRegisterCrashMonitor() {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void updateData(Map<String, ? extends Object> data, boolean z, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final View getHybridView() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void release() {
        this.LIZIZ.element.release();
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerAnnieXMethod(MethodFinder methodFinder) {
        Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.element.updateData(data);
    }

    public C603800NfT(Ref.ObjectRef<IExternalAnnieComponent> objectRef) {
        this.LIZIZ = objectRef;
        View hybridView = objectRef.element.getHybridView();
        Intrinsics.checkNotNull(hybridView);
        this.LIZ = hybridView;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void renderTemplate(String url, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZIZ.element.load(url, map);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZIZ.element.registerMethod(name, method);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final <T> void sendJsEvent(String event, T params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.element.sendJsEvent(event, params);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZIZ.element.registerMethod(name, provider);
    }
}
