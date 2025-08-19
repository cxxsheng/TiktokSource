package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.anniex.base.container.IContainer;
import com.lynx.tasm.LynxConfigInfo;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.event.LynxEventDetail;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q3R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539460q3R extends LynxViewClient {
    public final AnnieXLiveContext a;
    public final LynxViewClient b;
    public final InterfaceC1538840q2R c;
    public IContainer d;

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDataUpdated() {
        super.onDataUpdated();
        this.b.onDataUpdated();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDestroy() {
        super.onDestroy();
        this.b.onDestroy();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() {
        super.onFirstScreen();
        this.b.onFirstScreen();
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLynxFirstScreen();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() {
        super.onLoadSuccess();
        this.b.onLoadSuccess();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLynxViewAndJSRuntimeDestroy() {
        super.onLynxViewAndJSRuntimeDestroy();
        this.b.onLynxViewAndJSRuntimeDestroy();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageUpdate() {
        super.onPageUpdate();
        this.b.onPageUpdate();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdateDataWithoutChange() {
        super.onUpdateDataWithoutChange();
        this.b.onUpdateDataWithoutChange();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onRuntimeReady() {
        View kitView;
        super.onRuntimeReady();
        this.b.onRuntimeReady();
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            IContainer iContainer = this.d;
            if (iContainer != null) {
                kitView = iContainer.getKitView();
            } else {
                kitView = null;
            }
            interfaceC1538840q2R.onLoadSuccess(kitView);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onCallJSBFinished(Map<String, Object> map) {
        super.onCallJSBFinished(map);
        this.b.onCallJSBFinished(map);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDynamicComponentPerfReady(HashMap<String, Object> map) {
        super.onDynamicComponentPerfReady(map);
        this.b.onDynamicComponentPerfReady(map);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onFirstLoadPerfReady(lynxPerfMetric);
        this.b.onFirstLoadPerfReady(lynxPerfMetric);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFling(LynxViewClient.ScrollInfo scrollInfo) {
        super.onFling(scrollInfo);
        this.b.onFling(scrollInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFlushFinish(LynxViewClient.FlushInfo flushInfo) {
        super.onFlushFinish(flushInfo);
        this.b.onFlushFinish(flushInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onJSBInvoked(Map<String, Object> map) {
        super.onJSBInvoked(map);
        this.b.onJSBInvoked(map);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLynxEvent(LynxEventDetail lynxEventDetail) {
        super.onLynxEvent(lynxEventDetail);
        this.b.onLynxEvent(lynxEventDetail);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPiperInvoked(Map<String, Object> map) {
        super.onPiperInvoked(map);
        this.b.onPiperInvoked(map);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedError(String str) {
        super.onReceivedError(str);
        this.b.onReceivedError(str);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedJSError(LynxError lynxError) {
        super.onReceivedJSError(lynxError);
        this.b.onReceivedJSError(lynxError);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedJavaError(LynxError lynxError) {
        super.onReceivedJavaError(lynxError);
        this.b.onReceivedJavaError(lynxError);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedNativeError(LynxError lynxError) {
        super.onReceivedNativeError(lynxError);
        this.b.onReceivedNativeError(lynxError);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportComponentInfo(Set<String> set) {
        super.onReportComponentInfo(set);
        this.b.onReportComponentInfo(set);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportLynxConfigInfo(LynxConfigInfo lynxConfigInfo) {
        super.onReportLynxConfigInfo(lynxConfigInfo);
        this.b.onReportLynxConfigInfo(lynxConfigInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        super.onScrollStart(scrollInfo);
        this.b.onScrollStart(scrollInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        super.onScrollStop(scrollInfo);
        this.b.onScrollStop(scrollInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingSetup(Map<String, Object> map) {
        super.onTimingSetup(map);
        this.b.onTimingSetup(map);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onUpdatePerfReady(lynxPerfMetric);
        this.b.onUpdatePerfReady(lynxPerfMetric);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final String shouldRedirectImageUrl(String str) {
        this.b.shouldRedirectImageUrl(str);
        String strShouldRedirectImageUrl = super.shouldRedirectImageUrl(str);
        Intrinsics.checkNotNullExpressionValue(strShouldRedirectImageUrl, "super.shouldRedirectImageUrl(url)");
        return strShouldRedirectImageUrl;
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageStart(String str) {
        super.onPageStart(str);
        this.b.onPageStart(str);
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onLoadStart(null, false);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onReceivedError(LynxError lynxError) {
        super.onReceivedError(lynxError);
        this.b.onReceivedError(lynxError);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadFailed(String str) {
        View kitView;
        super.onLoadFailed(str);
        this.b.onLoadFailed(str);
        InterfaceC1538840q2R interfaceC1538840q2R = this.c;
        if (interfaceC1538840q2R != null) {
            IContainer iContainer = this.d;
            String url = null;
            if (iContainer != null) {
                kitView = iContainer.getKitView();
            } else {
                kitView = null;
            }
            AnnieXLiveContext annieXLiveContext = this.a;
            if (annieXLiveContext != null) {
                url = annieXLiveContext.getUrl();
            }
            interfaceC1538840q2R.onLoadFail(kitView, String.valueOf(url), str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onKeyEvent(KeyEvent keyEvent, boolean z) {
        super.onKeyEvent(keyEvent, z);
        this.b.onKeyEvent(keyEvent, z);
    }

    public C1539460q3R(AnnieXLiveContext annieXLiveContext, LynxViewClient lynxViewClient) {
        InterfaceC1538840q2R commonLifecycle;
        Intrinsics.checkNotNullParameter(lynxViewClient, "lynxViewClient");
        this.a = annieXLiveContext;
        this.b = lynxViewClient;
        if (annieXLiveContext != null) {
            commonLifecycle = annieXLiveContext.getCommonLifecycle();
        } else {
            commonLifecycle = null;
        }
        this.c = commonLifecycle;
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        super.onModuleMethodInvoked(str, str2, i);
        this.b.onModuleMethodInvoked(str, str2, i);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        super.onTimingUpdate(map, map2, str);
        this.b.onTimingUpdate(map, map2, str);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.loadImage(context, str, str2, f, f2, transformer, handler);
        this.b.loadImage(context, str, str2, f, f2, transformer, handler);
    }
}
