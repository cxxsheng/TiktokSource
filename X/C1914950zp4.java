package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newdetail.task.TaskStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0zp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914950zp4 {
    public int LIZIZ;
    public boolean LJ;
    public final String LIZ = "";
    public final Map<String, String> LIZJ = new LinkedHashMap();
    public final Map<String, C1914970zp6> LIZLLL = new LinkedHashMap();

    public final void LIZIZ(String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (this.LIZLLL.containsKey(taskName) || !this.LIZJ.containsKey(taskName)) {
            return;
        }
        String str = (String) ((LinkedHashMap) this.LIZJ).get(taskName);
        if (str == null) {
            str = "lv3";
        }
        C1914970zp6 c1914970zp6 = new C1914970zp6(taskName, str);
        this.LIZIZ++;
        this.LIZLLL.put(taskName, c1914970zp6);
    }

    public final void LIZ(String taskName, TaskStatus status) {
        Object objCreateFailure;
        List list;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(status, "status");
        C1914970zp6 c1914970zp6 = (C1914970zp6) ((LinkedHashMap) this.LIZLLL).get(taskName);
        if (c1914970zp6 != null) {
            TaskStatus taskStatus = c1914970zp6.LIZJ;
            TaskStatus taskStatus2 = TaskStatus.NOT_KNOWN;
            if (taskStatus == taskStatus2) {
                c1914970zp6.LIZJ = status;
                int i = this.LIZIZ - 1;
                this.LIZIZ = i;
                if (!this.LJ && i <= 0) {
                    TaskStatus taskStatus3 = TaskStatus.FAIL;
                    TaskStatus taskStatus4 = TaskStatus.SUCCESS;
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("lv1", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(taskStatus3, new ArrayList()), TuplesKt.to(taskStatus2, new ArrayList()), TuplesKt.to(taskStatus4, new ArrayList()))), TuplesKt.to("lv2", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(taskStatus3, new ArrayList()), TuplesKt.to(taskStatus2, new ArrayList()), TuplesKt.to(taskStatus4, new ArrayList()))), TuplesKt.to("lv3", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(taskStatus3, new ArrayList()), TuplesKt.to(taskStatus2, new ArrayList()), TuplesKt.to(taskStatus4, new ArrayList()))));
                    for (C1914970zp6 c1914970zp62 : ((LinkedHashMap) this.LIZLLL).values()) {
                        Map map = (Map) mapMutableMapOf.get(c1914970zp62.LIZIZ);
                        if (map != null && (list = (List) map.get(c1914970zp62.LIZJ)) != null) {
                            if (c1914970zp62.LIZJ.getValue() < taskStatus4.getValue()) {
                                taskStatus4 = c1914970zp62.LIZJ;
                            }
                            list.add(c1914970zp62.LIZ);
                        }
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("page_status", C1914980zp7.LIZ(taskStatus4));
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lv1", "lv2", "lv3"})) {
                            Map map2 = (Map) mapMutableMapOf.get(str);
                            if (map2 != null) {
                                JSONArray jSONArray = new JSONArray();
                                List list2 = (List) map2.get(TaskStatus.FAIL);
                                List list3 = (List) map2.get(TaskStatus.NOT_KNOWN);
                                TaskStatus taskStatus5 = TaskStatus.SUCCESS;
                                List list4 = (List) map2.get(taskStatus5);
                                if (list2 != null && list2.size() > 0) {
                                    Iterator it = list2.iterator();
                                    while (it.hasNext()) {
                                        jSONArray.put((String) it.next());
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str);
                                    sb.append("_status");
                                    eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb), C1914980zp7.LIZ(TaskStatus.FAIL));
                                } else if (list3 != null && list3.size() > 0) {
                                    Iterator it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        jSONArray.put((String) it2.next());
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str);
                                    sb2.append("_status");
                                    eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb2), C1914980zp7.LIZ(TaskStatus.NOT_KNOWN));
                                } else if (list4 != null && list4.size() > 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(str);
                                    sb3.append("_status");
                                    eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb3), C1914980zp7.LIZ(taskStatus5));
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(str);
                                    sb4.append("_status");
                                    eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb4), "empty");
                                }
                                jSONObject.put(str, jSONArray);
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("error_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.ta.poi95", "r", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                    eventMapBuilderNewBuilder.appendParam("is_fmp_complete", "0");
                    if (!TextUtils.isEmpty(this.LIZ)) {
                        String str2 = this.LIZ;
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ(str2, mapBuilder);
                        String str3 = this.LIZ;
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            for (Map.Entry<String, String> entry : mapBuilder2.entrySet()) {
                                jSONObject2.put(entry.getKey(), entry.getValue());
                            }
                            C1285320jRX c1285320jRX = new C1285320jRX();
                            c1285320jRX.LIZ = str3;
                            c1285320jRX.LIZJ = jSONObject2;
                            ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.ta.poi95", "upsla", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl, str3);
                        }
                    }
                    this.LJ = true;
                }
            }
        }
    }
}
