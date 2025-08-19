package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.MetricReportOptAB;
import com.ss.android.ugc.aweme.launcher.config.impl.MetricCenterConfigGetServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.spi.IMetricCenterConfigGetService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289380jY5 {
    public static final C1289350jY2 LIZ = new C458370HrU<Long>() { // from class: X.0jY2
        @Override // X.C458370HrU
        public final Long LIZIZ() {
            return Long.valueOf(MetricCenterConfigGetServiceImpl.LIZJ().getLimit());
        }
    };
    public static final C1289370jY4 LIZIZ = new C458370HrU<Boolean>() { // from class: X.0jY4
        @Override // X.C458370HrU
        public final Boolean LIZIZ() {
            IMetricCenterConfigGetService iMetricCenterConfigGetServiceLIZJ = MetricCenterConfigGetServiceImpl.LIZJ();
            if (iMetricCenterConfigGetServiceLIZJ.getEnable() != null) {
                return iMetricCenterConfigGetServiceLIZJ.getEnable();
            }
            return Boolean.FALSE;
        }
    };
    public static final Map<String, Integer> LIZJ = new HashMap();
    public static final C1289340jY1 LIZLLL = new C458370HrU<Map<String, Integer>>() { // from class: X.0jY1
        @Override // X.C458370HrU
        public final Map<String, Integer> LIZIZ() {
            IMetricCenterConfigGetService iMetricCenterConfigGetServiceLIZJ = MetricCenterConfigGetServiceImpl.LIZJ();
            if (iMetricCenterConfigGetServiceLIZJ.LIZ() != null) {
                return iMetricCenterConfigGetServiceLIZJ.LIZ();
            }
            return new HashMap();
        }
    };
    public static final C1289360jY3 LJ = new C458370HrU<InterfaceC1289410jY8>() { // from class: X.0jY3
        @Override // X.C458370HrU
        public final InterfaceC1289410jY8 LIZIZ() {
            C1289380jY5.LIZ.LIZ();
            C1289380jY5.LIZIZ.LIZ();
            C1289380jY5.LIZLLL.LIZ();
            MetricCenterConfigGetServiceImpl.LIZJ().LIZIZ();
            return C1289290jXw.LIZ;
        }
    };
    public static final Map<String, C1289390jY6> LJFF = new ConcurrentHashMap();
    public static final LinkedList<C1289390jY6> LJI = new LinkedList<>();

    public static void LIZLLL() throws JSONException {
        if (!LIZIZ.LIZ().booleanValue()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJFF;
        if (concurrentHashMap.size() > 0) {
            for (C1289390jY6 c1289390jY6 : concurrentHashMap.values()) {
                c1289390jY6.LJFF = 2;
                c1289390jY6.LJII = 2;
                c1289390jY6.LJI = System.currentTimeMillis() - c1289390jY6.LJ;
                LJIIIIZZ(c1289390jY6);
            }
            ((ConcurrentHashMap) LJFF).clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0jY9] */
    public static void LJIIIIZZ(final C1289390jY6 c1289390jY6) throws JSONException {
        C1289360jY3 c1289360jY3 = LJ;
        if (c1289360jY3.LIZ() != null) {
            if (C156000bz.LIZ) {
                c1289360jY3.LIZ().LIZJ(new Runnable() { // from class: X.0jY9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C1289380jY5.LJIIIZ(c1289390jY6);
                    }
                });
            } else {
                LJIIIZ(c1289390jY6);
            }
        }
    }

    public static void LJII(C1289390jY6 c1289390jY6) throws JSONException {
        String str;
        String str2;
        if (!LIZIZ.LIZ().booleanValue()) {
            return;
        }
        LJIIIIZZ(c1289390jY6);
        if (TextUtils.isEmpty(c1289390jY6.LIZIZ)) {
            str = c1289390jY6.LIZ;
        } else {
            str = c1289390jY6.LIZIZ;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJFF;
        concurrentHashMap.remove(str);
        if (concurrentHashMap.size() > 0) {
            for (C1289390jY6 c1289390jY62 : concurrentHashMap.values()) {
                if (System.currentTimeMillis() - c1289390jY62.LJ > LIZ.LIZ().longValue()) {
                    c1289390jY62.LJFF = 3;
                    c1289390jY62.LJI = System.currentTimeMillis() - c1289390jY62.LJ;
                    LJIIIIZZ(c1289390jY6);
                    if (TextUtils.isEmpty(c1289390jY62.LIZIZ)) {
                        str2 = c1289390jY62.LIZ;
                    } else {
                        str2 = c1289390jY62.LIZIZ;
                    }
                    ((ConcurrentHashMap) LJFF).remove(str2);
                }
            }
        }
    }

    public static void LJIIJ(C1289390jY6 c1289390jY6) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, c1289390jY6.LIZ);
            jSONObject.put("sub_scene", c1289390jY6.LIZIZ);
            jSONObject.put("duration", c1289390jY6.LJI);
            jSONObject.put("status", c1289390jY6.LJFF);
            jSONObject.put("is_first", c1289390jY6.LIZJ);
            int i = c1289390jY6.LIZLLL;
            if (i >= 0) {
                jSONObject.put("pull_type", i);
            }
            int i2 = c1289390jY6.LJII;
            if (i2 >= 0) {
                jSONObject.put(MiPushCommandMessage.KEY_REASON, i2);
            }
            JSONObject jSONObject2 = c1289390jY6.LJIIIZ;
            if (jSONObject2 == null) {
                if (c1289390jY6.LJIIIIZZ >= 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("status", c1289390jY6.LJIIIIZZ);
                    jSONObject.put("net_info", jSONObject3);
                }
            } else {
                jSONObject.put("net_info", jSONObject2);
            }
            JSONObject jSONObject4 = c1289390jY6.LJIIJ;
            if (jSONObject4 != null) {
                jSONObject.put("scene_info", jSONObject4);
            }
            C1289360jY3 c1289360jY3 = LJ;
            if (c1289360jY3.LIZ() != null) {
                c1289360jY3.LIZ().LIZIZ(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.api7.met23", "sensy", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIIZ(C1289390jY6 c1289390jY6) throws JSONException {
        Lazy lazy = MetricReportOptAB.LIZIZ;
        if (((C1233370i5k) lazy.getValue()).LIZIZ()) {
            C1289360jY3 c1289360jY3 = LJ;
            if (c1289360jY3.LIZ() != null) {
                if (!c1289360jY3.LIZ().isReady()) {
                    LinkedList<C1289390jY6> linkedList = LJI;
                    synchronized (linkedList) {
                        if (linkedList.size() > ((C1233370i5k) lazy.getValue()).LIZ()) {
                            linkedList.poll();
                            c1289360jY3.LIZ().LIZ(true);
                        }
                        linkedList.add(c1289390jY6);
                    }
                    return;
                }
                if (c1289360jY3.LIZ().LIZLLL()) {
                    LinkedList<C1289390jY6> linkedList2 = LJI;
                    if (linkedList2.size() > 0) {
                        synchronized (linkedList2) {
                            if (linkedList2.size() > 0) {
                                Iterator<C1289390jY6> it = linkedList2.iterator();
                                while (it.hasNext()) {
                                    LJIIJ(it.next());
                                    it.remove();
                                }
                                LJ.LIZ().LIZ(false);
                            }
                        }
                    }
                    LJIIJ(c1289390jY6);
                    return;
                }
                LinkedList<C1289390jY6> linkedList3 = LJI;
                if (linkedList3.size() > 0) {
                    synchronized (linkedList3) {
                        if (linkedList3.size() > 0) {
                            linkedList3.clear();
                            c1289360jY3.LIZ().LIZ(false);
                        }
                    }
                    return;
                }
                return;
            }
        }
        LJIIJ(c1289390jY6);
    }

    public static void LJIIL(String str, String str2) {
        String str3;
        if (!LIZIZ.LIZ().booleanValue() || !LIZ(str, str2)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str3 = str;
        } else {
            str3 = str2;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJFF;
        if (concurrentHashMap.get(str3) == null) {
            C1289390jY6 c1289390jY6 = new C1289390jY6();
            c1289390jY6.LIZ = str;
            c1289390jY6.LIZIZ = str2;
            c1289390jY6.LJ = System.currentTimeMillis();
            concurrentHashMap.put(str3, c1289390jY6);
        }
    }

    public static boolean LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        Integer num = LIZLLL.LIZ().get(strRelease);
        if (num == null || num.intValue() <= 0) {
            return true;
        }
        HashMap map = (HashMap) LIZJ;
        Integer num2 = (Integer) map.get(strRelease);
        if (num2 == null) {
            num2 = 0;
        }
        Integer numValueOf = Integer.valueOf(num2.intValue() + 1);
        map.put(strRelease, numValueOf);
        if (numValueOf.intValue() <= num.intValue()) {
            return true;
        }
        return false;
    }

    public static void LJ(int i, String str, String str2) {
        LJFF(1, str, str2, null);
    }

    public static void LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (!LIZIZ.LIZ().booleanValue()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "video_play";
        }
        C1289390jY6 c1289390jY6 = (C1289390jY6) ((ConcurrentHashMap) LJFF).get(str);
        if (c1289390jY6 != null) {
            c1289390jY6.LJI = System.currentTimeMillis() - c1289390jY6.LJ;
            c1289390jY6.LJFF = 1;
            c1289390jY6.LJII = NitaOptAB.OPEN_ALL;
            c1289390jY6.LJIIIZ = jSONObject;
            c1289390jY6.LJIIJ = jSONObject2;
            LJII(c1289390jY6);
        }
    }

    public static void LJI(String str, String str2, JSONObject jSONObject) {
        if (!LIZIZ.LIZ().booleanValue()) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        C1289390jY6 c1289390jY6 = (C1289390jY6) ((ConcurrentHashMap) LJFF).get(str);
        if (c1289390jY6 != null) {
            c1289390jY6.LJFF = 0;
            c1289390jY6.LJI = System.currentTimeMillis() - c1289390jY6.LJ;
            c1289390jY6.LJIIJ = jSONObject;
            LJII(c1289390jY6);
        }
    }

    public static void LIZIZ(int i, String str, String str2, JSONObject jSONObject) {
        if (!LIZIZ.LIZ().booleanValue()) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        C1289390jY6 c1289390jY6 = (C1289390jY6) ((ConcurrentHashMap) LJFF).get(str);
        if (c1289390jY6 != null) {
            c1289390jY6.LJI = System.currentTimeMillis() - c1289390jY6.LJ;
            c1289390jY6.LJFF = 1;
            c1289390jY6.LJII = 1;
            c1289390jY6.LJIIIIZZ = i;
            c1289390jY6.LJIIJ = jSONObject;
            LJII(c1289390jY6);
        }
    }

    public static void LJFF(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        if (!LIZIZ.LIZ().booleanValue()) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        C1289390jY6 c1289390jY6 = (C1289390jY6) ((ConcurrentHashMap) LJFF).get(str);
        if (c1289390jY6 != null) {
            c1289390jY6.LJFF = 2;
            c1289390jY6.LJI = System.currentTimeMillis() - c1289390jY6.LJ;
            c1289390jY6.LJII = i;
            c1289390jY6.LJIIJ = jSONObject;
            LJII(c1289390jY6);
        }
    }

    public static void LJIIJJI(int i, int i2, String str, String str2) {
        String str3;
        if (!LIZIZ.LIZ().booleanValue() || !LIZ(str, str2)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str3 = str;
        } else {
            str3 = str2;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJFF;
        if (concurrentHashMap.get(str3) == null) {
            C1289390jY6 c1289390jY6 = new C1289390jY6();
            c1289390jY6.LIZ = str;
            c1289390jY6.LIZIZ = str2;
            c1289390jY6.LIZLLL = i2;
            c1289390jY6.LIZJ = i;
            c1289390jY6.LJ = System.currentTimeMillis();
            concurrentHashMap.put(str3, c1289390jY6);
        }
    }
}
