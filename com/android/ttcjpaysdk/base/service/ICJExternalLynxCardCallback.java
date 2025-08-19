package com.android.ttcjpaysdk.base.service;

import android.view.View;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJLynxError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public interface ICJExternalLynxCardCallback {

    public static final class DefaultImpls {
        public static void onReceivedLynxError(ICJExternalLynxCardCallback iCJExternalLynxCardCallback, View lynxView, CJLynxError cJLynxError) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }
    }

    void onFallback();

    void onFirstScreen(View view);

    void onLoadFailed(View view, String str);

    void onLoadSuccess(View view);

    void onPageStart(View view, String str);

    void onReceivedError(View view, String str);

    void onReceivedLynxError(View view, CJLynxError cJLynxError);

    void onRuntimeReady(View view);

    void onTemplateLoaded(View view, boolean z);
}
