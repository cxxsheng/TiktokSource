package X;

import android.os.Debug;
import android.text.TextUtils;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HTA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTA implements C0HTB {
    public static volatile C0HTA LJI;
    public final CopyOnWriteArraySet<String> LIZ = new CopyOnWriteArraySet<>();
    public final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;

    public static C0HTA LIZ() {
        if (LJI == null) {
            synchronized (C0HTA.class) {
                if (LJI == null) {
                    LJI = new C0HTA();
                }
            }
        }
        return LJI;
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.per1.ba.PerfFilterManager", "getPerfFiltersJson", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public final String LJ() {
        String strLIZ = ListUtils.LIZ(this.LIZ.toArray());
        if (!TextUtils.isEmpty(strLIZ)) {
            return strLIZ;
        }
        InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
        if (interfaceC1282620jNB != null) {
            return interfaceC1282620jNB.LIZJ();
        }
        return "";
    }

    public final JSONObject LIZLLL() throws JSONException {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            this.LIZJ = Debug.getNativeHeapAllocatedSize() / Config.DEFAULT_MAX_FILE_LENGTH;
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            long jFreeMemory = runtime.freeMemory();
            long j = runtime.totalMemory();
            this.LJ = jMaxMemory / Config.DEFAULT_MAX_FILE_LENGTH;
            long j2 = j - jFreeMemory;
            this.LJFF = j2 / Config.DEFAULT_MAX_FILE_LENGTH;
            if (j2 > jMaxMemory * 0.95f) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = z;
            jSONObject.put("apm_native_heap_size", this.LIZJ);
            jSONObject.put("apm_java_heap_leak", this.LIZLLL);
            jSONObject.put("apm_java_heap_used", this.LJFF);
            jSONObject.put("apm_java_heap_max", this.LJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.per1.ba.PerfFilterManager", "getRealTimeMemInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final JSONObject LIZJ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("RealRefreshRate", String.valueOf(C1289940jYz.LJ));
            jSONObject.put("RealMaxRefreshRate", String.valueOf(C1289940jYz.LJ));
            if (z) {
                C0HT4 c0ht4 = C0HT5.LIZ;
                c0ht4.LIZIZ(jSONObject);
                c0ht4.LIZ(jSONObject);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.per1.ba.PerfFilterManager", "getPerfFiltersJson", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
