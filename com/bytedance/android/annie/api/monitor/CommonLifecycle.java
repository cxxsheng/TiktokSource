package com.bytedance.android.annie.api.monitor;

import X.C1538300q1Z;
import X.InterfaceC1538840q2R;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class CommonLifecycle implements InterfaceC1538840q2R {
    public boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
        return true;
    }

    @Override // X.InterfaceC1538840q2R
    public void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
    }

    @Override // X.InterfaceC1538840q2R
    public /* bridge */ /* synthetic */ void onAttachedToWindow(String str) {
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeCreateRenderData(View hybridView) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeGlobalPropsInitialize() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeInitialPropsInitialize() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeJsbRegister() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeLoadRequest(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeLynxEnvInitialize(boolean z) {
    }

    @Override // X.InterfaceC1538840q2R
    public void onBeforeOpenContainer() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onCardLoadStart() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onContainerError(View view, int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
    }

    @Override // X.InterfaceC1538840q2R
    public void onContainerInitEnd() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onContainerInitStart() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onCreateRenderData(View hybridView, Set<String> stateKeys) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
    }

    @Override // X.InterfaceC1538840q2R
    public void onEngineLoadEnd() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onEngineLoadStart() {
    }

    @Override // X.InterfaceC1538840q2R
    public boolean onFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return false;
    }

    @Override // X.InterfaceC1538840q2R
    public void onGlobalPropsInitialized() {
    }

    public void onHybridCardParseSchemaSuccess(Uri uri, Object obj) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // X.InterfaceC1538840q2R
    public void onInit(C1538300q1Z annieContext) {
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
    }

    @Override // X.InterfaceC1538840q2R
    public void onInitialPropsInitialized() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onInnerFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
    }

    @Override // X.InterfaceC1538840q2R
    public void onJsbRegistered() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onLoadFail(View view, String str, String str2) {
    }

    @Override // X.InterfaceC1538840q2R
    public void onLoadStart(View view, boolean z) {
    }

    @Override // X.InterfaceC1538840q2R
    public void onLoadSuccess(View view) {
    }

    @Override // X.InterfaceC1538840q2R
    public void onLynxEnvInitialized() {
    }

    @Override // X.InterfaceC1538840q2R
    public /* bridge */ /* synthetic */ void onLynxFirstScreen() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareComponentEnd() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareComponentStart() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareInitDataEnd() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareTemplateEnd(boolean z) {
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareTemplateEnd(boolean z, String resFrom) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
    }

    @Override // X.InterfaceC1538840q2R
    public void onPrepareTemplateStart() {
    }

    @Override // X.InterfaceC1538840q2R
    public void onRelease() {
    }
}
