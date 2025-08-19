package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.base.exception.UninitializedException;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* renamed from: X.0inE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260330inE {
    public static InterfaceC1260370inI LIZ;

    public static JSONObject LIZ(int i, long j, String str) {
        String str2;
        InterfaceC1260370inI interfaceC1260370inI = LIZ;
        if (interfaceC1260370inI != null) {
            C1258090ijc c1258090ijc = ((C1260360inH) interfaceC1260370inI).LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("currentTimeMs", j);
            jSONObject.put("utcTimeDiff", JarvisClock.realUTCTimeDiff());
            jSONObject.put("recentJarvisResumedNs", Jarvis.LIZJ);
            jSONObject.put("sceneId", String.valueOf(i));
            jSONObject.put("processId", Process.myPid());
            jSONObject.put("processName", C0H7P.LIZ(C1260390inK.LIZ()));
            if (c1258090ijc != null) {
                InterfaceC1258260ijt interfaceC1258260ijt = c1258090ijc.LIZLLL;
                if (interfaceC1258260ijt != null) {
                    jSONObject.put("buildTime", ((C1260310inC) interfaceC1258260ijt).LIZ("buildTime"));
                }
                jSONObject.put("appBootTimeMs", c1258090ijc.LIZ);
                jSONObject.put("updateVersionCode", c1258090ijc.LIZIZ);
            }
            if ("cprf_jarvis_sampling".equals(str)) {
                jSONObject.put("threadId", Process.myPid());
                jSONObject.put("threadName", C0H7P.LIZ(C1260390inK.LIZ()));
                jSONObject.put("localDiffTimeMs", JarvisClock.getAnchorTime());
                jSONObject.put("version", 2);
                jSONObject.put("procStartTimeMs", JarvisClock.getProcStartUptimeMillis());
                if (c1258090ijc != null) {
                    InterfaceC1258260ijt interfaceC1258260ijt2 = c1258090ijc.LIZLLL;
                    if (interfaceC1258260ijt2 != null) {
                        jSONObject.put("bootType", ((C1260310inC) interfaceC1258260ijt2).LIZ("bootType"));
                        jSONObject.put(Scene.SCENE_SERVICE, ((C1260310inC) c1258090ijc.LIZLLL).LIZ(Scene.SCENE_SERVICE));
                        jSONObject.put("session", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("session"));
                        jSONObject.put("launch_time", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("launch_time"));
                    }
                    jSONObject.put("bootSource", (Object) null);
                    if (c1258090ijc.LIZJ == 64) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    jSONObject.put("is64Apk", str2);
                }
            }
            return jSONObject;
        }
        throw new UninitializedException("Deliver");
    }
}
