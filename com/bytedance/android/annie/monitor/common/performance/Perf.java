package com.bytedance.android.annie.monitor.common.performance;

import X.C1223310hpW;
import X.C1429820nCb;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C20342314by;
import X.C547820LTt;
import X.C925940a5t;
import X.InterfaceC1458630nx4;
import X.InterfaceC1482660oZp;
import X.InterfaceC1483380oaz;
import X.InterfaceC1483400ob1;
import X.InterfaceC1483780obd;
import X.InterfaceC20342514c0;
import Y.ACallableS428S0100000_41;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Single;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS11S3000000_41;
import kotlin.jvm.internal.ALambdaS21S3100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class Perf implements InterfaceC1483780obd {
    public static volatile boolean LJFF;
    public static final Perf LIZ = new Perf();
    public static final Map<String, C547820LTt> LIZIZ = new ConcurrentHashMap();
    public static final Rect LIZJ = new Rect();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(4));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(5));
    public static final AtomicInteger LJI = new AtomicInteger();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(38));

    public static C20342314by LJII() {
        Object value = LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-config>(...)");
        return (C20342314by) value;
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZIZ() {
        LJI(AFLambdaS339S0000000_41.get$arr$(3));
    }

    public static JSONObject LJFF() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        InterfaceC20342514c0 interfaceC20342514c0 = (InterfaceC20342514c0) Annie.LJIIIZ(InterfaceC20342514c0.class, "host");
        jSONObject.put("cpu_rate", interfaceC20342514c0.getCpuRate());
        jSONObject.put("cpu_speed", interfaceC20342514c0.getCpuSpeed());
        JSONObject jSONObjectPut = jSONObject.put("temperature", Float.valueOf(interfaceC20342514c0.getTemperature()));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().let {\n     …)\n            }\n        }");
        return jSONObjectPut;
    }

    public static void LJI(Function0 function0) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
            return;
        }
        Single singleSubscribeOn = Single.fromCallable(new ACallableS428S0100000_41(function0, 0)).subscribeOn(Schedulers.single());
        C925940a5t c925940a5t = Functions.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn.subscribe(c925940a5t, c925940a5t), "fromCallable(block).subs…unctions.emptyConsumer())");
    }

    public static void LJIIIIZZ(String str) {
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread = ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(" : ");
        sb.append(str);
        C1484260ocP.LIZLLL("AnniePerformanceMonitor", StringBuilderCache.release(sb), false);
    }

    @Override // X.InterfaceC1483780obd
    public final void LJ(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String strLIZ = C1223310hpW.LIZ(pageUrl);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Object objRemove = concurrentHashMap.remove(strLIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageLeave() looping=");
        sb.append(LJFF);
        sb.append(", pages.size=");
        sb.append(concurrentHashMap.size());
        sb.append(", evict=");
        sb.append(objRemove);
        sb.append(", url=");
        sb.append(strLIZ);
        LJIIIIZZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZ(String str, String str2, String str3) {
        LJI(new ALambdaS11S3000000_41(str, str2, str3, 1));
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZLLL(String str, String str2, String str3) {
        LJI(new ALambdaS11S3000000_41(str, str2, str3, 0));
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZJ(final AnnieCard view, final String pageUrl, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(view, "view");
        final int iHashCode = view.hashCode();
        LJI(new Function0<Unit>() { // from class: com.bytedance.android.annie.monitor.common.performance.Perf$stopMonitorFPS$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strLIZ = C1223310hpW.LIZ(pageUrl);
                Perf perf = Perf.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopMonitorFPS(view=");
                sb.append(iHashCode);
                sb.append(", url=");
                sb.append(strLIZ);
                sb.append(')');
                Perf.LJIIIIZZ(StringBuilderCache.release(sb));
                ((InterfaceC20342514c0) Annie.LJIIIZ(InterfaceC20342514c0.class, "host")).stopMonitorFPS("annie_initial_fps", new ALambdaS21S3100000_41(strLIZ, str, str2, view, 1));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(final String str, final String str2, final String str3, final WeakReference weakReference) throws JSONException {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loop fps: looping=");
        sb.append(LJFF);
        sb.append(", view=");
        Object obj = weakReference.get();
        if (obj != null) {
            numValueOf = Integer.valueOf(obj.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", url=");
        sb.append(C1223310hpW.LIZ(str));
        LJIIIIZZ(StringBuilderCache.release(sb));
        if (((ConcurrentHashMap) LIZIZ).isEmpty()) {
            return;
        }
        if (LJFF) {
            if (LJII().LJ() != 0) {
                AtomicInteger atomicInteger = LJI;
                if (atomicInteger.incrementAndGet() > LJII().LJ()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "dead-loop");
                    jSONObject.put("count", atomicInteger.get());
                    LJIIJ(0, null, null, "event_annie_perf_runtime_status", str3, jSONObject);
                    LJII().LJI();
                    return;
                }
                return;
            }
            return;
        }
        LJFF = true;
        LJI.set(0);
        ((InterfaceC20342514c0) Annie.LJIIIZ(InterfaceC20342514c0.class, "host")).startMonitorFPS("annie_cyclic_fps");
        ((Handler) LJ.getValue()).postDelayed(new Runnable() { // from class: com.bytedance.android.annie.monitor.common.performance.Perf$loopMonitorFPS$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((InterfaceC20342514c0) Annie.LJIIIZ(InterfaceC20342514c0.class, "host")).stopMonitorFPS("annie_cyclic_fps", new ALambdaS21S3100000_41(str, str2, str3, (String) weakReference, (WeakReference<View>) 0));
            }
        }, Math.max(2000L, LJII().LJ));
    }

    public static void LJIIJ(int i, String str, String engineType, String str2, String str3, JSONObject jSONObject) throws JSONException {
        boolean z;
        C1429820nCb c1429820nCb;
        String str4;
        C1429820nCb c1429820nCb2;
        String str5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report: metric=");
        sb.append(jSONObject);
        sb.append(", event=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str);
        LJIIIIZZ(StringBuilderCache.release(sb));
        int i2 = 0;
        if (engineType != null && !StringsKt__StringsKt.isBlank(engineType)) {
            z = false;
        } else {
            z = true;
        }
        String str6 = "88888";
        if (z) {
            InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("engine_type", IHybridComponent.HybridType.H5.toMonitorString());
            JSONObject jSONObject3 = new JSONObject();
            AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(str3);
            if (annieBizConfig != null && (c1429820nCb2 = annieBizConfig.LIZIZ) != null && (str5 = c1429820nCb2.LIZ) != null) {
                str6 = str5;
            }
            jSONObject3.put("virtual_aid", str6);
            if (C1482800oa3.LIZIZ().LIZ.LIZ) {
                i = 0;
            }
            interfaceC1458630nx4LJZ.LIZIZ(null, str2, str, jSONObject2, jSONObject, null, jSONObject3, i, null);
            return;
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("engine_type", engineType);
        JSONObject jSONObject5 = new JSONObject();
        AnnieBizConfig annieBizConfig2 = C1482800oa3.LIZJ.get(str3);
        if (annieBizConfig2 != null && (c1429820nCb = annieBizConfig2.LIZIZ) != null && (str4 = c1429820nCb.LIZ) != null) {
            str6 = str4;
        }
        jSONObject5.put("virtual_aid", str6);
        if (!C1482800oa3.LIZIZ().LIZ.LIZ) {
            i2 = i;
        }
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        if (Intrinsics.areEqual(engineType, "lynx")) {
            ((InterfaceC1483380oaz) Annie.LJIIIZ(InterfaceC1483380oaz.class, "host")).LJIIJ(null, str2, str, jSONObject4, jSONObject, jSONObject5, i2);
        } else {
            ((InterfaceC1483400ob1) Annie.LJIIIZ(InterfaceC1483400ob1.class, "host")).LJIIJ(null, str2, str, jSONObject4, jSONObject, jSONObject5, i2);
        }
    }
}
