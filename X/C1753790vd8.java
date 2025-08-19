package X;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753790vd8 {
    public static boolean LIZ;
    public static boolean LIZIZ = true;
    public static final C1753960vdP LIZJ = new C1753960vdP();

    public static void LIZLLL() {
        LIZIZ = false;
    }

    public static boolean LIZIZ() {
        return LIZ;
    }

    public static boolean LIZJ() {
        return LIZIZ;
    }

    public static void LIZ() {
        C1753960vdP c1753960vdP = LIZJ;
        if (c1753960vdP.LIZ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c1753960vdP.LIZ;
            c1753960vdP.LIZ = 0L;
            if (jCurrentTimeMillis > 0) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cost_duration", jCurrentTimeMillis);
                JSONObject jSONObject3 = new JSONObject();
                ApmAgent.monitorEvent("im_first_init_event", jSONObject, jSONObject2, jSONObject3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("first init category=");
                sb.append(jSONObject);
                sb.append(" metric=");
                sb.append(jSONObject2);
                sb.append(" extra=");
                sb.append(jSONObject3);
                IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJ(RecyclerView recyclerView, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (recyclerView != null && SettingsManager.getInstance().getIntValue("im_rv_stat_sample_rate", 2) > 0 && new Random().nextInt(100) < SettingsManager.getInstance().getIntValue("im_rv_stat_sample_rate", 2)) {
            try {
                LJFF(recyclerView, scene);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.com198", "sta12rvcandbi", "java/lang/Exception", ProfileManager.VERSION);
                HashMap map = new HashMap();
                map.put("trace", e.toString());
                map.put(Scene.SCENE_SERVICE, scene);
                C568800MCl.LJIIJ("rv_list_pref_error", map);
            }
        }
    }

    public static void LJFF(RecyclerView recyclerView, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SparseArray sparseArray = (SparseArray) Reflect.on(recyclerView.getRecycledViewPool()).get("mScrap", new Class[0]);
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            Object obj = sparseArray.get(iKeyAt);
            Long l = (Long) Reflect.on(obj).get("mCreateRunningAverageNs", new Class[0]);
            Long l2 = (Long) Reflect.on(obj).get("mBindRunningAverageNs", new Class[0]);
            HashMap map = new HashMap();
            map.put("view_type", String.valueOf(iKeyAt));
            map.put(Scene.SCENE_SERVICE, str);
            long j = 1000000;
            map.put("create_duration", String.valueOf(l.longValue() / j));
            map.put("bind_duration", String.valueOf(l2.longValue() / j));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("statisticsRvCreateAndBindInner scene=");
            sb.append(str);
            sb.append(" duration=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" params=");
            sb.append(map);
            IMLog.LIZIZ("ImLog_Perf", StringBuilderCache.release(sb));
            C1866710yZG.LJFF("rv_list_pref", map);
        }
    }
}
