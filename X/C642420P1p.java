package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0P1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642420P1p {
    public static String LIZ(List list) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C642430P1q c642430P1q = (C642430P1q) it.next();
                if (c642430P1q != null) {
                    jSONArray.put(new JSONObject().put("uid", c642430P1q.LIZIZ).put("left", c642430P1q.LIZLLL).put("top", c642430P1q.LJ).put("width", c642430P1q.LJFF).put("height", c642430P1q.LJI).put("zOrder", c642430P1q.LJIILIIL).put("mute", c642430P1q.LJIIJJI).put("roomId", c642430P1q.LJIJJ));
                }
            }
            return jSONArray.toString();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.AndroidStreamMixerManager$Companion", "convertMixStreamLayout", "org/json/JSONException", ProfileManager.VERSION);
            C0P9S.LIZIZ("AndroidStreamMixerManager", "create layout json message happen exception: " + e);
            return null;
        }
    }
}
