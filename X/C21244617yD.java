package X;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.resource.AnnieResType;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.17yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21244617yD extends CommonLifecycle {
    public final C21244517yC LIZ;

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeGlobalPropsInitialize() {
        this.LIZ.LJIILJJIL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeInitialPropsInitialize() {
        this.LIZ.LJIILLIIL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeJsbRegister() {
        this.LIZ.LJIIL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeOpenContainer() {
        this.LIZ.LIZIZ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onCardLoadStart() {
        this.LIZ.LJIJ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerInitEnd() {
        this.LIZ.LIZLLL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerInitStart() {
        this.LIZ.LIZJ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onEngineLoadEnd() {
        this.LIZ.LJIJJ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onEngineLoadStart() {
        this.LIZ.LJIJI.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onGlobalPropsInitialized() {
        this.LIZ.LJIILL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInitialPropsInitialized() {
        this.LIZ.LJIIZILJ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onJsbRegistered() {
        this.LIZ.LJIILIIL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLynxEnvInitialized() {
        this.LIZ.LJIIJJI.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareComponentEnd() {
        this.LIZ.LJIIIZ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareComponentStart() {
        this.LIZ.LJIIIIZZ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareInitDataEnd() {
        this.LIZ.LJFF.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareTemplateStart() {
        this.LIZ.LJIL.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onRelease() {
        this.LIZ.LJJIIZ.LIZIZ();
    }

    public C21244617yD(C21244517yC model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInit(C1538300q1Z annieContext) {
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        this.LIZ.LIZ.LIZIZ();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadSuccess(View view) {
        this.LIZ.LJJIII.LIZJ(view);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeCreateRenderData(View hybridView) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        this.LIZ.LJI.LIZJ(hybridView);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeLynxEnvInitialize(boolean z) {
        this.LIZ.LJIIJ.LIZJ(Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
        this.LIZ.LJII.LIZJ(hybridView, stateKeys);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInnerFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.LIZ.LJJII.LIZJ(Integer.valueOf(i), errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadStart(View view, boolean z) {
        this.LIZ.LJJIFFI.LIZJ(view, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareTemplateEnd(boolean z, String resFrom) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        this.LIZ.LJJ.LIZJ(Boolean.valueOf(z), resFrom);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final boolean onFallback(int i, String errorMessage) {
        Sequence<Boolean> sequenceLIZLLL;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        C972850bJY<Boolean, Function2<Integer, String, Boolean>> c972850bJY = this.LIZ.LJJIIJZLJL;
        if (c972850bJY.LIZ.size() <= 0 || (sequenceLIZLLL = c972850bJY.LIZLLL(new Object[]{Integer.valueOf(i), errorMessage})) == null) {
            return false;
        }
        Iterator<Boolean> it = sequenceLIZLLL.iterator();
        if (it.hasNext()) {
            Boolean next = it.next();
            while (it.hasNext()) {
                boolean zBooleanValue = it.next().booleanValue();
                next.booleanValue();
                next = Boolean.valueOf(zBooleanValue);
            }
            return next.booleanValue();
        }
        throw new UnsupportedOperationException("Empty sequence can't be reduced.");
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerError(View view, int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.LIZ.LJJI.LIZJ(view, Integer.valueOf(i), errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadFail(View view, String str, String str2) {
        this.LIZ.LJJIIJ.LIZJ(view, str, str2);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        this.LIZ.LJIJJLI.LIZJ(view, C1546320qEV.LIZ(hybridType), str);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        this.LIZ.LJ.LIZJ(scheme, fallbackUrl, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onBeforeLoadRequest(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.LJJIIZI.LIZJ(url, resType, C1546320qEV.LIZ(type), map);
    }
}
