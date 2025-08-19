package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.10i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19361210i7 {
    public final boolean LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public final Map<Integer, Set<String>> LIZLLL = new HashMap();
    public final Map<Integer, Set<String>> LJ = new HashMap();
    public final Map<Integer, Integer> LJFF = new HashMap();
    public final Map<Integer, Long> LJI = new LinkedHashMap();

    public static String LIZJ(int i) {
        return i != 1 ? i != 2 ? i != 4 ? i != Integer.MAX_VALUE ? "" : "load_to_target" : "load_more" : "load_latest" : "refresh";
    }

    public C19361210i7(boolean z) {
        this.LIZ = z;
    }

    public final Set<String> LIZ(int i) {
        Set<String> set = (Set) ((HashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        ((HashMap) this.LIZLLL).put(Integer.valueOf(i), hashSet);
        return hashSet;
    }

    public final Set<String> LIZIZ(int i) {
        Set<String> set = (Set) ((HashMap) this.LJ).get(Integer.valueOf(i));
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        ((HashMap) this.LJ).put(Integer.valueOf(i), hashSet);
        return hashSet;
    }

    public static void LIZLLL(String str, JSONObject jSONObject, boolean z) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.profile.panda.monitorV2.PandaTabLoadMonitor", "com.ss.android.ugc.aweme.profile.panda.monitorV2.PandaTabLoadMonitor", "report", "(Lorg/json/JSONObject;Ljava/lang/String;Z)V", "0");
        if (z) {
            ApmAgent.monitorEvent(str, jSONObject, null, null);
        }
    }
}
