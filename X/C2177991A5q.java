package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2177991A5q {
    public final String LIZIZ;
    public long LIZLLL;
    public IOException LJI;
    public BaseHttpRequestInfo LJIIJJI;
    public int LIZ = -1;
    public final long LIZJ = System.currentTimeMillis();
    public int LJ = 0;
    public int LJFF = -1;
    public String LJII = "";
    public long LJIIIIZZ = -1;
    public Boolean LJIIIZ = Boolean.FALSE;
    public long LJIIJ = -1;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", this.LIZIZ);
            jSONObject.put("start", this.LIZJ);
            jSONObject.put("end", this.LIZLLL);
            jSONObject.put("net_error", this.LJ);
            jSONObject.put("code", this.LJFF);
            IOException iOException = this.LJI;
            if (iOException != null) {
                String message = iOException.getMessage();
                if (!TextUtils.isEmpty(message) && message.length() > 64) {
                    message = message.substring(0, 64);
                }
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, message);
            }
            jSONObject.put("dispatch", this.LJIIIIZZ);
            jSONObject.put("dpHost", this.LJII);
            if (this.LJIIIZ.booleanValue()) {
                jSONObject.put("sentAlready", true);
            }
            long j = this.LJIIJ;
            if (j > 0) {
                jSONObject.put("cleanUpTime", j);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.ConcurrentCronetSsCall$ConnectionAttempts", "tj", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public C2177991A5q(String str) {
        this.LIZIZ = str;
    }
}
