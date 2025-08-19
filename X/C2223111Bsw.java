package X;

import O.O;
import X.C2223111Bsw;
import X.C2223141Bsz;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.reader.Reader;
import com.bytedance.bdp.app.miniapp.reader.ReaderComponent$onCreateView$reader$1;
import com.bytedance.bdp.app.miniapp.reader.ReaderComponent$onCreateView$reader$2;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderPageFactoryService;
import com.bytedance.bdp.app.miniapp.reader.util.PerformanceMonitor;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.option.ext.WebEventCallback;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223111Bsw extends StatefulNativeComponent {
    public final MiniAppContext a;
    public final C2223131Bsy b;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2223111Bsw(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = appContext;
        this.b = new C2223131Bsy(getComponentId());
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public final void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        InterfaceC2222961Bsh interfaceC2222961Bsh = ((ReaderPageFactoryService) getMiniAppContext().getService(ReaderPageFactoryService.class)).getPageFactory().LJIIJ;
        if (interfaceC2222961Bsh != null) {
            interfaceC2222961Bsh.LIZIZ(null, "onPagePause", null);
        } else {
            BdpLogger.e("PageFactory", "pageFactoryEventlistener is null, onPagePause event fail");
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public final void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        InterfaceC2222961Bsh interfaceC2222961Bsh = ((ReaderPageFactoryService) getMiniAppContext().getService(ReaderPageFactoryService.class)).getPageFactory().LJIIJ;
        if (interfaceC2222961Bsh != null) {
            interfaceC2222961Bsh.LIZIZ(null, "onPageResume", null);
        } else {
            BdpLogger.e("PageFactory", "pageFactoryEventlistener is null, onPageResume event fail");
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        ((ReaderPageFactoryService) getMiniAppContext().getService(ReaderPageFactoryService.class)).getPageFactory().LJIIZILJ();
        PageFactory pageFactory = ((ReaderPageFactoryService) getMiniAppContext().getService(ReaderPageFactoryService.class)).getPageFactory();
        ((ArrayList) pageFactory.LJIIJJI).clear();
        ((ArrayList) pageFactory.LJIIL).clear();
        pageFactory.LJIILIIL.clear();
        pageFactory.LJIILJJIL.clear();
        pageFactory.LJIILL = 40000L;
        pageFactory.LJIILLIIL = false;
        pageFactory.LJIIZILJ = 0L;
        pageFactory.LJIJ = 0L;
        pageFactory.LJIJI.clear();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final View onCreateView(Context context, AbsoluteLayout absoluteLayout, ParamsProvider properties, WebEventCallback webEventCallback) throws JSONException {
        IBdpTTWebComponentPluginManager pluginManager;
        BaseWebView webView;
        AbsoluteLayout container = absoluteLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        String strOptString = properties.optString("componentId", String.valueOf(getComponentId()));
        if (strOptString == null) {
            strOptString = String.valueOf(getComponentId());
        }
        final Reader reader = new Reader(getRenderType(), this.a, new C2222971Bsi(strOptString, new ReaderComponent$onCreateView$reader$1(this), new ReaderComponent$onCreateView$reader$2(this)));
        if (getRenderType() == NativeComponentService.RenderType.DIGGING) {
            BdpLogger.i("ReaderComponent", "doAddView : renderType = DIGGING");
            BdpPool.postMain(new ALambdaS131S0400000_11(properties, container, reader, webEventCallback, 0));
        } else {
            BdpLogger.i("ReaderComponent", "doAddView : renderType = SURFACE");
            WebViewManager.IRender webViewRuntime = getWebViewRuntime();
            if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
                pluginManager = webView.getPluginManager();
            } else {
                pluginManager = null;
            }
            if ((!StringsKt__StringsKt.isBlank(strOptString)) && pluginManager != null) {
                pluginManager.LJ(strOptString, reader, new InterfaceC1796710wkM() { // from class: com.bytedance.bdp.app.miniapp.reader.ReaderComponent$onCreateView$2
                    @Override // X.InterfaceC1796710wkM
                    public final void onLayoutChanged(int i, int i2, final int i3, final int i4) {
                        PageFactory pageFactory = ((ReaderPageFactoryService) this.a.a.getService(ReaderPageFactoryService.class)).getPageFactory();
                        final C2223111Bsw c2223111Bsw = this.a;
                        if (pageFactory.LJIL("bindComponent", new Function1<C2223141Bsz, C2223141Bsz>() { // from class: com.bytedance.bdp.app.miniapp.reader.ReaderComponent$onCreateView$2$onLayoutChanged$triggerRender$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ X.C2223141Bsz invoke(X.C2223141Bsz r37) {
                                /*
                                    r36 = this;
                                    r3 = r37
                                    X.1Bsz r3 = (X.C2223141Bsz) r3
                                    r2 = 0
                                    if (r3 == 0) goto L7c
                                    float r0 = r3.LIZ
                                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                                Ld:
                                    r0 = 1149698048(0x44870000, float:1080.0)
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                    if (r0 == 0) goto L7a
                                    if (r3 == 0) goto L78
                                    float r0 = r3.LIZIZ
                                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                                L1d:
                                    r0 = 1156579328(0x44f00000, float:1920.0)
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                    if (r0 == 0) goto L7a
                                    r0 = 1
                                L26:
                                    if (r3 == 0) goto L72
                                    r1 = r36
                                    if (r0 == 0) goto L73
                                    int r0 = r2
                                    float r4 = (float) r0
                                    int r0 = r3
                                    float r5 = (float) r0
                                L32:
                                    r6 = 0
                                    r8 = 0
                                    r17 = 0
                                    X.1Bsw r0 = r4
                                    com.tt.miniapp.component.nativeview.NativeComponentService$RenderType r0 = r0.getRenderType()
                                    if (r0 != 0) goto L40
                                    com.tt.miniapp.component.nativeview.NativeComponentService$RenderType r0 = r3.LJJIJIL
                                L40:
                                    r34 = -4
                                    r35 = 55
                                    r7 = r6
                                    r9 = r6
                                    r10 = r6
                                    r11 = r6
                                    r12 = r8
                                    r13 = r6
                                    r14 = r6
                                    r15 = r6
                                    r16 = r6
                                    r18 = r17
                                    r19 = r17
                                    r20 = r17
                                    r21 = r17
                                    r22 = r6
                                    r23 = r17
                                    r24 = r17
                                    r25 = r6
                                    r26 = r17
                                    r27 = r6
                                    r28 = r6
                                    r29 = r17
                                    r30 = r17
                                    r31 = r6
                                    r32 = r0
                                    r33 = r8
                                    X.1Bsz r2 = X.C2223141Bsz.LIZ(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
                                L72:
                                    return r2
                                L73:
                                    float r4 = r3.LIZ
                                    float r5 = r3.LIZIZ
                                    goto L32
                                L78:
                                    r1 = r2
                                    goto L1d
                                L7a:
                                    r0 = 0
                                    goto L26
                                L7c:
                                    r1 = r2
                                    goto Ld
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.ReaderComponent$onCreateView$2$onLayoutChanged$triggerRender$1.invoke(java.lang.Object):java.lang.Object");
                            }
                        })) {
                            reader.getReaderClient().LIZJ();
                        }
                    }
                });
                BdpLogger.d("ReaderComponent", "onCreateView: bind component success");
                Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                C0JSL.LIZ().LIZ();
                C2223131Bsy c2223131Bsy = this.b;
                if (webEventCallback != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("viewId", c2223131Bsy.LIZ);
                        JSONObject jSONObjectBuildErrorMsg = webEventCallback.buildErrorMsg("ok");
                        jSONObjectBuildErrorMsg.put("data", jSONObject);
                        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildErrorMsg));
                        return reader;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.web38", "su", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("ReaderComponent", e);
                        return reader;
                    }
                }
            } else if (webEventCallback != null) {
                try {
                    JSONObject jSONObjectBuildErrorMsg2 = webEventCallback.buildErrorMsg("bind component fail");
                    String strOptString2 = jSONObjectBuildErrorMsg2.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "");
                    if (!StringsKt__StringsKt.isBlank("bind component fail")) {
                        new StringBuilder();
                        strOptString2 = O.C(strOptString2, " bind component fail");
                    }
                    jSONObjectBuildErrorMsg2.put("errCode", 0);
                    jSONObjectBuildErrorMsg2.put("errNo", 0);
                    jSONObjectBuildErrorMsg2.put("errorType", "F");
                    jSONObjectBuildErrorMsg2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strOptString2);
                    webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildErrorMsg2));
                    return reader;
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.rea1.uti.web38", "fa", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ReaderComponent", e2);
                    return reader;
                }
            }
        }
        return reader;
    }
}
