package X;

import android.os.Message;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268770j0q {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ = Long.MAX_VALUE;
    public int LIZLLL;

    public void LIZJ(JSONObject jSONObject) throws JSONException {
        String str = this.LIZIZ;
        if (str != null) {
            jSONObject.put("callback", str);
        }
        String str2 = this.LIZ;
        if (str2 != null) {
            jSONObject.put("target", str2);
        }
        int i = this.LIZLLL;
        if (i != -1) {
            jSONObject.put("what", i);
        }
        long j = this.LIZJ;
        if (j != Long.MAX_VALUE) {
            jSONObject.put("when", j);
        }
    }

    public static long LIZIZ(Message message, long j) {
        if (message.getWhen() > 100) {
            return message.getWhen() - j;
        }
        return Long.MAX_VALUE;
    }

    public final void LIZ(Message message, long j) {
        if (message == null) {
            return;
        }
        if (message.getTarget() != null) {
            this.LIZ = message.getTarget().getClass().getName();
        }
        if (message.getCallback() != null) {
            String name = message.getCallback().getClass().getName();
            this.LIZIZ = name;
            if (name.startsWith("Y.ARunnable")) {
                String string = message.getCallback().toString();
                if (string.charAt(0) >= '0' && string.charAt(0) <= '9') {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.LIZIZ);
                    sb.append(".run$");
                    for (int i = 0; i < string.length() && string.charAt(i) != '_'; i++) {
                        sb.append(string.charAt(i));
                    }
                    this.LIZIZ = sb.toString();
                }
            }
        }
        this.LIZJ = LIZIZ(message, j);
        this.LIZLLL = message.what;
    }
}
