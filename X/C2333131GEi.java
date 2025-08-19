package X;

import android.view.View;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.CubeTimingVersion;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TimingHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1GEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333131GEi implements ICubeListener {
    public final Function1<? super C1GEV, Unit> a;
    public long b;
    public long c;
    public long d;
    public long e;
    public final long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4890m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public final Map<String, Long> s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, Object> f4891t;
    public final Map<String, Object> u;
    public final CubeTimingVersion v;
    public IPoiLynxKitDelegate w;
    public long x;

    public C2333131GEi() {
        this(null, 4194303);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeReadTemplate() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeUpdateProps(Map<String, Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void loadTemplateError(Throwable th) {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onBeforeLoadTransformLynxKitParams(LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onBeforeUpdateData(Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onDataUpdated(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadSuccess(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadUriSucceed(String uri, CubeContext context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLynxViewAndJSRuntimeDestroy() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLynxViewClientDestroy() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onPageStart(String str, CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onPageUpdate(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onRuntimeReady(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onUpdateDataWithoutChange(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void afterRender() {
        this.f4890m = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeLoadTemplate() {
        this.h = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onInitDataEnd() {
        this.r = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeRender() {
        String schema;
        LynxView lynxView;
        CubeContext cubeContext;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ;
        this.k = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeRender url:");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.w;
        View viewRealView = null;
        if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null && (cubeInternalSchemaModelLIZJ = cubeContext.LIZJ()) != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        ALog.i("Cube", StringBuilderCache.release(sb));
        if (this.d <= 0) {
            long j = this.x;
            if (j > 0) {
                this.d = j;
            }
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.w;
        if (iPoiLynxKitDelegate2 != null) {
            viewRealView = iPoiLynxKitDelegate2.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
            extraTimingInfo.mOpenTime = this.d;
            extraTimingInfo.mPrepareTemplateStart = this.h;
            extraTimingInfo.mPrepareTemplateEnd = this.k;
            extraTimingInfo.mContainerInitStart = this.f;
            extraTimingInfo.mContainerInitEnd = this.g;
            lynxView.setExtraTiming(extraTimingInfo);
            return;
        }
        ALog.e("Cube", "beforeRender CubeTiming beforeLoadTemplate lynxview not found");
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x04a6  */
    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void beforeDestroy() {
        /*
            Method dump skipped, instructions count: 1533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2333131GEi.beforeDestroy():void");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void loadTemplateReady(ResourceInfo resourceInfo) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        this.j = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadStart(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.l = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onFirstScreen(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.d("Cube", "onFirstScreen");
        this.n = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeCreateLynxView(CubeContext cubeContext, IPoiLynxKitDelegate delegate) {
        Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.i = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLynxKitDelegateCreated(CubeContext cubeContext, IPoiLynxKitDelegate delegate) {
        Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.g = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
        Object obj;
        Object obj2;
        long jLongValue;
        Number number;
        Map map2;
        Intrinsics.checkNotNullParameter(context, "context");
        String schema = null;
        if (map != null) {
            obj = map.get("setup_timing");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            obj2 = map2.get("draw_end");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
            jLongValue = number.longValue();
        } else {
            jLongValue = 0;
        }
        this.o = jLongValue;
        if (map != null) {
            this.f4891t.putAll(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxSetupTiming:");
        sb.append(GsonUtil.toJsonElement(this.f4891t));
        sb.append("\nurl:");
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = context.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        }
        sb.append(schema);
        ALog.d("Cube", StringBuilderCache.release(sb));
    }

    public C2333131GEi(Function1 function1, int i) {
        long j;
        long jCurrentTimeMillis;
        LinkedHashMap extraTiming;
        LinkedHashMap lynxSetupTiming;
        function1 = (i & 1) != 0 ? null : function1;
        if ((i & 2) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        long j2 = (i & 4) == 0 ? 0L : -1L;
        if ((i & 32) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((524288 & i) != 0) {
            extraTiming = new LinkedHashMap();
        } else {
            extraTiming = null;
        }
        if ((1048576 & i) != 0) {
            lynxSetupTiming = new LinkedHashMap();
        } else {
            lynxSetupTiming = null;
        }
        LinkedHashMap lynxUpdateTiming = (i & 2097152) != 0 ? new LinkedHashMap() : null;
        Intrinsics.checkNotNullParameter(extraTiming, "extraTiming");
        Intrinsics.checkNotNullParameter(lynxSetupTiming, "lynxSetupTiming");
        Intrinsics.checkNotNullParameter(lynxUpdateTiming, "lynxUpdateTiming");
        this.a = function1;
        this.b = j;
        this.c = j2;
        this.d = 0L;
        this.e = 0L;
        this.f = jCurrentTimeMillis;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.f4890m = 0L;
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = 0L;
        this.r = 0L;
        this.s = extraTiming;
        this.f4891t = lynxSetupTiming;
        this.u = lynxUpdateTiming;
        this.v = CubeTimingVersion.V2;
    }

    public static void LIZ(C2333131GEi c2333131GEi, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c2333131GEi.d <= 0) {
            c2333131GEi.d = j;
        }
        if (c2333131GEi.b <= 0) {
            c2333131GEi.b = j2;
        }
        if (c2333131GEi.e <= 0) {
            c2333131GEi.e = jCurrentTimeMillis;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
        String schema;
        CubeContext cubeContext;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterReadTemplate url:");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.w;
        if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null && (cubeInternalSchemaModelLIZJ = cubeContext.LIZJ()) != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        ALog.i("Cube", StringBuilderCache.release(sb));
        System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onTimingUpdate(CubeContext context, Map<String, Object> map, Map<String, Long> map2, String str) {
        Long l;
        long jLongValue;
        Long l2;
        long jLongValue2;
        Object obj;
        Object obj2;
        Number number;
        Map map3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt__StringsJVMKt.equals("__lynx_timing_actual_fmp", str, true)) {
            String schema = null;
            if (map2 != null) {
                l = map2.get("set_state_trigger");
            } else {
                l = null;
            }
            if (!(l instanceof Number)) {
                l = null;
            }
            long jLongValue3 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.p = jLongValue;
            if (map2 != null) {
                l2 = map2.get("draw_end");
            } else {
                l2 = null;
            }
            if ((l2 instanceof Number) && l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            this.q = jLongValue2;
            if (map2 != null) {
                this.u.putAll(map2);
            }
            if (map != null) {
                this.f4891t.putAll(map);
            }
            if (this.o <= 0) {
                if (map != null) {
                    obj = map.get("setup_timing");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map3 = (Map) obj) != null) {
                    obj2 = map3.get("draw_end");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
                    jLongValue3 = number.longValue();
                }
                this.o = jLongValue3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTimingUpdate url:");
            CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = context.LIZJ();
            if (cubeInternalSchemaModelLIZJ != null) {
                schema = cubeInternalSchemaModelLIZJ.getSchema();
            }
            sb.append(schema);
            ALog.d("Cube", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onTimingUpdate,flag:");
            sb2.append(str);
            sb2.append(",timingInfo:");
            sb2.append(GsonUtil.toJsonElement(map));
            sb2.append(",updateTiming:");
            sb2.append(GsonUtil.toJsonElement(map2));
            ALog.d("Cube", StringBuilderCache.release(sb2));
        }
    }
}
