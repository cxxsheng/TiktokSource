package com.android.ttcjpaysdk.container.base.lifecycle;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.caijing.sdk.infra.base.api.hybridkit.ContainerErrorType;
import com.bytedance.caijing.sdk.infra.base.api.hybridkit.ContainerType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public interface ILifecycleEngine extends IPayCustomWebViewClient {

    public static final class DefaultImpls {
        public static void onClearContext(ILifecycleEngine iLifecycleEngine) {
        }

        public static void onDestroy(ILifecycleEngine iLifecycleEngine) {
        }

        public static void onLoadFailed(ILifecycleEngine iLifecycleEngine, ContainerErrorType type, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(type, "type");
        }

        public static void onLoadFailed(ILifecycleEngine iLifecycleEngine, String url, int i, String errorMsg) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        }

        public static void onLoadFinish(ILifecycleEngine iLifecycleEngine) {
        }

        public static void onPostKitCreated(ILifecycleEngine iLifecycleEngine, Object view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public static void onPreKitCreate(ILifecycleEngine iLifecycleEngine) {
        }

        public static void onRuntimeReady(ILifecycleEngine iLifecycleEngine, ContainerType containerType) {
            Intrinsics.checkNotNullParameter(containerType, "containerType");
        }

        public static void shouldInterceptRequest(ILifecycleEngine iLifecycleEngine, WebView webView, WebResourceRequest webResourceRequest) {
        }

        public static void shouldInterceptRequest(ILifecycleEngine iLifecycleEngine, WebView webView, String str) {
        }

        public static boolean shouldOverrideUrlLoading(ILifecycleEngine iLifecycleEngine, WebView webView, String str) {
            return false;
        }
    }

    void onClearContext();

    void onDestroy();

    void onLoadFailed(ContainerErrorType containerErrorType, Map<String, ? extends Object> map);

    void onLoadFailed(String str, int i, String str2);

    void onLoadFinish();

    void onLoadStart(String str);

    void onPostKitCreated(Object obj);

    void onPreKitCreate();

    void onRuntimeReady(ContainerType containerType);
}
