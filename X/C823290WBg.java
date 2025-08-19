package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.lancet.MemoryOptLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.memory.OptJSONStringer;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823290WBg extends JSONObject {
    public C823290WBg() {
    }

    @Override // org.json.JSONObject
    public final synchronized Iterator<String> keys() {
        return super.keys();
    }

    @Override // org.json.JSONObject
    public final synchronized String toString() {
        return LIZ(this);
    }

    @Override // org.json.JSONObject
    public final synchronized Object get(String str) {
        return super.get(str);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONArray getJSONArray(String str) {
        return super.getJSONArray(str);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject getJSONObject(String str) {
        return super.getJSONObject(str);
    }

    @Override // org.json.JSONObject
    public final synchronized Object opt(String str) {
        return super.opt(str);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONArray optJSONArray(String str) {
        return super.optJSONArray(str);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject optJSONObject(String str) {
        return super.optJSONObject(str);
    }

    @Override // org.json.JSONObject
    public final synchronized Object remove(String str) {
        return super.remove(str);
    }

    public static String LIZ(JSONObject jSONObject) {
        boolean z;
        StringBuilder sb;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return super.toString();
        }
        if (ObjMemoryOptAB.LIZIZ() && OptJSONStringer.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return super.toString();
        }
        if (jSONObject == null) {
            throw new NullPointerException("toString");
        }
        try {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(MemoryOptLancet.stringBuilderInitSize);
            }
            OptJSONStringer optJSONStringer = new OptJSONStringer(sb);
            OptJSONStringer.LIZ(optJSONStringer, jSONObject);
            String string = optJSONStringer.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
                return string;
            }
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.ThreadSafeJSONObject", "INVOKESPECIAL_com_ss_android_deviceregister_base_ThreadSafeJSONObject_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject accumulate(String str, Object obj) {
        return super.accumulate(str, C0WNS.LIZ(obj));
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject put(String str, double d) {
        return super.put(str, d);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject putOpt(String str, Object obj) {
        return super.putOpt(str, C0WNS.LIZ(obj));
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject put(String str, long j) {
        return super.put(str, j);
    }

    public C823290WBg(JSONObject jSONObject, String[] strArr) {
        for (String str : strArr) {
            Object objOpt = jSONObject.opt(str);
            if (objOpt != null) {
                try {
                    putOpt(str, objOpt);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.ThreadSafeJSONObject", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject put(String str, boolean z) {
        return super.put(str, z);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject put(String str, int i) {
        return super.put(str, i);
    }

    @Override // org.json.JSONObject
    public final synchronized JSONObject put(String str, Object obj) {
        return super.put(str, C0WNS.LIZ(obj));
    }
}
