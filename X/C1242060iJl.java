package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.logbook.solidify.AbsKevaAccessor;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessaUsage;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242060iJl extends AbsKevaAccessor {
    public static final C1242060iJl LIZIZ = new C1242060iJl();

    public C1242060iJl() {
        super("SecLogbookTessa", 0);
    }

    static {
        long jLongValue;
        CopyOnWriteArrayList<Long> copyOnWriteArrayList;
        Long l;
        C1242170iJw c1242170iJw = new C1242170iJw();
        c1242170iJw.LIZ = System.nanoTime();
        c1242170iJw.LIZIZ = 0L;
        C1241910iJW c1241910iJW = C1242120iJr.LIZ;
        long jLIZIZ = C1242120iJr.LIZIZ.LIZIZ() * 1024;
        C02HY c02hy = C02HY.LIZJ;
        if (C02HY.LIZIZ == null) {
            c02hy.LIZLLL();
        } else {
            c02hy.getClass();
        }
        ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap = C02HY.LIZIZ;
        if (concurrentHashMap == null) {
            Intrinsics.throwNpe();
        }
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, RouterTessaUsage>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue().LIZ.get(7));
        }
        final long jSumOfLong = CollectionsKt___CollectionsKt.sumOfLong(arrayList);
        if (jSumOfLong > jLIZIZ) {
            try {
                List<String> listLIZJ = C02HY.LIZJ.LIZJ();
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                while (jSumOfLong > jLIZIZ / 2) {
                    ArrayList arrayList3 = (ArrayList) listLIZJ;
                    if (i >= arrayList3.size()) {
                        break;
                    }
                    C02HY c02hy2 = C02HY.LIZJ;
                    String str = (String) arrayList3.get(i);
                    if (C02HY.LIZIZ == null) {
                        c02hy2.LIZLLL();
                    } else {
                        c02hy2.getClass();
                    }
                    ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap2 = C02HY.LIZIZ;
                    if (concurrentHashMap2 == null) {
                        Intrinsics.throwNpe();
                    }
                    RouterTessaUsage routerTessaUsage = concurrentHashMap2.get(str);
                    if (routerTessaUsage != null && (copyOnWriteArrayList = routerTessaUsage.LIZ) != null && (l = copyOnWriteArrayList.get(7)) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    jSumOfLong -= jLongValue;
                    ((InterfaceC1241000iI3) LIZIZ.LIZ.getValue()).remove((String) arrayList3.get(i));
                    arrayList2.add(arrayList3.get(i));
                    i++;
                }
                C02HY c02hy3 = C02HY.LIZJ;
                if (C02HY.LIZIZ == null) {
                    c02hy3.LIZLLL();
                } else {
                    c02hy3.getClass();
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    ((InterfaceC1241000iI3) C02HY.LIZJ.LIZ.getValue()).remove(str2);
                    ConcurrentHashMap<String, RouterTessaUsage> concurrentHashMap3 = C02HY.LIZIZ;
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(str2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.logbook.solidify.TessaKevaAccessor", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        final long jNanoTime = (c1242170iJw.LIZIZ + (System.nanoTime() - c1242170iJw.LIZ)) / 1000000;
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iJq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z = C1236240iAN.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("size", jSumOfLong);
                jSONObject.put("duration", jNanoTime);
                jSONObject.put("phase", "init");
                jSONObject.put("asset_type", "rou");
                jSONObject.put("report_version", "v2");
                C1241910iJW c1241910iJW2 = C1242120iJr.LIZ;
                C1236240iAN.LIZIZ(jSONObject, Integer.valueOf(C1242120iJr.LIZIZ.LJII()), "squirtle_perf_event");
            }
        });
    }
}
