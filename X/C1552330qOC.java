package X;

import O.O;
import android.os.SystemClock;
import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qOC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552330qOC {
    public final List<String> LIZ;
    public final HashMap<String, AbstractC1552280qO7> LIZIZ;
    public final AtomicBoolean LIZJ;

    public static boolean LIZIZ() {
        Object objCreateFailure;
        boolean zLIZ;
        C155R c155r;
        try {
            C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
            if (c1554950qSQ != null && (c155r = (C155R) c1554950qSQ.LIZ(C155R.class)) != null) {
                zLIZ = c155r.LIZ();
            } else {
                zLIZ = true;
            }
            objCreateFailure = Boolean.valueOf(zLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.per30", "enahper2mix", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public C1552330qOC(List<String> mixEvents) {
        Intrinsics.checkNotNullParameter(mixEvents, "mixEvents");
        this.LIZ = mixEvents;
        this.LIZIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("res_loader_perf_template", new AbstractC1552280qO7() { // from class: X.0qOB
            @Override // X.AbstractC1552280qO7
            public final boolean LIZ(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                return true;
            }

            @Override // X.AbstractC1552280qO7
            public final void LIZLLL(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                Long lLIZ = accessor.LIZ(0L);
                if (lLIZ != null) {
                    long jLongValue = lLIZ.longValue();
                    if (jLongValue > 0) {
                        LIZJ(new C1552340qOD(jLongValue, accessor));
                    }
                }
            }

            @Override // X.AbstractC1552280qO7
            public final void LJ(long j, JSONObject result) throws JSONException {
                JSONObject jSONObject;
                C1103410ei8 c1103410ei8;
                Intrinsics.checkNotNullParameter(result, "result");
                C1552340qOD c1552340qOD = this.LJ;
                if (c1552340qOD != null && (c1103410ei8 = c1552340qOD.b) != null) {
                    jSONObject = c1103410ei8.LIZ;
                } else {
                    jSONObject = null;
                }
                JsonUtils.safePut(result, "res_template_dur", AbstractC1552280qO7.LIZIZ("res_template_dur", jSONObject));
            }
        }), TuplesKt.to("res_loader_perf", new AbstractC1552280qO7() { // from class: X.0qO8
            public int LJII;
            public long LJIIIIZZ;
            public long LJIIIZ;

            @Override // X.AbstractC1552280qO7
            public final boolean LIZ(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                String str = "";
                String strLJ = accessor.LJ("res_info.res_type", "");
                if (strLJ != null) {
                    str = strLJ;
                }
                return this.LIZJ.contains(str);
            }

            @Override // X.AbstractC1552280qO7
            public final void LIZLLL(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                Long lLIZ = accessor.LIZ(0L);
                if (lLIZ != null) {
                    long jLongValue = lLIZ.longValue();
                    if (jLongValue > 0) {
                        LIZJ(new C1552340qOD(jLongValue, accessor));
                    }
                }
            }

            @Override // X.AbstractC1552280qO7
            public final void LJ(long j, JSONObject result) throws JSONException {
                int i;
                long jLongValue;
                Intrinsics.checkNotNullParameter(result, "result");
                ArrayList arrayList = new ArrayList();
                List<C1552340qOD> list = this.LJFF;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Long lLIZJ = ((C1552340qOD) next).b.LIZJ(0L, "res_load_perf.res_load_finish");
                    if (lLIZJ != null) {
                        jLongValue = lLIZJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue < j) {
                        arrayList2.add(next);
                    }
                }
                int size = arrayList2.size();
                this.LJII = size;
                if (size > 0) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1552340qOD c1552340qOD = (C1552340qOD) next2;
                        if (i < this.LIZIZ) {
                            arrayList.add(AbstractC1552280qO7.LIZIZ("sub_res_dur", c1552340qOD.b.LIZ));
                        }
                        this.LJIIIIZZ += c1552340qOD.a;
                        i = i2;
                    }
                    this.LJIIIZ = this.LJIIIIZZ / this.LJII;
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePut(jSONObject, "res_dur_avg", this.LJIIIZ);
                JsonUtils.safePut(jSONObject, "res_count", this.LJII);
                JsonUtils.safePut(jSONObject, "res_dur_sum", this.LJIIIIZZ);
                JsonUtils.safePut(jSONObject, "sub_res_dur_list", new JSONArray((Collection) arrayList));
                JsonUtils.safePut(result, "sub_res_dur", jSONObject);
            }
        }), TuplesKt.to("jsbPerfV2", new AbstractC1552280qO7() { // from class: X.0qOA
            public int LJII;
            public long LJIIIIZZ;
            public long LJIIIZ;

            @Override // X.AbstractC1552280qO7
            public final boolean LIZ(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                String str = "";
                String strLJ = accessor.LJ("info.jsb_name", "");
                if (strLJ != null) {
                    str = strLJ;
                }
                return this.LIZLLL.contains(str);
            }

            @Override // X.AbstractC1552280qO7
            public final void LIZLLL(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                Long lLIZJ = accessor.LIZJ(0L, "perf.jsb_call");
                if (lLIZJ != null) {
                    long jLongValue = lLIZJ.longValue();
                    if (jLongValue > 0) {
                        LIZJ(new C1552340qOD(jLongValue, accessor));
                    }
                }
            }

            @Override // X.AbstractC1552280qO7
            public final void LJ(long j, JSONObject result) throws JSONException {
                int i;
                long jLongValue;
                long jLongValue2;
                Intrinsics.checkNotNullParameter(result, "result");
                ArrayList arrayList = new ArrayList();
                List<C1552340qOD> list = this.LJFF;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list.iterator();
                while (true) {
                    i = 0;
                    long jLongValue3 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Long lLIZJ = ((C1552340qOD) next).b.LIZJ(0L, "perf.jsb_func_call_end");
                    if (lLIZJ != null) {
                        jLongValue3 = lLIZJ.longValue();
                    }
                    if (jLongValue3 < j) {
                        arrayList2.add(next);
                    }
                }
                int size = arrayList2.size();
                this.LJII = size;
                if (size > 0) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1552340qOD c1552340qOD = (C1552340qOD) next2;
                        if (i < this.LIZIZ) {
                            JSONObject jSONObject = new JSONObject();
                            Long lLIZJ2 = c1552340qOD.b.LIZJ(0L, "perf.jsb_func_call_start");
                            if (lLIZJ2 != null) {
                                jLongValue = lLIZJ2.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            jSONObject.put("request_start", jLongValue);
                            Long lLIZJ3 = c1552340qOD.b.LIZJ(0L, "perf.jsb_callback_call_start");
                            if (lLIZJ3 != null) {
                                jLongValue2 = lLIZJ3.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            jSONObject.put("request_end", jLongValue2);
                            arrayList.add(jSONObject);
                        }
                        this.LJIIIIZZ += c1552340qOD.a;
                        i = i2;
                    }
                    this.LJIIIZ = this.LJIIIIZZ / this.LJII;
                }
                JSONObject jSONObject2 = new JSONObject();
                JsonUtils.safePut(jSONObject2, "request_dur_avg", this.LJIIIZ);
                JsonUtils.safePut(jSONObject2, "request_count", this.LJII);
                JsonUtils.safePut(jSONObject2, "request_dur_sum", this.LJIIIIZZ);
                JsonUtils.safePut(jSONObject2, "request_dur_list", new JSONArray((Collection) arrayList));
                JsonUtils.safePut(result, "request_dur", jSONObject2);
            }
        }), TuplesKt.to("jsbPerf", new AbstractC1552280qO7() { // from class: X.0qO9
            public int LJII;
            public long LJIIIIZZ;
            public long LJIIIZ;

            @Override // X.AbstractC1552280qO7
            public final boolean LIZ(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                String str = "";
                String strLJ = accessor.LJ("bridge_name", "");
                if (strLJ != null) {
                    str = strLJ;
                }
                return this.LIZLLL.contains(str);
            }

            @Override // X.AbstractC1552280qO7
            public final void LIZLLL(C1103410ei8 accessor) {
                Intrinsics.checkNotNullParameter(accessor, "accessor");
                Long lLIZJ = accessor.LIZJ(0L, "cost_time");
                if (lLIZJ != null) {
                    long jLongValue = lLIZJ.longValue();
                    if (jLongValue > 0) {
                        LIZJ(new C1552340qOD(jLongValue, accessor));
                    }
                }
            }

            @Override // X.AbstractC1552280qO7
            public final void LJ(long j, JSONObject result) throws JSONException {
                int i;
                long jLongValue;
                long jLongValue2;
                Intrinsics.checkNotNullParameter(result, "result");
                ArrayList arrayList = new ArrayList();
                List<C1552340qOD> list = this.LJFF;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list.iterator();
                while (true) {
                    i = 0;
                    long jLongValue3 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Long lLIZJ = ((C1552340qOD) next).b.LIZJ(0L, "callback_ts");
                    if (lLIZJ != null) {
                        jLongValue3 = lLIZJ.longValue();
                    }
                    if ((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + jLongValue3 < j) {
                        arrayList2.add(next);
                    }
                }
                int size = arrayList2.size();
                this.LJII = size;
                if (size > 0) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1552340qOD c1552340qOD = (C1552340qOD) next2;
                        if (i < this.LIZIZ) {
                            JSONObject jSONObject = new JSONObject();
                            String str = "";
                            String strLJ = c1552340qOD.b.LJ("request_url", "");
                            if (strLJ != null) {
                                str = strLJ;
                            }
                            jSONObject.put("request_url", str);
                            long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                            Long lLIZJ2 = c1552340qOD.b.LIZJ(0L, "invoke_ts");
                            if (lLIZJ2 != null) {
                                jLongValue = lLIZJ2.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            jSONObject.put("request_start", jCurrentTimeMillis + jLongValue);
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                            Long lLIZJ3 = c1552340qOD.b.LIZJ(0L, "callback_ts");
                            if (lLIZJ3 != null) {
                                jLongValue2 = lLIZJ3.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            jSONObject.put("request_end", jCurrentTimeMillis2 + jLongValue2);
                            arrayList.add(jSONObject);
                        }
                        this.LJIIIIZZ += c1552340qOD.a;
                        i = i2;
                    }
                    this.LJIIIZ = this.LJIIIIZZ / this.LJII;
                }
                JSONObject jSONObject2 = new JSONObject();
                JsonUtils.safePut(jSONObject2, "request_dur_avg", this.LJIIIZ);
                JsonUtils.safePut(jSONObject2, "request_count", this.LJII);
                JsonUtils.safePut(jSONObject2, "request_dur_sum", this.LJIIIIZZ);
                JsonUtils.safePut(jSONObject2, "request_dur_list", new JSONArray((Collection) arrayList));
                JsonUtils.safePut(result, "request_dur", jSONObject2);
            }
        }));
        this.LIZJ = new AtomicBoolean(true);
    }

    public final void LIZ(CommonEvent event) {
        JSONObject jsonObject;
        AbstractC1552280qO7 abstractC1552280qO7;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZIZ() && this.LIZJ.get() && this.LIZ.contains(event.getEventType())) {
            String eventType = event.getEventType();
            BaseNativeInfo nativeInfo = event.getNativeInfo();
            if (nativeInfo != null && (jsonObject = nativeInfo.toJsonObject()) != null && (abstractC1552280qO7 = this.LIZIZ.get(eventType)) != null) {
                synchronized (abstractC1552280qO7.LJI) {
                    C1103410ei8 c1103410ei8 = new C1103410ei8(jsonObject);
                    if (!abstractC1552280qO7.LIZ(c1103410ei8)) {
                        return;
                    }
                    abstractC1552280qO7.LIZLLL(c1103410ei8);
                }
            }
        }
    }

    public final void LIZJ(long j, String hybridType, JSONObject result) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        if (LIZIZ() && this.LIZJ.get()) {
            this.LIZJ.compareAndSet(true, false);
            JsonUtils.safePut(result, "fmp_end", j);
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                AbstractC1552280qO7 abstractC1552280qO7 = this.LIZIZ.get(it.next());
                if (abstractC1552280qO7 != null) {
                    try {
                        synchronized (abstractC1552280qO7.LJI) {
                            CollectionsKt__MutableCollectionsJVMKt.sort(abstractC1552280qO7.LJFF);
                            abstractC1552280qO7.LJ(j, result);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.abs25", "res", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        MonitorLog.e("PerfMixHandler", O.C("result error: ", thM1869exceptionOrNullimpl.getMessage()));
                    }
                }
            }
        }
    }
}
