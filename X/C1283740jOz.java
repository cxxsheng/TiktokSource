package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283740jOz {
    public String LIZ;
    public long LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public String LJ = LiveAudienceAvatarConfig.DEFAULT;
    public List<C1283740jOz> LJFF = new ArrayList();

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String strReplace = this.LIZ;
            if (strReplace != null) {
                if (strReplace.contains(C1283730jOy.D)) {
                    strReplace = strReplace.replace(C1283730jOy.D, "internal");
                } else if (strReplace.contains(C1283730jOy.E)) {
                    strReplace = strReplace.replace(C1283730jOy.E, "external");
                }
            }
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strReplace);
            jSONObject.put("size", this.LIZIZ);
            jSONObject.put("size_rate", this.LIZJ);
            jSONObject.put("is_folder", this.LIZLLL);
            jSONObject.put("report_type", this.LJ);
            if (!((ArrayList) this.LJFF).isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((ArrayList) this.LJFF).iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C1283740jOz) it.next()).LIZ());
                }
                jSONObject.put("next_disk", jSONArray);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.StorageCollector$DiskInfoNode", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }
}
