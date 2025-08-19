package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IA6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IA6 {
    public final C0IAH LIZ;
    public long LIZIZ = 5000;
    public long LIZJ = 1800000;
    public final Map<String, JSONObject> LIZLLL = new HashMap();
    public final Map<String, JSONObject> LJ;
    public String LJFF;
    public final ReentrantLock LJI;

    public final void LIZ(String str) {
        byte[] bArrClientUnpackedBase64;
        if ((((HashMap) this.LIZLLL).isEmpty() || ((HashMap) this.LJ).isEmpty()) && (bArrClientUnpackedBase64 = Sword.clientUnpackedBase64(str)) != null && bArrClientUnpackedBase64.length != 0) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArrClientUnpackedBase64));
                Logger.debug();
                this.LJFF = jSONObject.optString("version", "");
                LIZIZ("fields", this.LIZLLL, jSONObject);
                int iOptInt = jSONObject.optInt("delay_sec", 0);
                if (iOptInt > 0) {
                    this.LIZIZ = iOptInt * 1000;
                }
                int iOptInt2 = jSONObject.optInt("dtrait_mem_ttl_sec", 0);
                if (iOptInt2 > 0) {
                    this.LIZJ = iOptInt2 * 1000;
                }
                LIZIZ("dtrait_fields", this.LJ, jSONObject);
                Logger.debug();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.ExtraLoaderConfigHandler", "parseConfigFields", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZJ(JSONObject jSONObject) {
        this.LJI.lock();
        try {
            try {
                if (jSONObject.optString("message", "").equals("ok")) {
                    String strOptString = jSONObject.optString("data");
                    if (!TextUtils.isEmpty(strOptString)) {
                        LIZLLL(strOptString);
                        LIZ(strOptString);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.ExtraLoaderConfigHandler", "parseLoaderConfig", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            this.LJI.unlock();
        }
    }

    public final void LIZLLL(String str) {
        C0IAH c0iah = this.LIZ;
        c0iah.getClass();
        try {
            c0iah.LJFF.putString("d_data", str);
            c0iah.LJFF.commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitCacheManager", "udis3ca", "java/lang/Exception", ProfileManager.VERSION);
        }
        C0IAH c0iah2 = this.LIZ;
        c0iah2.LIZIZ.writeLock().lock();
        try {
            ((HashMap) c0iah2.LIZLLL).put("d_data", str);
        } finally {
            c0iah2.LIZIZ.writeLock().unlock();
        }
    }

    public C0IA6(Context context, C0IAH c0iah) {
        HashMap map = new HashMap();
        this.LJ = map;
        this.LJFF = "";
        this.LJI = new ReentrantLock();
        this.LIZ = c0iah;
        LIZ(C0I8S.LIZ(context).getString("d_data", ""));
        if (Logger.debug()) {
            C0IAC.LIZJ(DTraitLogLevel.DEBUG, "[device]", "extra_loader_config_handler ", String.format("ExtraLoaderConfigHandler# init config from sp, dtraitFields: %s", new JSONObject(map)), null);
        }
    }

    public static void LIZIZ(String str, Map map, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i);
            map.put(jSONObject2.optString("name"), jSONObject2);
        }
    }
}
