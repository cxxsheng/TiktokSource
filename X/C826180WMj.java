package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826180WMj {
    public static final ReentrantLock LIZ = new ReentrantLock();
    public static final List<JSONObject> LIZIZ = new LinkedList();

    public static void LIZ(float f, float f2, float f3, float f4, int i, long j) throws JSONException {
        ReentrantLock reentrantLock;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", j);
            jSONObject.put("force", f);
            jSONObject.put("majorRadius", f2);
            jSONObject.put("phase", i);
            jSONObject.put("x", f3);
            jSONObject.put("y", f4);
            try {
                try {
                    reentrantLock = LIZ;
                    reentrantLock.lockInterruptibly();
                    ((LinkedList) LIZIZ).add(jSONObject);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.UserMotionManager", "collectUserMotion", "java/lang/InterruptedException", ProfileManager.VERSION);
                    reentrantLock = LIZ;
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                LIZ.unlock();
                throw th;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.UserMotionManager", "collectUserMotion", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e2);
        }
    }
}
