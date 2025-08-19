package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IH5AssistService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.bytedance.android.live.browser.jsbridge.JsDoubleTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.JsFloatTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.JsIntTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.JsLongTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.prefetch.OnlinePrefetchConfig;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.lynx.monitor.LynxMonitor;
import com.bytedance.android.live.lynx.open.OpenLynxComponent;
import com.bytedance.android.live.lynx.ui.LiveLynxBehaviorProvider;
import com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature;
import com.bytedance.android.live.lynx.ui.replay.ReplayVideoLynxView;
import com.bytedance.android.live.lynx.widget.LynxTestWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lynx.canvas.LynxCanvasDownStreamManager;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import dagger.internal.Preconditions;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455140nrR implements InterfaceC1455210nrY {
    public final C1455140nrR LIZ = this;
    public InterfaceC343270DRa<InterfaceC1481680oYF> LIZIZ;
    public InterfaceC343270DRa<InterfaceC1426560n7L> LIZJ;
    public InterfaceC343270DRa<C1482290oZE> LIZLLL;
    public InterfaceC343270DRa<InterfaceC1481660oYD> LJ;
    public InterfaceC343270DRa<InterfaceC1481650oYC> LJFF;
    public InterfaceC343270DRa<Gson> LJI;
    public InterfaceC343270DRa<StateObservingService> LJII;
    public InterfaceC343270DRa<IStateObservingService> LJIIIIZZ;
    public C1455220nrZ LJIIIZ;
    public InterfaceC343270DRa<InterfaceC708202ir> LJIIJ;
    public InterfaceC343270DRa<InterfaceC708202ir> LJIIJJI;

    public final C1426870n7q LIZ() {
        return new C1426870n7q(this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0nrZ] */
    public C1455140nrR(final C1455470nry c1455470nry, final C1455490ns0 c1455490ns0, final C1455750nsQ c1455750nsQ, final C1455480nrz c1455480nrz) {
        this.LIZIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1481680oYF>(c1455490ns0) { // from class: X.0nrP
            public final C1455490ns0 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                LivePrefetchProcessor livePrefetchProcessor = new LivePrefetchProcessor();
                Preconditions.checkNotNullFromProvides(livePrefetchProcessor);
                return livePrefetchProcessor;
            }

            {
                this.LIZ = c1455490ns0;
            }
        });
        final InterfaceC343270DRa interfaceC343270DRaLIZ = C548560LWp.LIZ(new InterfaceC343630DSk<JsBridgeService>(c1455490ns0) { // from class: X.0nrO
            public final C1455490ns0 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                JsBridgeService jsBridgeService = new JsBridgeService();
                Preconditions.checkNotNullFromProvides(jsBridgeService);
                return jsBridgeService;
            }

            {
                this.LIZ = c1455490ns0;
            }
        });
        this.LIZJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1426560n7L>(c1455490ns0, interfaceC343270DRaLIZ) { // from class: X.0nrQ
            public final C1455490ns0 LIZ;
            public final InterfaceC343270DRa<JsBridgeService> LIZIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                C1455490ns0 c1455490ns02 = this.LIZ;
                JsBridgeService service = this.LIZIZ.get();
                c1455490ns02.getClass();
                Intrinsics.checkNotNullParameter(service, "service");
                Preconditions.checkNotNullFromProvides(service);
                return service;
            }

            {
                this.LIZ = c1455490ns0;
                this.LIZIZ = interfaceC343270DRaLIZ;
            }
        });
        final InterfaceC343270DRa<C1482290oZE> interfaceC343270DRaLIZ2 = C548560LWp.LIZ(new InterfaceC343630DSk<C1482290oZE>(c1455470nry) { // from class: X.0nrU
            public final C1455470nry LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C1482290oZE c1482290oZE = new C1482290oZE();
                Preconditions.checkNotNullFromProvides(c1482290oZE);
                return c1482290oZE;
            }

            {
                this.LIZ = c1455470nry;
            }
        });
        this.LIZLLL = interfaceC343270DRaLIZ2;
        this.LJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1481660oYD>(c1455470nry, interfaceC343270DRaLIZ2) { // from class: X.0nrT
            public final C1455470nry LIZ;
            public final InterfaceC343270DRa<C1482290oZE> LIZIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                C1455470nry c1455470nry2 = this.LIZ;
                C1482290oZE h5Service = this.LIZIZ.get();
                c1455470nry2.getClass();
                Intrinsics.checkNotNullParameter(h5Service, "h5Service");
                Preconditions.checkNotNullFromProvides(h5Service);
                return h5Service;
            }

            {
                this.LIZ = c1455470nry;
                this.LIZIZ = interfaceC343270DRaLIZ2;
            }
        });
        this.LJFF = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1481650oYC>(c1455750nsQ) { // from class: X.0nrX
            public final C1455750nsQ LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1481650oYC interfaceC1481650oYC = new InterfaceC1481650oYC() { // from class: X.0qIk
                    public final C1548940qIj LIZ = new C1548940qIj();

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIIJJI() {
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIJ(ViewGroup viewGroup, String url) {
                        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                        Intrinsics.checkNotNullParameter(url, "url");
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final <T extends LiveRecyclableWidget> Class<T> LJIIIZ() {
                        return LynxTestWidget.class;
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final C1540380q4v LJIIJ() {
                        return C1540380q4v.a;
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final C1548940qIj LJIILJJIL() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final C1548910qIg LJIILL() {
                        return new C1548910qIg();
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final List<Behavior> getLiveExportedXElements() {
                        throw new UnsupportedOperationException("主线直播不支持，仅for saas");
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final List<Behavior> getBehaviorList() {
                        Lazy lazy = LiveLynxBehaviorProvider.LIZ;
                        return (List) LiveLynxBehaviorProvider.LIZIZ.getValue();
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final List<Behavior> provideLynxLiveBehaviors() {
                        return CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0aYi
                            @Override // com.lynx.tasm.behavior.Behavior
                            public final LynxUI<?> createUI(LynxContext lynxContext) {
                                return new LynxLiveFeature(lynxContext);
                            }
                        }, new Behavior() { // from class: X.0aXy
                            @Override // com.lynx.tasm.behavior.Behavior
                            public final LynxUI<?> createUI(LynxContext context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                return new ReplayVideoLynxView(context);
                            }
                        });
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LIZ(LynxViewBuilder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        InterfaceC1549010qIq interfaceC1549010qIq = (InterfaceC1549010qIq) C1547620qGb.LIZ(InterfaceC1549010qIq.class);
                        if (interfaceC1549010qIq != null) {
                            interfaceC1549010qIq.LIZ(builder);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
                    @Override // X.InterfaceC1481650oYC
                    public final void tryInitEnvIfNeeded(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            C1486340ofl.LIZ(context);
                            callResult.value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LIZIZ(LynxViewBuilder builder, String str) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        InterfaceC1549010qIq interfaceC1549010qIq = (InterfaceC1549010qIq) C1547620qGb.LIZ(InterfaceC1549010qIq.class);
                        if (interfaceC1549010qIq != null) {
                            interfaceC1549010qIq.LIZIZ(builder, str);
                        }
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final Fragment createLynxFragment(Context context, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        throw new UnsupportedOperationException("主线直播不支持，仅for saas");
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final TemplateData LJ(String str, Map data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (!((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).checkLynxPlugin()) {
                            return null;
                        }
                        TemplateData templateDataFromMap = TemplateData.fromMap(data);
                        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                            templateDataFromMap.markState(str);
                        }
                        return templateDataFromMap;
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIILLIIL(String str, JSONObject categoryJson) throws JSONException {
                        Intrinsics.checkNotNullParameter(categoryJson, "categoryJson");
                        boolean z = LynxMonitor.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("virtual_aid", "88888");
                        if (LynxMonitor.LIZ) {
                            C1548930qIi.LIZ.LIZIZ(null, "inject_data_to_props", str, categoryJson, null, null, jSONObject, 0);
                        } else {
                            C1548930qIi.LIZ.LIZ(null, "inject_data_to_props", str, categoryJson, null, null, jSONObject, false);
                        }
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIJJ(String canvasId, long j, LynxView lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(canvasId, "canvasId");
                        C1549020qIr.LIZ.getClass();
                        LynxCanvasDownStreamManager.LIZIZ(canvasId, j, lynxView);
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIIIIZZ(View lynxView, Object data, boolean z) {
                        InterfaceC1549010qIq interfaceC1549010qIq;
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (!(lynxView instanceof LynxView)) {
                            return;
                        }
                        if (data instanceof Map) {
                            ((LynxView) lynxView).updateData((Map<String, Object>) data);
                        } else {
                            if (!(data instanceof TemplateData)) {
                                return;
                            }
                            if (z && (interfaceC1549010qIq = (InterfaceC1549010qIq) C1547620qGb.LIZ(InterfaceC1549010qIq.class)) != null) {
                                interfaceC1549010qIq.LIZJ((TemplateData) data);
                            }
                            ((LynxView) lynxView).updateData((TemplateData) data);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
                    @Override // X.InterfaceC1481650oYC
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIIL(int r18, java.lang.String r19, java.lang.String r20) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 265
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1548950qIk.LJIIL(int, java.lang.String, java.lang.String):void");
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIILIIL(Activity activity, String url, LynxThreadStrategy threadStrategy, String oriScheme) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
                        Intrinsics.checkNotNullParameter(oriScheme, "oriScheme");
                        throw new UnsupportedOperationException("主线直播不支持，仅for saas");
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final LynxGroup LJIJJLI(String str, boolean z, boolean z2, int i) {
                        InterfaceC1549010qIq interfaceC1549010qIq = (InterfaceC1549010qIq) C1547620qGb.LIZ(InterfaceC1549010qIq.class);
                        if (interfaceC1549010qIq != null) {
                            return interfaceC1549010qIq.LIZLLL(str, z, z2, i);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final long LJIIZILJ(LynxView lynxView, String canvasId, Surface surface, int i, int i2) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(canvasId, "canvasId");
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        C1549020qIr.LIZ.getClass();
                        return LynxCanvasDownStreamManager.LIZ(lynxView, canvasId, surface, i, i2);
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final OpenLynxComponent LJIL(Context context, Integer num, LynxThreadStrategy threadStrategy, C1486500og1 c1486500og1, String str) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
                        return new OpenLynxComponent(context, num, threadStrategy, c1486500og1, str);
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void LJIJI(LynxView lynxView, String path, String tag, double d, boolean z) throws JSONException {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        boolean z2 = LynxMonitor.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("fps", d);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("tag", tag);
                        jSONObject2.put("annie", "0");
                        Object systemService = lynxView.getContext().getSystemService("window");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        jSONObject2.put("refresh_rate", String.valueOf((int) ((WindowManager) systemService).getDefaultDisplay().getRefreshRate()));
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("virtual_aid", "88888");
                        if (LynxMonitor.LIZ) {
                            if (z) {
                                C1548930qIi.LIZ.LIZIZ(lynxView, "lynx_list_fps", path, jSONObject2, jSONObject, null, jSONObject3, 2);
                                return;
                            } else {
                                C1548930qIi.LIZ.LIZIZ(lynxView, "lynx_list_fps", path, jSONObject2, jSONObject, null, jSONObject3, 0);
                                return;
                            }
                        }
                        C1548930qIi.LIZ.LIZ(lynxView, "lynx_list_fps", path, jSONObject2, jSONObject, null, jSONObject3, z);
                    }

                    @Override // X.InterfaceC1481650oYC
                    public final void reportLynxFetchJsbError(View lynxView, String url, String method, int i, String str) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(method, "method");
                        if (lynxView instanceof LynxView) {
                            C1548930qIi c1548930qIi = C1548930qIi.LIZ;
                            LynxView view = (LynxView) lynxView;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Object objValueOf = 0;
                            if (str != null) {
                                try {
                                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "InternalErrorCode=", 0, false, 6, (Object) null);
                                    String strSubstring = str.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', iLastIndexOf$default, false, 4, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    objValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.l.ly.mon.hos23.hos24", "trgercodfme", "java/lang/Throwable", ProfileManager.VERSION);
                                    Object objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                        objValueOf = objCreateFailure;
                                    }
                                    objValueOf = (Number) objValueOf;
                                }
                            }
                            if (C1548930qIi.LIZIZ) {
                                C1527170pjc c1527170pjc = new C1527170pjc();
                                c1527170pjc.LIZIZ = url;
                                c1527170pjc.LIZ = method;
                                c1527170pjc.LIZJ = i;
                                Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                                c1527170pjc.LIZLLL = ((Integer) objValueOf).intValue();
                                c1527170pjc.LJFF = str;
                                LynxViewMonitor.Companion.getINSTANCE().LJI(view, c1527170pjc);
                                return;
                            }
                            C1548960qIl c1548960qIl = new C1548960qIl();
                            c1548960qIl.LIZJ = url;
                            c1548960qIl.LIZIZ = method;
                            c1548960qIl.LIZLLL = i;
                            Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                            c1548960qIl.LJ = ((Integer) objValueOf).intValue();
                            c1548960qIl.LJI = str;
                            com.bytedance.android.monitor.lynx.LynxMonitor.LJIIIIZZ.LJIIJ(view, c1548960qIl);
                        }
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1481650oYC);
                return interfaceC1481650oYC;
            }

            {
                this.LIZ = c1455750nsQ;
            }
        });
        final InterfaceC343270DRa<Gson> interfaceC343270DRaLIZ3 = C548560LWp.LIZ(new InterfaceC343630DSk<Gson>(c1455480nrz) { // from class: X.0E5V
            public final C1455480nrz LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                Gson gsonCreate;
                getClass();
                if (new SettingKey<Boolean>() { // from class: X.080z
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    GsonBuilder gsonBuilderNewBuilder = GsonHelper.get().newBuilder();
                    gsonBuilderNewBuilder.registerTypeAdapter(Long.TYPE, new JsLongTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Long.class, new JsLongTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Integer.TYPE, new JsIntTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Integer.class, new JsIntTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Float.TYPE, new JsFloatTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Float.class, new JsFloatTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Double.TYPE, new JsDoubleTypeAdapter());
                    gsonBuilderNewBuilder.registerTypeAdapter(Double.class, new JsDoubleTypeAdapter());
                    gsonCreate = gsonBuilderNewBuilder.create();
                    Intrinsics.checkNotNull(gsonCreate);
                } else {
                    GsonBuilder gsonBuilder = C0E5W.LIZ;
                    gsonBuilder.registerTypeAdapter(Long.TYPE, new JsLongTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Long.class, new JsLongTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Integer.TYPE, new JsIntTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Integer.class, new JsIntTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Float.TYPE, new JsFloatTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Float.class, new JsFloatTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Double.TYPE, new JsDoubleTypeAdapter());
                    gsonBuilder.registerTypeAdapter(Double.class, new JsDoubleTypeAdapter());
                    gsonCreate = gsonBuilder.create();
                    Intrinsics.checkNotNull(gsonCreate);
                }
                Preconditions.checkNotNullFromProvides(gsonCreate);
                return gsonCreate;
            }

            {
                this.LIZ = c1455480nrz;
            }
        });
        this.LJI = interfaceC343270DRaLIZ3;
        final InterfaceC343270DRa<StateObservingService> interfaceC343270DRaLIZ4 = C548560LWp.LIZ(new InterfaceC343630DSk<StateObservingService>(c1455490ns0, interfaceC343270DRaLIZ3) { // from class: X.0nrN
            public final C1455490ns0 LIZ;
            public final InterfaceC343270DRa<Gson> LIZIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                C1455490ns0 c1455490ns02 = this.LIZ;
                Gson gson = this.LIZIZ.get();
                c1455490ns02.getClass();
                Intrinsics.checkNotNullParameter(gson, "gson");
                StateObservingService stateObservingService = new StateObservingService(gson);
                Preconditions.checkNotNullFromProvides(stateObservingService);
                return stateObservingService;
            }

            {
                this.LIZ = c1455490ns0;
                this.LIZIZ = interfaceC343270DRaLIZ3;
            }
        });
        this.LJII = interfaceC343270DRaLIZ4;
        this.LJIIIIZZ = C548560LWp.LIZ(new InterfaceC343630DSk<IStateObservingService>(c1455490ns0, interfaceC343270DRaLIZ4) { // from class: X.0nrS
            public final C1455490ns0 LIZ;
            public final InterfaceC343270DRa<StateObservingService> LIZIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                C1455490ns0 c1455490ns02 = this.LIZ;
                StateObservingService stateObservingService = this.LIZIZ.get();
                c1455490ns02.getClass();
                Intrinsics.checkNotNullParameter(stateObservingService, "stateObservingService");
                Preconditions.checkNotNullFromProvides(stateObservingService);
                return stateObservingService;
            }

            {
                this.LIZ = c1455490ns0;
                this.LIZIZ = interfaceC343270DRaLIZ4;
            }
        });
        this.LJIIIZ = new InterfaceC343630DSk<BaseWebDialogFragment>(c1455470nry) { // from class: X.0nrZ
            public final C1455470nry LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                BaseWebDialogFragment baseWebDialogFragmentCreateWebDialogFragment;
                getClass();
                IH5AssistService iH5AssistService = (IH5AssistService) ServiceManager.getService(IH5AssistService.class);
                if (iH5AssistService != null) {
                    baseWebDialogFragmentCreateWebDialogFragment = iH5AssistService.createWebDialogFragment();
                } else {
                    baseWebDialogFragmentCreateWebDialogFragment = null;
                }
                Preconditions.checkNotNullFromProvides(baseWebDialogFragmentCreateWebDialogFragment);
                return baseWebDialogFragmentCreateWebDialogFragment;
            }

            {
                this.LIZ = c1455470nry;
            }
        };
        this.LJIIJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC708202ir>(c1455490ns0) { // from class: X.0nrW
            public final C1455490ns0 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                OnlinePrefetchConfig onlinePrefetchConfig = new OnlinePrefetchConfig();
                Preconditions.checkNotNullFromProvides(onlinePrefetchConfig);
                return onlinePrefetchConfig;
            }

            {
                this.LIZ = c1455490ns0;
            }
        });
        this.LJIIJJI = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC708202ir>(c1455490ns0) { // from class: X.0nrV
            public final C1455490ns0 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC708202ir interfaceC708202ir = new InterfaceC708202ir() { // from class: X.0aZO
                    @Override // X.InterfaceC708202ir
                    public final Observable<C708002ip> getConfig() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context());
                        Observable<C708002ip> observableEmpty = Observable.empty();
                        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                        return observableEmpty;
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC708202ir);
                return interfaceC708202ir;
            }

            {
                this.LIZ = c1455490ns0;
            }
        });
    }
}
