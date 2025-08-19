package X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.lynx.util.JsonConvertHelper;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.aweme.hunter.background_js.BackgroundRuntimeState;
import com.bytedance.ies.ugc.aweme.hunter.background_js.ErrorType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxBackgroundRuntime;
import com.lynx.tasm.LynxError;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GSN, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSN implements LifecycleEventObserver {
    public static final /* synthetic */ int p = 0;
    public LynxBackgroundRuntime a;
    public String b;
    public String c;
    public C1BZV d;
    public C1GRD e;
    public C1GRE f;
    public Uri g;
    public final C1GRG h;
    public final Set<C1GRE> i;
    public final String j;
    public BackgroundRuntimeState k;
    public final List<Pair<String, Object>> l;

    /* renamed from: m, reason: collision with root package name */
    public C1GSR f4894m;
    public boolean n;
    public double o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GSN.LIZJ():void");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277600Anb.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LIZIZ("appBecomeActive", null);
            }
        } else if (this.n) {
            this.n = false;
        } else {
            LIZIZ("appResignActive", null);
        }
    }

    public final void LIZIZ(final String eventName, final Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BackgroundRuntimeState backgroundRuntimeState = this.k;
        if (backgroundRuntimeState != BackgroundRuntimeState.INIT && backgroundRuntimeState != BackgroundRuntimeState.LOADING) {
            if (backgroundRuntimeState == BackgroundRuntimeState.SUCCESS) {
                C1802810wuC.LIZJ(new Runnable() { // from class: X.0pSd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        Object objCreateFailure;
                        LynxBackgroundRuntime lynxBackgroundRuntime = this.a;
                        if (lynxBackgroundRuntime != null) {
                            String str = eventName;
                            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                            Object obj2 = obj;
                            JSONObject jSONObject = new JSONObject();
                            if (obj2 != null) {
                                if (!(obj2 instanceof CharSequence) && !(obj2 instanceof JSONObject) && !(obj2 instanceof JSONArray)) {
                                    if (obj2 instanceof ReadableMap) {
                                        JsonConvertHelper.INSTANCE.getClass();
                                        jSONObject.put("data", JsonConvertHelper.LIZJ((ReadableMap) obj2));
                                    } else if (obj2 instanceof ReadableArray) {
                                        JsonConvertHelper.INSTANCE.getClass();
                                        jSONObject.put("data", JsonConvertHelper.LIZIZ((ReadableArray) obj2));
                                    } else {
                                        jSONObject.put("data", new JSONObject());
                                    }
                                } else {
                                    jSONObject.put("data", obj2);
                                }
                            }
                            try {
                                javaOnlyArray.pushMap(JsonConvertHelper.INSTANCE.jsonToReact(jSONObject));
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.background_js.HunterBackgroundRuntime$sendJSEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("error===>");
                                sb.append(thM1869exceptionOrNullimpl.getMessage());
                                hybridLogger.e("EventHelper", StringBuilderCache.release(sb), null, null);
                            }
                            lynxBackgroundRuntime.sendGlobalEvent(str, javaOnlyArray);
                        }
                    }
                });
                return;
            }
            if (backgroundRuntimeState != BackgroundRuntimeState.ERROR && backgroundRuntimeState != BackgroundRuntimeState.DESTROY) {
                return;
            }
            ((ArrayList) this.l).add(new Pair(eventName, obj));
            C1802810wuC.LIZJ(new Runnable() { // from class: X.1GSJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C1GSN c1gsn = this.a;
                    String str = c1gsn.c;
                    C1BZV c1bzv = c1gsn.d;
                    C1GRD c1grd = c1gsn.e;
                    C1GRE c1gre = c1gsn.f;
                    c1gsn.c = str;
                    c1gsn.d = c1bzv;
                    c1gsn.e = c1grd;
                    c1gsn.f = c1gre;
                    AnnieXLynxModelBuilder.LJFF.getClass();
                    c1gsn.b = C1527680pkR.LIZ();
                    c1gsn.g = Uri.parse(c1gsn.c);
                    c1gsn.i.clear();
                    c1gsn.f4894m = new C1GSR();
                    Set<C1GRE> set = c1gsn.i;
                    set.add(c1gsn.h);
                    C1GRE c1gre2 = c1gsn.f;
                    if (c1gre2 != null) {
                        Intrinsics.checkNotNull(c1gre2);
                        set.add(c1gre2);
                    }
                    c1gsn.k = BackgroundRuntimeState.INIT;
                    c1gsn.LIZJ();
                }
            });
            return;
        }
        ((ArrayList) this.l).add(new Pair(eventName, obj));
    }

    public final void LIZ(ErrorType errorType, String errorMessage) {
        this.k = BackgroundRuntimeState.ERROR;
        Iterator<C1GRE> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().LIZ(errorType, errorMessage);
        }
        this.f4894m.LIZJ.LJI(this.o);
        C1GSR c1gsr = this.f4894m;
        c1gsr.getClass();
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        c1gsr.LIZ.LJ(0);
        c1gsr.LIZ.LIZIZ(errorType.getType());
        c1gsr.LIZIZ.LIZ(errorMessage);
        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(c1gsr.LIZ);
        JSONObject jSONObjectAnyToJSONObject2 = FastJSONObject.anyToJSONObject(c1gsr.LIZJ);
        JSONObject jSONObjectAnyToJSONObject3 = FastJSONObject.anyToJSONObject(c1gsr.LIZIZ);
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        CustomInfo.Builder builder = new CustomInfo.Builder("hunter_background_runtime_create");
        builder.setBid("hunter");
        builder.setCategory(jSONObjectAnyToJSONObject);
        builder.setMetric(jSONObjectAnyToJSONObject2);
        builder.setExtra(jSONObjectAnyToJSONObject3);
        builder.setSample(0);
        hybridMultiMonitor.customReport(builder.build());
        Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
        ExtKt.merge(jSONObjectAnyToJSONObject, jSONObjectAnyToJSONObject2, false);
        ExtKt.merge(jSONObjectAnyToJSONObject, jSONObjectAnyToJSONObject3, false);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hunter_background_runtime_create", jSONObjectAnyToJSONObject, "com.bytedance.ies.ugc.aweme.hunter.background_js.report.BackgroundRuntimeReportInfo", "com.bytedance.ies.ugc.aweme.hunter.background_js.report.BackgroundRuntimeReportInfo", "reportError", "(Lcom/bytedance/ies/ugc/aweme/hunter/background_js/ErrorType;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1GRG, java.lang.Object] */
    public C1GSN(String initSchema, C1BZV c1bzv, C1GRD c1grd, C1GRC c1grc) {
        Intrinsics.checkNotNullParameter(initSchema, "initSchema");
        AnnieXLynxModelBuilder.LJFF.getClass();
        this.b = C1527680pkR.LIZ();
        this.c = initSchema;
        this.d = c1bzv;
        this.e = c1grd;
        this.f = c1grc;
        this.g = Uri.parse(initSchema);
        ?? r1 = new C1GRE() { // from class: X.1GRG
            @Override // com.lynx.tasm.LynxBackgroundRuntimeClient
            public final void onReceivedError(LynxError lynxError) {
                this.a.LIZ(ErrorType.JS_RUNTIME_ERROR, String.valueOf(lynxError));
            }
        };
        this.h = r1;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(r1);
        if (c1grc != null) {
            linkedHashSet.add(c1grc);
        }
        this.i = linkedHashSet;
        this.j = "default_bid";
        this.k = BackgroundRuntimeState.INIT;
        this.l = new ArrayList();
        this.f4894m = new C1GSR();
    }
}
