package com.bytedance.android.ec.host.api.hybrid;

import android.net.Uri;
import android.view.View;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IECAnnieXLynxLifecycle {

    /* loaded from: classes7.dex */
    public static class Base implements IECAnnieXLynxLifecycle {
        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onDataUpdated(View view) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onDestroy() {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onFirstLoadPerfReady(View view, JSONObject jSONObject) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onFirstScreen(View view) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onLoadFailed(View view, int i, String str) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onLoadStart(Uri uri, View view) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onLoadUriSuccess(Uri uri, View view) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onModuleMethodInvoked(String str, String str2, int i) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onPageStart(View view, String str) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onPageUpdate(View view) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onReceivedError(View view, String str) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onRuntimeReady(View view) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onTemplateReady(String resFrom, boolean z) {
            Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onTimingSetup(Map<String, Object> map) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onUpdatePerfReady(View view, JSONObject jSONObject) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public void onViewDetached(View view) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
        public String shouldRedirectImageUrl(String str) {
            return null;
        }
    }

    void onDataUpdated(View view);

    void onDestroy();

    void onFirstLoadPerfReady(View view, JSONObject jSONObject);

    void onFirstScreen(View view);

    void onLoadFail(Uri uri, Throwable th);

    void onLoadFailed(View view, int i, String str);

    void onLoadStart(Uri uri, View view);

    void onLoadUriSuccess(Uri uri, View view);

    void onModuleMethodInvoked(String str, String str2, int i);

    void onPageStart(View view, String str);

    void onPageUpdate(View view);

    void onReceivedError(View view, String str);

    void onRuntimeReady(View view);

    void onTemplateReady(String str, boolean z);

    void onTimingSetup(Map<String, Object> map);

    void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str);

    void onUpdatePerfReady(View view, JSONObject jSONObject);

    void onViewDetached(View view);

    String shouldRedirectImageUrl(String str);
}
