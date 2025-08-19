package com.bytedance.android.ec.adapter.api.browser;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IExternalHybridServiceAdapter {

    public static final class DefaultImpls {
    }

    IOuterAnnieCardComponentAdapter createAnnieCardComponent(Context context, Uri uri, IOuterAnnieCardCallbackAdapter iOuterAnnieCardCallbackAdapter);

    IExternalAnnieComponent createAnnieComponent(Context context, String str, IExternalAnnieLifecycleAdapter iExternalAnnieLifecycleAdapter);

    IExternalLynxComponentAdapter createLynxComponent(Activity activity, String str, IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter, boolean z);

    IExternalLiveHybridComponentAdapter createWebViewRecord(Activity activity, String str, IExternalLiveWebCallbackAdapter iExternalLiveWebCallbackAdapter, boolean z);

    void enqueueEvent(String str, JSONObject jSONObject);

    IExternalJsBridgeMethodInjectorAdapter getExternalJsBridgeMethodInjectorAdapter();

    boolean initAnnie();

    boolean initAnnieXCardLiveEnv();

    boolean isAnnieInit();

    void preloadResourceForLynx(String str, boolean z);

    void prerenderAnnieWithSchema(Context context, String str, String str2, Integer num, String str3, IExternalAnnieOnPrerenderCallback iExternalAnnieOnPrerenderCallback);

    JSONObject readGeckoFromChannel(String str, String str2, String str3);

    void releasePrerender(String str, String str2);

    <T> void sendEventToAllJsBridges(String str, T t2);

    String tranceUrlToGeckoUrl(String str, String str2, String str3);
}
