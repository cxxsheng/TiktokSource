package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268760j0p implements InterfaceC1267070iy6 {
    public File LIZ;
    public C1268830j0w LIZIZ;
    public final JSONObject LIZJ = new JSONObject();
    public boolean LIZLLL;

    public final void LIZIZ(long j, File file, boolean z) {
        String str;
        synchronized (this.LIZJ) {
            try {
                JSONObject jSONObjectOptJSONObject = this.LIZJ.optJSONObject("current_message");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    this.LIZJ.put("current_message", jSONObjectOptJSONObject);
                    if (z) {
                        str = "message is running";
                    } else {
                        str = "no message running";
                    }
                    jSONObjectOptJSONObject.put("message", str);
                }
                jSONObjectOptJSONObject.put("currentMessageCost", j);
                jSONObjectOptJSONObject.put("currentMessageCpu", -1);
                this.LIZ = file;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.loo5.LooperMessageManager$CollectionStateCurrent", "dumpBlockedMessage", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (file != null) {
                FileUtils.LJIIIIZZ(new File(file, "current.json"), this.LIZJ);
            }
        }
    }

    @Override // X.InterfaceC1267070iy6
    public final InterfaceC1267070iy6 LIZ(Message message, long j, long j2, long j3) {
        File file;
        C1268830j0w c1268830j0w = new C1268830j0w();
        this.LIZIZ = c1268830j0w;
        c1268830j0w.LJ = j;
        c1268830j0w.LJFF = j2;
        c1268830j0w.LIZ(message, j3);
        synchronized (this.LIZJ) {
            try {
                JSONObject jSONObject = (JSONObject) this.LIZJ.opt("current_message");
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                    this.LIZJ.put("current_message", jSONObject);
                }
                C1268830j0w c1268830j0w2 = this.LIZIZ;
                String str = c1268830j0w2.LIZIZ;
                if (str == null && (str = c1268830j0w2.LIZ) == null) {
                    str = "no message running";
                }
                jSONObject.put("message", str);
                jSONObject.put("currentMessageLastCost", this.LIZIZ.LJ);
                jSONObject.put("currentMessageLastCpu", this.LIZIZ.LJFF);
                file = this.LIZ;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.loo5.LooperMessageManager$CollectionStateCurrent", "updateBlockedMessage", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (file != null) {
                FileUtils.LJIIIIZZ(new File(file, "current.json"), this.LIZJ);
            }
        }
        if (!this.LIZLLL) {
            return new C1268750j0o();
        }
        return null;
    }
}
