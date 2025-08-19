package com.android.ttcjpaysdk.base.service;

import android.view.View;
import com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJLynxError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public interface ILynxCardCallbackAdapter extends ICJExternalLynxCardCallback {
    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onFallback();

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onFirstScreen(View view);

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onLoadFailed(View view, String str);

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onLoadSuccess(View view);

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onPageStart(View view, String str);

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onReceivedError(View view, String str);

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onRuntimeReady(View view);

    @Override // com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback
    void onTemplateLoaded(View view, boolean z);

    public static final class DefaultImpls {
        public static void onFallback(ILynxCardCallbackAdapter iLynxCardCallbackAdapter) {
        }

        public static void onFirstScreen(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onLoadFailed(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onLoadSuccess(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onPageStart(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onReceivedError(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onRuntimeReady(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onTemplateLoaded(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View view, boolean z) {
        }

        public static void onReceivedLynxError(ILynxCardCallbackAdapter iLynxCardCallbackAdapter, View lynxView, CJLynxError cJLynxError) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            ICJExternalLynxCardCallback.DefaultImpls.onReceivedLynxError(iLynxCardCallbackAdapter, lynxView, cJLynxError);
        }
    }
}
