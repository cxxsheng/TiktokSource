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

/* renamed from: X.0jOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283690jOu {
    public String LIZ;
    public long LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public String LJ = LiveAudienceAvatarConfig.DEFAULT;
    public List<C1283690jOu> LJFF = new ArrayList();
    public final /* synthetic */ C1283680jOt LJI;

    public final String LIZ() {
        String str = this.LIZ;
        String strLJI = this.LJI.LJI(str);
        if (strLJI != null) {
            str = strLJI;
        }
        if (str.contains(this.LJI.LIZ)) {
            return str.replace(this.LJI.LIZ, "internal");
        }
        if (!str.contains(this.LJI.LIZJ)) {
            return str;
        }
        return str.replace(this.LJI.LIZJ, "external");
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, LIZ());
            jSONObject.put("size", this.LIZIZ);
            jSONObject.put("size_rate", this.LIZJ);
            jSONObject.put("is_folder", this.LIZLLL);
            jSONObject.put("report_type", this.LJ);
            if (!((ArrayList) this.LJFF).isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((ArrayList) this.LJFF).iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C1283690jOu) it.next()).LIZIZ());
                }
                jSONObject.put("next_disk", jSONArray);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.dis4.DiskStatistics$DiskInfoNode", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public C1283690jOu(C1283680jOt c1283680jOt) {
        this.LJI = c1283680jOt;
    }
}
