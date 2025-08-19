package com.bytedance.android.ec.host.api.hybrid;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECLiveHybridCallback {
    boolean enableInvoke(String str, JSONObject jSONObject, String str2);

    boolean onFallback(int i, String str);

    void onFirstScreen(View view);

    void onInnerFallback(int i, String str);

    void onLoadFailed(View view, String str);

    void onLoadSuccess(View view);

    void onPageFinished(View view, String str);

    void onPageStart(View view, String str);

    void onReceivedError(View view, String str, String str2);

    void onRuntimeReady(View view);

    void onTemplateLoaded(View view, boolean z);

    void onTemplateLoaded(View view, boolean z, String str);

    /* loaded from: classes53.dex */
    public static final class DefaultImpls {
        public static boolean enableInvoke(IECLiveHybridCallback iECLiveHybridCallback, String str, JSONObject jSONObject, String str2) {
            return true;
        }

        public static boolean onFallback(IECLiveHybridCallback iECLiveHybridCallback, int i, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return false;
        }

        public static void onFirstScreen(IECLiveHybridCallback iECLiveHybridCallback, View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onInnerFallback(IECLiveHybridCallback iECLiveHybridCallback, int i, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        }

        public static void onLoadFailed(IECLiveHybridCallback iECLiveHybridCallback, View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onLoadSuccess(IECLiveHybridCallback iECLiveHybridCallback, View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onPageFinished(IECLiveHybridCallback iECLiveHybridCallback, View view, String str) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public static void onPageStart(IECLiveHybridCallback iECLiveHybridCallback, View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onReceivedError(IECLiveHybridCallback iECLiveHybridCallback, View view, String str, String str2) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public static void onRuntimeReady(IECLiveHybridCallback iECLiveHybridCallback, View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        public static void onTemplateLoaded(IECLiveHybridCallback iECLiveHybridCallback, View view, boolean z) {
        }

        public static void onTemplateLoaded(IECLiveHybridCallback iECLiveHybridCallback, View view, boolean z, String resFrom) {
            Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        }

        public static /* synthetic */ void onReceivedError$default(IECLiveHybridCallback iECLiveHybridCallback, View view, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "";
                }
                iECLiveHybridCallback.onReceivedError(view, str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onReceivedError");
        }
    }
}
