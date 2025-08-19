package com.bytedance.android.ec.adapter.api.browser;

import android.view.View;
import java.util.Set;

/* loaded from: classes12.dex */
public interface IExternalAnnieLifecycleAdapter {
    void onAttachView(View view, String str);

    void onBeforeCreateRenderData(View view);

    void onBeforeGlobalPropsInitialize();

    void onBeforeInitialPropsInitialize();

    void onBeforeJsbRegister();

    void onBeforeLynxEnvInitialize(boolean z);

    void onBeforeOpenContainer();

    void onContainerError(View view, int i, String str);

    void onContainerInitEnd();

    void onContainerInitStart();

    void onCreateRenderData(View view, Set<String> set);

    boolean onFallback(int i, String str);

    void onGlobalPropsInitialized();

    void onInitialPropsInitialized();

    void onInnerFallback(int i, String str);

    void onJsbRegistered();

    void onLoadFail(View view, String str, String str2);

    void onLoadStart(View view, boolean z);

    void onLoadSuccess(View view);

    void onLynxEnvInitialized();

    void onPrepareComponentEnd();

    void onPrepareComponentStart();

    void onPrepareInitDataEnd();

    void onPrepareInitDataStart(String str, String str2, boolean z);

    void onPrepareTemplateEnd();

    void onPrepareTemplateStart();

    void onRelease();
}
