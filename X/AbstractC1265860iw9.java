package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1265860iw9 {
    public static final ConcurrentLinkedQueue<AbstractC1265860iw9> LIZ = new ConcurrentLinkedQueue<>();
    public static volatile boolean LIZIZ = false;
    public static final LinkedList<C1265870iwA> LIZJ = new LinkedList<>();

    public abstract void LIZ();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(final CrashType crashType, final JSONObject jSONObject) {
        LIZJ.add(new Object(crashType, jSONObject) { // from class: X.0iwA
            public final CrashType LIZ;

            {
                this.LIZ = crashType;
                if (crashType == CrashType.LAUNCH) {
                    JSONArray jSONArray = (JSONArray) jSONObject.opt("data");
                    if (jSONArray != null) {
                        jSONArray.optJSONObject(0);
                    } else {
                        new JSONObject();
                    }
                }
                jSONObject.optJSONObject("header");
            }
        });
        ConcurrentLinkedQueue<AbstractC1265860iw9> concurrentLinkedQueue = LIZ;
        if (!concurrentLinkedQueue.isEmpty()) {
            Iterator<AbstractC1265860iw9> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploadHandler", "afterUploadOne", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
