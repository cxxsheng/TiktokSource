package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18OG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OG implements C0H2H {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Set LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    @Override // X.C0H2H
    public final Object fetch() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("$$APP_ID", this.LIZ);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
            if (this.LIZJ) {
                str = "success";
            } else {
                str = "failed";
            }
            jSONObject.put("$$UPLOAD_STATUS", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.eng.Sender$1", "fet", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C18OG(String str, Set set, boolean z) {
        this.LIZ = str;
        this.LIZIZ = set;
        this.LIZJ = z;
    }
}
