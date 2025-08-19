package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OLX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OLX {
    public static final Map<Integer, ICommonSearchViewHolderFactory> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;

    public static ICommonSearchViewHolderFactory LIZ(int i) throws JSONException {
        if (!LIZIZ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("register_status", LIZ.isEmpty() ? 1 : 0);
            ApmAgent.monitorEvent("ec_search_vh_register_status", jSONObject, null, null);
            LIZIZ = true;
        }
        Map<Integer, ICommonSearchViewHolderFactory> map = LIZ;
        if (map.isEmpty()) {
            C0OLW.LIZ();
        }
        return (ICommonSearchViewHolderFactory) ((LinkedHashMap) map).get(Integer.valueOf(i));
    }

    public static void LIZIZ(ICommonSearchViewHolderFactory holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            Map<Integer, ICommonSearchViewHolderFactory> map = LIZ;
            if (!map.containsKey(Integer.valueOf(holder.getItemType()))) {
                map.put(Integer.valueOf(holder.getItemType()), holder);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.h.ecs29", "regvholfac2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
