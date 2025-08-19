package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.01xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C544801xb {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(String str) {
        boolean z;
        HashMap map;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new HashMap();
        }
        try {
            Map<String, Object> map2 = JsonExtKt.toMap(new JSONObject(str));
            if (map2 instanceof HashMap) {
                map = (HashMap) map2;
            } else {
                map = null;
            }
            if (map == null) {
                return new HashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.mov7", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }
}
