package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.application.AwemeApplicationImpl;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.JarvisUploader;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0inD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260320inD {
    public static InterfaceC1260380inJ LIZ;

    public static String LIZIZ() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1260390inK.LIZ()), "jarvis-deliver");
        file.mkdirs();
        File file2 = new File(file, String.valueOf(Process.myPid()));
        file2.mkdirs();
        File file3 = new File(file2, UUID.randomUUID().toString());
        file3.mkdirs();
        return file3.getAbsolutePath();
    }

    public static void LIZJ(File file) {
        if (file != null && file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        LIZJ(file2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LIZLLL(int i, long j, String str) {
        InterfaceC1260380inJ interfaceC1260380inJ = LIZ;
        if (interfaceC1260380inJ != null) {
            C1258350ik2 c1258350ik2 = (C1258350ik2) interfaceC1260380inJ;
            AwemeApplicationImpl awemeApplicationImpl = c1258350ik2.LIZ;
            JarvisUploader.LIZJ(awemeApplicationImpl.LIZ, new File(str), i, j, c1258350ik2.LIZIZ);
        }
    }

    public static JSONObject LIZ(int i, long j, JSONObject jSONObject) throws JSONException {
        String str;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("currentTimeMs", j);
            jSONObject2.put("version", 4);
            jSONObject2.put("sceneId", i);
            jSONObject2.put("processId", Process.myPid());
            jSONObject2.put("utcTimeDiff", JarvisClock.realUTCTimeDiff());
            C1258090ijc c1258090ijc = C1258090ijc.LJFF;
            if (c1258090ijc != null) {
                InterfaceC1258260ijt interfaceC1258260ijt = c1258090ijc.LIZLLL;
                if (interfaceC1258260ijt != null) {
                    jSONObject2.put("buildTime", ((C1260310inC) interfaceC1258260ijt).LIZ("buildTime"));
                    jSONObject2.put("bootType", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("bootType"));
                    jSONObject2.put(Scene.SCENE_SERVICE, ((C1260310inC) c1258090ijc.LIZLLL).LIZ(Scene.SCENE_SERVICE));
                    jSONObject2.put("session", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("session"));
                    jSONObject2.put("launch_time", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("launch_time"));
                    jSONObject2.put("cpuHw", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("cpuHw"));
                    jSONObject2.put("cpuCore", ((C1260310inC) c1258090ijc.LIZLLL).LIZ("cpuCore"));
                }
                jSONObject2.put("bootSource", (Object) null);
                if (c1258090ijc.LIZJ == 64) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject2.put("is64Apk", str);
                jSONObject2.put("appBootTimeMs", c1258090ijc.LIZ);
                jSONObject2.put("updateVersionCode", c1258090ijc.LIZIZ);
            }
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.deliver.FileDelivery", "buildExtras", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject2;
        }
    }
}
