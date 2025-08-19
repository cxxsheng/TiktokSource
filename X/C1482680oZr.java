package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.param.AnnieViewType;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.monitor.common.timing.PerformanceTiming;
import com.bytedance.android.annie.monitor.common.timing.jsb.GetPerfTimingMethod;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.android.monitorV2.AnnieXMonitorConstants;
import com.bytedance.android.monitorV2.exception.HybridCrashHelper;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.standard.ContainerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482680oZr {
    public static InterfaceC1483010oaO LIZ;
    public static final CopyOnWriteArrayList<InterfaceC1483050oaS> LIZIZ = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZ() {
        if (!LIZJ.compareAndSet(false, true) && IConditionCallKt.enableAnnieXLiveMethodFactoryMapFix()) {
            return;
        }
        Annie.LJIIL(InterfaceC1482660oZp.class, new InterfaceC1482660oZp() { // from class: X.0oZs
            @Override // X.InterfaceC1482660oZp
            public final InterfaceC1458630nx4 LJZ() {
                return C1483410ob2.LIZ;
            }

            @Override // X.InterfaceC1482660oZp
            public final InterfaceC1538470q1q LJJJLIIL() {
                return new InterfaceC1538470q1q() { // from class: X.0qFo
                    @Override // X.InterfaceC1538470q1q
                    public final void LIZLLL(String monitorId, int i) {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                        C1547120qFn.LIZ.collectInt(monitorId, Scene.SCENE_SERVICE, i);
                    }

                    @Override // X.InterfaceC1538470q1q
                    public final void LIZ(String monitorId, String field, long j) {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        Intrinsics.checkNotNullParameter(field, "field");
                        C1547120qFn.LIZJ(monitorId, field, j);
                    }

                    @Override // X.InterfaceC1538470q1q
                    public final void LIZJ(String monitorId, String key, int i) throws JSONException {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        Intrinsics.checkNotNullParameter(key, "key");
                        C1547120qFn.LIZ(monitorId, key, i);
                    }

                    @Override // X.InterfaceC1538470q1q
                    public final void LIZIZ(String monitorId, String key, String value) throws JSONException {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                        C1547120qFn.LIZIZ(monitorId, key, value);
                    }
                };
            }

            @Override // X.InterfaceC1482660oZp
            public final List<IMethodInvocationListener> LJJJLL() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1482660oZp
            public final List<CommonLifecycle> LJJIIZ() {
                List<CommonLifecycle> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CommonLifecycle() { // from class: X.0qFh
                    public static boolean LJ = true;
                    public static boolean LJFF = true;
                    public static boolean LJI = true;
                    public String LIZ = "";
                    public final boolean LIZIZ;
                    public C1538300q1Z LIZJ;
                    public boolean LIZLLL;

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeGlobalPropsInitialize() {
                        LIZJ("prepare_component_global_props_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeInitialPropsInitialize() {
                        LIZJ("prepare_component_initial_props_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeJsbRegister() {
                        LIZJ("prepare_component_jsb_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onCardLoadStart() {
                        LIZJ("prepare_card_load_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onEngineLoadStart() {
                        LIZJ("prepare_engine_load_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onGlobalPropsInitialized() {
                        LIZJ("prepare_component_global_props_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInitialPropsInitialized() {
                        LIZJ("prepare_component_initial_props_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onJsbRegistered() {
                        LIZJ("prepare_component_jsb_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLynxEnvInitialized() {
                        LIZJ("prepare_component_lynx_env_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onEngineLoadEnd() {
                        LIZJ("prepare_card_load_end");
                        LIZJ("prepare_engine_load_end");
                    }

                    {
                        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.value");
                        this.LIZIZ = boolLIZ.booleanValue();
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerInitEnd() {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "container_init_end", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "container_init_end", System.currentTimeMillis());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerInitStart() {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "container_init_start", LIZ(this, "container_init_start_time"));
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "container_init_start", LIZ(this, "container_init_start_time"));
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareComponentEnd() {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "prepare_component_end", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_component_end", System.currentTimeMillis());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareComponentStart() {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "prepare_component_start", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_component_start", System.currentTimeMillis());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareInitDataEnd() {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "prepare_init_data_end", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_init_data_end", System.currentTimeMillis());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onRelease() {
                        LIZJ("container_close_end");
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            String monitorId = this.LIZ;
                            Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                            C1547120qFn.LIZ.invalidateID(monitorId);
                            return;
                        }
                        C1547080qFj.LJ(this.LIZ);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareTemplateStart() {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "prepare_template_start", System.currentTimeMillis());
                            C1547120qFn.LIZLLL(this.LIZ, "template_res_type", "cdn");
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_template_start", System.currentTimeMillis());
                            C1547080qFj.LIZJ(this.LIZ, "template_res_type", "cdn");
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeOpenContainer() throws JSONException {
                        String strGenerateIDForContainer;
                        C1538380q1h c1538380q1h;
                        int i;
                        String string;
                        int iLIZIZ;
                        String tag;
                        int annieIsCard;
                        AnnieViewType viewType;
                        Bundle bundle;
                        C1538300q1Z c1538300q1Z;
                        if (this.LIZIZ) {
                            if (this.LIZLLL || (c1538300q1Z = this.LIZJ) == null || (strGenerateIDForContainer = c1538300q1Z.getUuid()) == null) {
                                strGenerateIDForContainer = C1547120qFn.LIZ.generateIDForContainer();
                            }
                            this.LIZ = strGenerateIDForContainer;
                            C1538300q1Z c1538300q1Z2 = this.LIZJ;
                            if (c1538300q1Z2 != null) {
                                c1538300q1Z2.setMonitorID(strGenerateIDForContainer);
                            }
                            try {
                                Map<String, String> mapLIZ = AnnieConfigSettingKeys.ANNIE_MONITOR_AB_CONFIG.LIZ();
                                Intrinsics.checkNotNullExpressionValue(mapLIZ, "ANNIE_MONITOR_AB_CONFIG.value");
                                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                                    String key = entry.getKey();
                                    String value = entry.getValue();
                                    ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                                    String str = this.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(key, "key");
                                    Intrinsics.checkNotNullExpressionValue(value, "value");
                                    C1547120qFn.LIZIZ(str, key, value);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.ann66", "obeopcon4", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            ContainerStandardApi containerStandardApi2 = C1547120qFn.LIZ;
                            C1547120qFn.LIZLLL(this.LIZ, "container_name", "webcast_cn");
                            C1547120qFn.LIZJ(this.LIZ, "open_time", LIZ(this, "open_time"));
                            String monitorId = this.LIZ;
                            C1538300q1Z c1538300q1Z3 = this.LIZJ;
                            String url = null;
                            if (c1538300q1Z3 instanceof C1538380q1h) {
                                c1538380q1h = (C1538380q1h) c1538300q1Z3;
                            } else {
                                c1538380q1h = null;
                            }
                            if (c1538380q1h != null) {
                                i = c1538380q1h.LIZJ;
                            } else {
                                i = 0;
                            }
                            Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                            C1547120qFn.LIZ.collectInt(monitorId, Scene.SCENE_SERVICE, i);
                            C1547120qFn.LIZJ(this.LIZ, "container_activity_on_create", LIZ(this, "container_activity_on_create"));
                            String str2 = this.LIZ;
                            C1538300q1Z c1538300q1Z4 = this.LIZJ;
                            if (c1538300q1Z4 == null || (bundle = c1538300q1Z4.getBundle()) == null || (string = bundle.getString("enter_from")) == null) {
                                string = "";
                            }
                            C1547120qFn.LIZIZ(str2, "enter_from", string);
                            C1547120qFn.LIZ(this.LIZ, "first_open", LJ ? 1 : 0);
                            C1547120qFn.LIZIZ(this.LIZ, "container_version", String.valueOf(AnnieXMonitorConstants.LIZ()));
                            String str3 = this.LIZ;
                            C1538300q1Z c1538300q1Z5 = this.LIZJ;
                            if (c1538300q1Z5 != null) {
                                url = c1538300q1Z5.getUrl();
                            }
                            C1537710q0c c1537710q0cLIZ = C1537720q0d.LIZ(url);
                            if (c1537710q0cLIZ != null) {
                                iLIZIZ = c1537710q0cLIZ.LIZIZ();
                            } else {
                                iLIZIZ = 0;
                            }
                            C1547120qFn.LIZIZ(str3, "desire_res_mode", String.valueOf(iLIZIZ));
                            String str4 = this.LIZ;
                            C1538300q1Z c1538300q1Z6 = this.LIZJ;
                            if (c1538300q1Z6 == null || (viewType = c1538300q1Z6.getViewType()) == null || (tag = viewType.getTag()) == null) {
                                tag = AnnieViewType.CARD.getTag();
                            }
                            C1547120qFn.LIZIZ(str4, "annie_view_type", tag);
                            String str5 = this.LIZ;
                            C1538300q1Z c1538300q1Z7 = this.LIZJ;
                            int annieIsPreRender = -1;
                            if (c1538300q1Z7 != null) {
                                annieIsCard = c1538300q1Z7.getAnnieIsCard();
                            } else {
                                annieIsCard = -1;
                            }
                            C1547120qFn.LIZIZ(str5, "annie_is_card", String.valueOf(annieIsCard));
                            String str6 = this.LIZ;
                            C1538300q1Z c1538300q1Z8 = this.LIZJ;
                            if (c1538300q1Z8 != null) {
                                annieIsPreRender = c1538300q1Z8.getAnnieIsPreRender();
                            }
                            C1547120qFn.LIZIZ(str6, "annie_is_prerender", String.valueOf(annieIsPreRender));
                            LJ = false;
                            return;
                        }
                        String monitorId2 = C435040Gux.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("generateIDForContainer [monitorId:");
                        sb.append(monitorId2);
                        sb.append(']');
                        StringBuilderCache.release(sb);
                        C1553440qPz.LIZLLL();
                        Intrinsics.checkExpressionValueIsNotNull(monitorId2, "monitorId");
                        this.LIZ = monitorId2;
                        C1538300q1Z c1538300q1Z9 = this.LIZJ;
                        if (c1538300q1Z9 != null) {
                            c1538300q1Z9.setMonitorID(monitorId2);
                        }
                        C1547080qFj.LIZJ(this.LIZ, "container_name", "webcast_cn");
                        C1547080qFj.LIZIZ(this.LIZ, "open_time", LIZ(this, "open_time"));
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeLynxEnvInitialize(boolean z) {
                        LIZJ("prepare_component_lynx_env_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInit(C1538300q1Z annieContext) {
                        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                        this.LIZJ = annieContext;
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onAttachedToWindow(String str) {
                        super.onAttachedToWindow(str);
                        MonitorManager monitorManager = MonitorManager.LIZ;
                        String str2 = this.LIZ;
                        monitorManager.getClass();
                        MonitorManager.LJI(str2, str);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeCreateRenderData(View hybridView) {
                        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                        LIZJ("prepare_render_data_start");
                    }

                    public final void LIZJ(String str) {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, str, System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, str, System.currentTimeMillis());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "prepare_engine_js_load_end", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_engine_js_load_end", System.currentTimeMillis());
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
                        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
                        LIZJ("prepare_render_data_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final boolean onFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        LIZIZ(i, errorMessage);
                        return false;
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        LIZIZ(i, errorMessage);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z) {
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZJ(this.LIZ, "prepare_engine_js_load_start", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_engine_js_load_start", System.currentTimeMillis());
                        }
                    }

                    public static long LIZ(C1547060qFh c1547060qFh, String str) {
                        Bundle bundle;
                        Long lValueOf;
                        C1538300q1Z c1538300q1Z = c1547060qFh.LIZJ;
                        if (c1538300q1Z != null && (bundle = c1538300q1Z.getBundle()) != null && (lValueOf = Long.valueOf(bundle.getLong(str))) != null && lValueOf.longValue() != 0) {
                            return lValueOf.longValue();
                        }
                        return System.currentTimeMillis();
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareTemplateEnd(boolean z, String resFrom) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZLLL(this.LIZ, "template_res_type", resFrom);
                            C1547120qFn.LIZJ(this.LIZ, "prepare_template_end", System.currentTimeMillis());
                        } else {
                            C1547080qFj.LIZJ(this.LIZ, "template_res_type", resFrom);
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_template_end", System.currentTimeMillis());
                        }
                    }

                    public final void LIZIZ(int i, String str) {
                        this.LIZLLL = true;
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            String monitorId = this.LIZ;
                            Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                            ContainerStandardApi containerStandardApi2 = C1547120qFn.LIZ;
                            containerStandardApi2.collectBoolean(monitorId, "invoke_fallback", true);
                            String monitorId2 = this.LIZ;
                            Intrinsics.checkNotNullParameter(monitorId2, "monitorId");
                            containerStandardApi2.collectInt(monitorId2, "fallback_error_code", i);
                            C1547120qFn.LIZLLL(this.LIZ, "fallback_error_msg", str);
                            String monitorId3 = this.LIZ;
                            Intrinsics.checkNotNullParameter(monitorId3, "monitorId");
                            containerStandardApi2.invalidateID(monitorId3);
                            return;
                        }
                        C1547080qFj.LIZ(this.LIZ, "invoke_fallback", true);
                        String str2 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("collectInt [monitorId:");
                        sb.append(str2);
                        sb.append("][field:");
                        sb.append("fallback_error_code");
                        sb.append("][value:");
                        sb.append(i);
                        sb.append(']');
                        StringBuilderCache.release(sb);
                        C1553440qPz.LIZLLL();
                        C1547080qFj.LIZLLL(str2, "fallback_error_code", Integer.valueOf(i));
                        C1547080qFj.LIZJ(this.LIZ, "fallback_error_msg", str);
                        C1547080qFj.LJ(this.LIZ);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                        String url;
                        Intrinsics.checkNotNullParameter(scheme, "scheme");
                        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZLLL(this.LIZ, "schema", scheme);
                            C1547120qFn.LIZLLL(this.LIZ, "fallback_url", fallbackUrl);
                            C1547120qFn.LIZJ(this.LIZ, "prepare_init_data_start", System.currentTimeMillis());
                            String monitorId = this.LIZ;
                            Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                            C1547120qFn.LIZ.collectBoolean(monitorId, "is_fallback", z);
                        } else {
                            C1547080qFj.LIZJ(this.LIZ, "schema", scheme);
                            C1547080qFj.LIZJ(this.LIZ, "fallback_url", fallbackUrl);
                            C1547080qFj.LIZIZ(this.LIZ, "prepare_init_data_start", System.currentTimeMillis());
                            C1547080qFj.LIZ(this.LIZ, "is_fallback", z);
                        }
                        String str = HybridCrashHelper.LIZ;
                        C1538300q1Z c1538300q1Z = this.LIZJ;
                        if (c1538300q1Z != null) {
                            url = c1538300q1Z.getUrl();
                        } else {
                            url = null;
                        }
                        HybridCrashHelper.LIZIZ(url, scheme);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) throws JSONException {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                        String str2 = "lynx";
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            String monitorId = this.LIZ;
                            IHybridComponent.HybridType hybridType2 = IHybridComponent.HybridType.LYNX;
                            if (hybridType != hybridType2) {
                                str2 = "web";
                            }
                            ContainerType containerType = new ContainerType(view, str2);
                            Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                            C1547120qFn.LIZ.attach(monitorId, containerType);
                            if (Intrinsics.areEqual(hybridType.getHybridName(), IHybridComponent.HybridType.H5.getHybridName())) {
                                C1547120qFn.LIZ(this.LIZ, "web_first_open", LJFF ? 1 : 0);
                                LJFF = false;
                            }
                            if (Intrinsics.areEqual(hybridType.getHybridName(), hybridType2.getHybridName())) {
                                C1547120qFn.LIZ(this.LIZ, "lynx_first_open", LJI ? 1 : 0);
                                LJI = false;
                                return;
                            }
                            return;
                        }
                        String str3 = this.LIZ;
                        if (hybridType != IHybridComponent.HybridType.LYNX) {
                            str2 = "web";
                        }
                        C1547150qFq c1547150qFq = new C1547150qFq(view, str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("attach [monitorId:");
                        sb.append(str3);
                        sb.append("][containerType:");
                        sb.append(str2);
                        sb.append(']');
                        StringBuilderCache.release(sb);
                        C1553440qPz.LIZLLL();
                        C1547080qFj.LIZ.getClass();
                        C1547090qFk.LIZJ.put(str3, c1547150qFq);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerError(View view, int i, String errorMessage) {
                        final C1549030qIs c1549030qIs;
                        C1429820nCb c1429820nCb;
                        String str;
                        String bizKey;
                        C1429820nCb c1429820nCb2;
                        String str2;
                        String bizKey2;
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        String str3 = "88888";
                        String str4 = "host";
                        if (this.LIZIZ) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            String monitorId = this.LIZ;
                            ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap = C1482800oa3.LIZJ;
                            C1538300q1Z c1538300q1Z = this.LIZJ;
                            if (c1538300q1Z != null && (bizKey2 = c1538300q1Z.getBizKey()) != null) {
                                str4 = bizKey2;
                            }
                            AnnieBizConfig annieBizConfig = concurrentHashMap.get(str4);
                            if (annieBizConfig != null && (c1429820nCb2 = annieBizConfig.LIZIZ) != null && (str2 = c1429820nCb2.LIZ) != null) {
                                str3 = str2;
                            }
                            ContainerError containerError = new ContainerError(i, errorMessage, str3, "");
                            Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                            C1547120qFn.LIZ.reportContainerError(view, monitorId, containerError);
                            return;
                        }
                        String str5 = this.LIZ;
                        ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap2 = C1482800oa3.LIZJ;
                        C1538300q1Z c1538300q1Z2 = this.LIZJ;
                        if (c1538300q1Z2 != null && (bizKey = c1538300q1Z2.getBizKey()) != null) {
                            str4 = bizKey;
                        }
                        AnnieBizConfig annieBizConfig2 = concurrentHashMap2.get(str4);
                        if (annieBizConfig2 != null && (c1429820nCb = annieBizConfig2.LIZIZ) != null && (str = c1429820nCb.LIZ) != null) {
                            str3 = str;
                        }
                        final C1549050qIu c1549050qIu = new C1549050qIu(i, errorMessage, str3);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reportContainerError [monitorId:");
                        sb.append(str5);
                        sb.append("][errorCode:");
                        sb.append(i);
                        sb.append("][errorMsg:");
                        sb.append(errorMessage);
                        sb.append(']');
                        StringBuilderCache.release(sb);
                        C1553440qPz.LIZLLL();
                        C1547080qFj.LIZ.getClass();
                        C1547150qFq c1547150qFq = (C1547150qFq) ((LinkedHashMap) C1547090qFk.LIZJ).get(str5);
                        if (view != null) {
                            c1549030qIs = C1547090qFk.LIZLLL(view);
                        } else {
                            Map<String, Object> mapLIZ = C1547090qFk.LIZ(str5);
                            c1549030qIs = new C1549030qIs(new ArrayList());
                            if (mapLIZ != null) {
                                c1549030qIs.LIZ.add(mapLIZ);
                            }
                        }
                        if (c1547150qFq != null) {
                            LinkedHashMap linkedHashMap = (LinkedHashMap) C1547080qFj.LIZIZ;
                            if (linkedHashMap.get(c1547150qFq.LIZIZ) != null) {
                                Object obj = linkedHashMap.get(c1547150qFq.LIZIZ);
                                if (obj == null) {
                                    Intrinsics.throwNpe();
                                }
                                ((InterfaceC1547160qFr) obj).LIZLLL(view, c1549030qIs, c1549050qIu);
                                return;
                            }
                        }
                        C1GXR.LIZ(new C1GY6() { // from class: X.1GXu
                            @Override // X.C1GY6
                            public final String getContainerType() {
                                return "";
                            }

                            @Override // X.C1GY6
                            public final String getEventType() {
                                return "containerError";
                            }

                            @Override // X.C1GY6
                            public final JSONObject getJsBase() {
                                return null;
                            }

                            @Override // X.C1GY6
                            public final JSONObject getJsInfo() {
                                return null;
                            }

                            @Override // X.C1GY6
                            public final C1549030qIs getContainerBase() {
                                return c1549030qIs;
                            }

                            @Override // X.C1GY6
                            public final String getBiz() {
                                return c1549050qIu.LIZLLL;
                            }

                            @Override // X.C1GY6
                            public final InterfaceC2338381GYn getContainerInfo() {
                                return c1549050qIu.LIZIZ();
                            }

                            @Override // X.C1GY6
                            public final C1GYK getNativeInfo() {
                                return new C1GYL();
                            }

                            @Override // X.C1GY6
                            public final InterfaceC2338381GYn getNativeBase() {
                                C2338031GXe c2338031GXe = new C2338031GXe();
                                c2338031GXe.LJFF = c1549050qIu.LIZJ;
                                c2338031GXe.LIZJ = null;
                                return c2338031GXe;
                            }
                        }, new TTLiveWebViewMonitorDefault());
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeLoadRequest(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) throws JSONException {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(resType, "resType");
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (map != null) {
                            map.put("rl_container_uuid", this.LIZ);
                        }
                        if (resType == AnnieResType.WEB_MAIN_RESOURCE || resType == AnnieResType.LYNX_TEMPLATE) {
                            ContainerStandardApi containerStandardApi = C1547120qFn.LIZ;
                            C1547120qFn.LIZLLL(this.LIZ, "url", url);
                            String str = this.LIZ;
                            String str2 = ProfileManager.VERSION;
                            C1547120qFn.LIZIZ(str, "enableForest", ProfileManager.VERSION);
                            String str3 = this.LIZ;
                            if (map == null || !Intrinsics.areEqual(map.get("use_ttnet"), Boolean.TRUE)) {
                                str2 = "0";
                            }
                            C1547120qFn.LIZIZ(str3, "use_ttnet", str2);
                        }
                    }
                }, new CommonLifecycle() { // from class: X.0qFi
                    public String LIZ;
                    public C1538300q1Z LIZIZ;

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeGlobalPropsInitialize() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_global_props_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeInitialPropsInitialize() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_initial_props_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeJsbRegister() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_jsb_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeOpenContainer() {
                        C1431080nEd.LIZIZ(this.LIZ, "open_time");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onCardLoadStart() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_card_load_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerInitEnd() {
                        C1431080nEd.LIZIZ(this.LIZ, "container_init_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerInitStart() {
                        C1431080nEd.LIZIZ(this.LIZ, "container_init_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onEngineLoadEnd() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_engine_load_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onEngineLoadStart() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_engine_load_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onGlobalPropsInitialized() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_global_props_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInitialPropsInitialized() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_initial_props_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onJsbRegistered() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_jsb_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLynxEnvInitialized() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_lynx_env_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareComponentEnd() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareComponentStart() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareInitDataEnd() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_init_data_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareTemplateStart() {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_template_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onRelease() {
                        String uuid = this.LIZ;
                        Intrinsics.checkNotNullParameter(uuid, "uuid");
                        C1431080nEd.LIZ.remove(uuid);
                    }

                    {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                        this.LIZ = string;
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeLynxEnvInitialize(boolean z) {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_component_lynx_env_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeCreateRenderData(View hybridView) {
                        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_render_data_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        String bizKey;
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_engine_js_load_end");
                        String str = this.LIZ;
                        C1538300q1Z c1538300q1Z = this.LIZIZ;
                        if (c1538300q1Z == null || (bizKey = c1538300q1Z.getBizKey()) == null) {
                            bizKey = "host";
                        }
                        C1431080nEd.LIZJ(str, bizKey);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInit(C1538300q1Z annieContext) {
                        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                        this.LIZIZ = annieContext;
                        Bundle bundle = annieContext.getBundle();
                        if (bundle != null) {
                            String string = bundle.getString("annie_uuid_key");
                            if (string != null) {
                                this.LIZ = string;
                            }
                            String uuid = this.LIZ;
                            Intrinsics.checkNotNullParameter(uuid, "uuid");
                            C1431080nEd.LIZ(uuid).setInitBundle(bundle);
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareTemplateEnd(boolean z) {
                        String str;
                        String uuid = this.LIZ;
                        Intrinsics.checkNotNullParameter(uuid, "uuid");
                        PerformanceTiming performanceTimingLIZ = C1431080nEd.LIZ(uuid);
                        if (z) {
                            str = "gecko";
                        } else {
                            str = "cdn";
                        }
                        performanceTimingLIZ.setTemplateResType(str);
                        performanceTimingLIZ.put("prepare_template_end", Long.valueOf(System.currentTimeMillis()));
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z) {
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_engine_js_load_start");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final boolean onFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        LIZ(i, errorMessage, "fallback");
                        return false;
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        LIZ(i, errorMessage, "fallback");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
                        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_render_data_end");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerError(View view, int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        LIZ(i, errorMessage, "error");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                        Intrinsics.checkNotNullParameter(scheme, "scheme");
                        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                        C1431080nEd.LIZIZ(this.LIZ, "prepare_init_data_start");
                    }

                    public final void LIZ(int i, String errorMsg, String reason) {
                        String bizKey;
                        String uuid = this.LIZ;
                        Intrinsics.checkNotNullParameter(uuid, "uuid");
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        PerformanceTiming performanceTimingLIZ = C1431080nEd.LIZ(uuid);
                        performanceTimingLIZ.setErrorMsg(errorMsg);
                        performanceTimingLIZ.setErrorCode(Integer.valueOf(i));
                        performanceTimingLIZ.setErrorReason(reason);
                        String str = this.LIZ;
                        C1538300q1Z c1538300q1Z = this.LIZIZ;
                        if (c1538300q1Z == null || (bizKey = c1538300q1Z.getBizKey()) == null) {
                            bizKey = "host";
                        }
                        C1431080nEd.LIZJ(str, bizKey);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                        String uuid = this.LIZ;
                        Intrinsics.checkNotNullParameter(uuid, "uuid");
                        PerformanceTiming performanceTimingLIZ = C1431080nEd.LIZ(uuid);
                        performanceTimingLIZ.setEngineType(hybridType.getHybridName());
                        performanceTimingLIZ.setViewRef(new WeakReference<>(view));
                        if (str != null) {
                            performanceTimingLIZ.setPageType(str);
                        }
                    }
                }, new CommonLifecycle() { // from class: X.0obM
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInit(C1538300q1Z annieContext) {
                        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                        super.onInit(annieContext);
                        C1483770obc c1483770obc = C1483770obc.LIZIZ;
                        String url = annieContext.getUrl();
                        String str = "";
                        if (url == null) {
                            url = "";
                        }
                        String type = annieContext.getType();
                        if (type != null) {
                            str = type;
                        }
                        c1483770obc.LIZ(url, str, annieContext.getBizKey());
                        c1483770obc.LIZIZ();
                    }
                }, new CommonLifecycle() { // from class: X.0nCs
                    public C1538300q1Z LIZ;

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onBeforeOpenContainer() throws JSONException {
                        LIZ("begin");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInit(C1538300q1Z annieContext) {
                        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                        this.LIZ = annieContext;
                    }

                    public final void LIZ(String str) throws JSONException {
                        String url;
                        String str2;
                        String monitorID;
                        C1429820nCb c1429820nCb;
                        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                        C1538300q1Z c1538300q1Z = this.LIZ;
                        String str3 = "";
                        if (c1538300q1Z == null || (url = c1538300q1Z.getUrl()) == null) {
                            url = "";
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("stage", str);
                        JSONObject jSONObject2 = new JSONObject();
                        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get("host");
                        if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str2 = c1429820nCb.LIZ) == null) {
                            str2 = "88888";
                        }
                        jSONObject2.put("virtual_aid", str2);
                        C1538300q1Z c1538300q1Z2 = this.LIZ;
                        if (c1538300q1Z2 != null && (monitorID = c1538300q1Z2.getMonitorID()) != null) {
                            str3 = monitorID;
                        }
                        interfaceC1458630nx4LJZ.LIZIZ(null, "annie_container_load_url", url, jSONObject, null, null, jSONObject2, 2, str3);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z) throws JSONException {
                        LIZ("page_start");
                    }
                });
                final InterfaceC1483010oaO interfaceC1483010oaO = C1482680oZr.LIZ;
                if (interfaceC1483010oaO != null) {
                    listMutableListOf.add(new CommonLifecycle(interfaceC1483010oaO) { // from class: X.0oa9
                        public final InterfaceC1483010oaO LIZ;
                        public String LIZIZ;

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadSuccess(View view) {
                            this.LIZ.onLoadSuccess(view, this.LIZIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(interfaceC1483010oaO, "bcl");
                            this.LIZ = interfaceC1483010oaO;
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadFail(View view, String str, String str2) {
                            this.LIZ.onLoadFail(view, str, str2);
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                            Intrinsics.checkNotNullParameter(scheme, "scheme");
                            Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                            if (z) {
                                scheme = fallbackUrl;
                            }
                            this.LIZIZ = scheme;
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                            super.onAttachView(view, hybridType, str);
                            this.LIZ.onAttachView(view, this.LIZIZ);
                        }
                    });
                }
                CopyOnWriteArrayList<InterfaceC1483050oaS> copyOnWriteArrayList = C1482680oZr.LIZIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                Iterator<InterfaceC1483050oaS> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().provide());
                }
                listMutableListOf.addAll(arrayList);
                return listMutableListOf;
            }
        }, "host");
        Annie.LJIIL(InterfaceC1539270q38.class, new InterfaceC1539270q38() { // from class: X.0obL
            @Override // X.InterfaceC1539270q38
            public final void LJJLIIIJILLIZJL(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                C1483770obc.LIZIZ.LJ(url);
            }

            @Override // X.InterfaceC1539270q38
            public final void LJJIJIL(String str, String str2, String str3) {
                C1483770obc.LIZIZ.LIZLLL(str, str2, str3);
            }

            @Override // X.InterfaceC1539270q38
            public final void LJLIIIL(AnnieCard view, String url, String str, String str2) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(view, "view");
                C1483770obc.LIZIZ.LIZJ(view, url, str, str2);
            }
        }, "host");
        JSBridgeService.INSTANCE.registerExternalMethodFactory(new BaseJSBridgeMethodFactory() { // from class: X.0mtj
            public final String LIZ = "AnnieMonitorCommonEnv";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulSpecifiedMethods(final IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("getPerfTiming", new BaseStatefulMethod.Provider() { // from class: X.0mtk
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new GetPerfTimingMethod(manager);
                    }
                }));
            }
        });
    }
}
