package com.bytedance.android.anniex.base.lifecycle;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.android.anniex.container.popup.AnnieXLynxViewNestedScrollUtil;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.lynx.tasm.LynxConfigInfo;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.event.LynxEventDetail;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLynxViewClientProxy extends LynxViewClient {
    public final AnnieXContainer a;
    public final LynxViewClient b;

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDataUpdated() {
        super.onDataUpdated();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onDataUpdated();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDestroy() {
        super.onDestroy();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onDestroy();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() {
        super.onLoadSuccess();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onLoadSuccess();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLynxViewAndJSRuntimeDestroy() {
        super.onLynxViewAndJSRuntimeDestroy();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onLynxViewAndJSRuntimeDestroy();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageUpdate() {
        super.onPageUpdate();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onPageUpdate();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onRuntimeReady() {
        super.onRuntimeReady();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onRuntimeReady();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdateDataWithoutChange() {
        super.onUpdateDataWithoutChange();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onUpdateDataWithoutChange();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() {
        LynxView lynxView;
        BDXContainerModel annieXContainerModel$anniex_release;
        View viewLIZ;
        BDXContainerModel annieXContainerModel$anniex_release2;
        super.onFirstScreen();
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onFirstScreen();
        }
        View kitView = this.a.getKitView();
        if ((kitView instanceof LynxView) && (lynxView = (LynxView) kitView) != null) {
            if (Intrinsics.areEqual(this.a.getViewType(), "popup") && (annieXContainerModel$anniex_release2 = this.a.getAnnieXContainerModel$anniex_release()) != null) {
                BooleanParam booleanParam = annieXContainerModel$anniex_release2.LJJIIZ;
                if (booleanParam != null) {
                    if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE) && IConditionCallKt.enableAnnieXDialogNestedScrollFix()) {
                        AnnieXLynxViewNestedScrollUtil.LIZIZ(lynxView);
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("pullDownClose");
                }
            }
            if (Intrinsics.areEqual(this.a.getViewType(), "popup") && (annieXContainerModel$anniex_release = this.a.getAnnieXContainerModel$anniex_release()) != null) {
                BooleanParam booleanParam2 = annieXContainerModel$anniex_release.LJJIIZI;
                if (booleanParam2 != null) {
                    if (Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE) && (viewLIZ = AnnieXLynxViewNestedScrollUtil.LIZ(lynxView, AFLambdaS358S0000000_6.get$arr$(4))) != null) {
                        this.a.setLynxWithScrollView$anniex_release(viewLIZ);
                        return;
                    }
                    return;
                }
                Intrinsics.throwUninitializedPropertyAccessException("enableEngineViewScroll");
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onCallJSBFinished(Map<String, Object> map) {
        super.onCallJSBFinished(map);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onCallJSBFinished(map);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDynamicComponentPerfReady(HashMap<String, Object> map) {
        super.onDynamicComponentPerfReady(map);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onDynamicComponentPerfReady(map);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onFirstLoadPerfReady(lynxPerfMetric);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onFirstLoadPerfReady(lynxPerfMetric);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFling(LynxViewClient.ScrollInfo scrollInfo) {
        super.onFling(scrollInfo);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onFling(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFlushFinish(LynxViewClient.FlushInfo flushInfo) {
        super.onFlushFinish(flushInfo);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onFlushFinish(flushInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onJSBInvoked(Map<String, Object> map) {
        super.onJSBInvoked(map);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onJSBInvoked(map);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadFailed(String str) {
        super.onLoadFailed(str);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onLoadFailed(str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLynxEvent(LynxEventDetail lynxEventDetail) {
        super.onLynxEvent(lynxEventDetail);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onLynxEvent(lynxEventDetail);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageStart(String str) {
        super.onPageStart(str);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onPageStart(str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPiperInvoked(Map<String, Object> map) {
        super.onPiperInvoked(map);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onPiperInvoked(map);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedError(String str) {
        super.onReceivedError(str);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReceivedError(str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedJSError(LynxError lynxError) {
        super.onReceivedJSError(lynxError);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReceivedJSError(lynxError);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedJavaError(LynxError lynxError) {
        super.onReceivedJavaError(lynxError);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReceivedJavaError(lynxError);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReceivedNativeError(LynxError lynxError) {
        super.onReceivedNativeError(lynxError);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReceivedNativeError(lynxError);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportComponentInfo(Set<String> set) {
        super.onReportComponentInfo(set);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReportComponentInfo(set);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportLynxConfigInfo(LynxConfigInfo lynxConfigInfo) {
        super.onReportLynxConfigInfo(lynxConfigInfo);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReportLynxConfigInfo(lynxConfigInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        super.onScrollStart(scrollInfo);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onScrollStart(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        super.onScrollStop(scrollInfo);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onScrollStop(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingSetup(Map<String, Object> map) {
        super.onTimingSetup(map);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onTimingSetup(map);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onUpdatePerfReady(lynxPerfMetric);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onUpdatePerfReady(lynxPerfMetric);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onReceivedError(LynxError lynxError) {
        super.onReceivedError(lynxError);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onReceivedError(lynxError);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final String shouldRedirectImageUrl(String str) {
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.shouldRedirectImageUrl(str);
        }
        String strShouldRedirectImageUrl = super.shouldRedirectImageUrl(str);
        Intrinsics.checkNotNullExpressionValue(strShouldRedirectImageUrl, "super.shouldRedirectImageUrl(url)");
        return strShouldRedirectImageUrl;
    }

    public AnnieXLynxViewClientProxy(AnnieXContainer container, LynxViewClient lynxViewClient) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = lynxViewClient;
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onKeyEvent(KeyEvent keyEvent, boolean z) {
        super.onKeyEvent(keyEvent, z);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onKeyEvent(keyEvent, z);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        super.onModuleMethodInvoked(str, str2, i);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onModuleMethodInvoked(str, str2, i);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        super.onTimingUpdate(map, map2, str);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.onTimingUpdate(map, map2, str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.loadImage(context, str, str2, f, f2, transformer, handler);
        LynxViewClient lynxViewClient = this.b;
        if (lynxViewClient != null) {
            lynxViewClient.loadImage(context, str, str2, f, f2, transformer, handler);
        }
    }
}
