package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0vj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757460vj3 {
    public int LIZ;
    public Object LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final boolean LIZ(Object obj) {
        if (obj != null) {
            try {
                switch (this.LIZJ) {
                    case 1:
                        this.LIZIZ = Integer.valueOf(Integer.parseInt(obj.toString()));
                        break;
                    case 2:
                        this.LIZIZ = Long.valueOf(Long.parseLong(obj.toString()));
                        break;
                    case 3:
                        this.LIZIZ = Float.valueOf(Float.parseFloat(obj.toString()));
                        break;
                    case 4:
                        this.LIZIZ = obj.toString();
                        break;
                    case 5:
                        this.LIZIZ = new JSONObject((String) obj);
                        break;
                    case 6:
                        this.LIZIZ = new JSONArray((String) obj);
                        break;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.mo.dyn43", "uva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }
}
