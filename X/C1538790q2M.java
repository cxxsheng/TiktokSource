package X;

import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.resource.AnnieResType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538790q2M extends CommonLifecycle {
    public final InterfaceC1538840q2R LIZ;
    public final List<? extends CommonLifecycle> LIZIZ;

    public C1538790q2M() {
        this(null);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeGlobalPropsInitialize() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeGlobalPropsInitialize();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeGlobalPropsInitialize();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeInitialPropsInitialize() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeInitialPropsInitialize();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeInitialPropsInitialize();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeJsbRegister() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeJsbRegister();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeJsbRegister();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeOpenContainer() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeOpenContainer();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeOpenContainer();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onCardLoadStart() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onCardLoadStart();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onCardLoadStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerInitEnd() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onContainerInitEnd();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onContainerInitEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerInitStart() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onContainerInitStart();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onContainerInitStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onEngineLoadEnd() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onEngineLoadEnd();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onEngineLoadEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onEngineLoadStart() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onEngineLoadStart();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onEngineLoadStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onGlobalPropsInitialized() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onGlobalPropsInitialized();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onGlobalPropsInitialized();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInitialPropsInitialized() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onInitialPropsInitialized();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onInitialPropsInitialized();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onJsbRegistered() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onJsbRegistered();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onJsbRegistered();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLynxEnvInitialized() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLynxEnvInitialized();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onLynxEnvInitialized();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLynxFirstScreen() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLynxFirstScreen();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onLynxFirstScreen();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareComponentEnd() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareComponentEnd();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareComponentEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareComponentStart() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareComponentStart();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareComponentStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareInitDataEnd() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareInitDataEnd();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareInitDataEnd();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareTemplateStart() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareTemplateStart();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareTemplateStart();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onRelease() {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onRelease();
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onRelease();
        }
    }

    public C1538790q2M(InterfaceC1538840q2R interfaceC1538840q2R) {
        this.LIZ = interfaceC1538840q2R;
        this.LIZIZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJJIIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onAttachedToWindow(String str) {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onAttachedToWindow(str);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onAttachedToWindow(str);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeLynxEnvInitialize(boolean z) {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeLynxEnvInitialize(z);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeLynxEnvInitialize(z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadSuccess(View view) {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLoadSuccess(view);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onLoadSuccess(view);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareTemplateEnd(boolean z) {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareTemplateEnd(z);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareTemplateEnd(z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeCreateRenderData(View hybridView) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeCreateRenderData(hybridView);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeCreateRenderData(hybridView);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInit(C1538300q1Z annieContext) {
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onInit(annieContext);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onInit(annieContext);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadStart(View view, boolean z) {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLoadStart(view, z);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onLoadStart(view, z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onCreateRenderData(hybridView, stateKeys);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onCreateRenderData(hybridView, stateKeys);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final boolean onFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onFallback(i, errorMessage);
        }
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            return interfaceC1538840q2R.onFallback(i, errorMessage);
        }
        return super.onFallback(i, errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInnerFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onInnerFallback(i, errorMessage);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onInnerFallback(i, errorMessage);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareTemplateEnd(boolean z, String resFrom) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareTemplateEnd(z, resFrom);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareTemplateEnd(z, resFrom);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadFail(View view, String str, String str2) {
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLoadFail(view, str, str2);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onLoadFail(view, str, str2);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onAttachView(view, hybridType, str);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onAttachView(view, hybridType, str);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerError(View view, int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onContainerError(view, i, errorMessage);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onContainerError(view, i, errorMessage);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareInitDataStart(scheme, fallbackUrl, z);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onPrepareInitDataStart(scheme, fallbackUrl, z);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeLoadRequest(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onBeforeLoadRequest(url, resType, type, map);
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((CommonLifecycle) it.next()).onBeforeLoadRequest(url, resType, type, map);
        }
    }
}
