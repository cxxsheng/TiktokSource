package X;

import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ipn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2399521Ipn implements IECAnnieLifecycle {
    public final String LIZ = "AnnieLifecycleAdapter";

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onContainerError(View view, int i, String str) {
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public boolean onFallback(int i, String str) {
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onLoadFail(View view, String str, String str2) {
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onLoadStart(View view, boolean z) {
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onLoadSuccess(View view) {
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onBeforeGlobalPropsInitialize() {
        C1032090cr6.LIZ(this.LIZ, "onBeforeGlobalPropsInitialize");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onBeforeInitialPropsInitialize() {
        C1032090cr6.LIZ(this.LIZ, "onBeforeInitialPropsInitialize");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onBeforeJsbRegister() {
        C1032090cr6.LIZ(this.LIZ, "onBeforeJsbRegister");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onBeforeOpenContainer() {
        C1032090cr6.LIZ(this.LIZ, "onBeforeOpenContainer");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onContainerInitEnd() {
        C1032090cr6.LIZ(this.LIZ, "onContainerInitEnd");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onContainerInitStart() {
        C1032090cr6.LIZ(this.LIZ, "onContainerInitStart");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onGlobalPropsInitialized() {
        C1032090cr6.LIZ(this.LIZ, "onGlobalPropsInitialized");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onInitialPropsInitialized() {
        C1032090cr6.LIZ(this.LIZ, "onInitialPropsInitialized");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onJsbRegistered() {
        C1032090cr6.LIZ(this.LIZ, "onJsbRegistered");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onLynxEnvInitialized() {
        C1032090cr6.LIZ(this.LIZ, "onLynxEnvInitialized");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onPrepareComponentEnd() {
        C1032090cr6.LIZ(this.LIZ, "onPrepareComponentEnd");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onPrepareComponentStart() {
        C1032090cr6.LIZ(this.LIZ, "onPrepareComponentStart");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onPrepareInitDataEnd() {
        C1032090cr6.LIZ(this.LIZ, "onPrepareInitDataEnd");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onPrepareTemplateEnd() {
        C1032090cr6.LIZ(this.LIZ, "onPrepareTemplateEnd");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onPrepareTemplateStart() {
        C1032090cr6.LIZ(this.LIZ, "onPrepareTemplateStart");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onRelease() {
        C1032090cr6.LIZ(this.LIZ, "onRelease");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onBeforeLynxEnvInitialize(boolean z) {
        C1032090cr6.LIZ(this.LIZ, "onBeforeLynxEnvInitialize");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onBeforeCreateRenderData(View hybridView) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        C1032090cr6.LIZ(this.LIZ, "onBeforeCreateRenderData");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onAttachView(View view, String hybridType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        C1032090cr6.LIZ(this.LIZ, "onAttachView");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onCreateRenderData(View hybridView, Set<String> stateKeys) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
        C1032090cr6.LIZ(this.LIZ, "onCreateRenderData");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onInnerFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInnerFallback errorCode=");
        sb.append(i);
        sb.append(" errorMessage=");
        sb.append(errorMessage);
        C1032090cr6.LIZ(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
    public void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepareInitDataStart fallbaclUrl=");
        sb.append(fallbackUrl);
        sb.append(" isFallback=");
        sb.append(z);
        C1032090cr6.LIZ(str, StringBuilderCache.release(sb));
    }
}
