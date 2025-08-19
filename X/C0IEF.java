package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0IEF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IEF implements InterfaceC466670IBq {
    public static final List<String> LJ = Collections.singletonList("CustomHeaderAdapter");
    public final C21664919jo LIZ;
    public volatile SharedPreferences LIZIZ;
    public volatile JSONObject LIZJ;
    public final InterfaceC466660IBp LIZLLL;

    public final SharedPreferences LIZJ() {
        if (this.LIZIZ == null && this.LIZ.LJIIIZ != null) {
            this.LIZIZ = KevaSpAopHook.getSharedPreferences(this.LIZ.LJIIIZ, C21663019jV.LIZIZ(this.LIZ, "header_custom"), 0);
        }
        return this.LIZIZ;
    }

    public final JSONObject LIZIZ() {
        if (this.LIZJ == null) {
            try {
                SharedPreferences sharedPreferencesLIZJ = LIZJ();
                if (sharedPreferencesLIZJ != null) {
                    String string = sharedPreferencesLIZJ.getString("header_custom_info", null);
                    if (C12ZC.LJIIIIZZ(string)) {
                        this.LIZJ = new JSONObject(string);
                    } else {
                        this.LIZJ = new JSONObject();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.bdinstall.CustomHeaderAdapter", "getCustomInfo", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZ.LJJLIL.LJIILLIIL(LJ, "getCustomInfo failed", th, new Object[0]);
            }
        }
        return this.LIZJ;
    }

    public final void LIZLLL(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
        SharedPreferences sharedPreferencesLIZJ = LIZJ();
        if (sharedPreferencesLIZJ != null) {
            sharedPreferencesLIZJ.edit().putString("header_custom_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        }
        InterfaceC466660IBp interfaceC466660IBp = this.LIZLLL;
        Application application = this.LIZ.LJIIIZ;
        C466190I9u c466190I9u = (C466190I9u) interfaceC466660IBp;
        c466190I9u.getClass();
        HashMap map = new HashMap();
        map.put("custom", jSONObject);
        c466190I9u.LJII.LIZIZ(application).LJII(map);
    }

    public final void LIZ(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            try {
                JSONObject jSONObjectLIZIZ = LIZIZ();
                if (jSONObjectLIZIZ != null) {
                    Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (C12ZC.LJII(it.next().getKey()) || !(!Objects.equals(jSONObjectLIZIZ.opt(r2.getKey()), r2.getValue()))) {
                        }
                    }
                    this.LIZ.LJJLIL.LJFF(0, LJ, "appendHeaderInfo no value changed", new Object[0]);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                if (jSONObjectLIZIZ != null) {
                    C12ZC.LJ(jSONObject, jSONObjectLIZIZ);
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (C12ZC.LJIIIIZZ(entry.getKey())) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                LIZLLL(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.bdinstall.CustomHeaderAdapter", "appendHeaderInfo", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZ.LJJLIL.LJIILLIIL(LJ, "appendHeaderInfo failed", th, new Object[0]);
            }
        }
    }

    public C0IEF(C21664919jo c21664919jo, InterfaceC466660IBp interfaceC466660IBp) {
        this.LIZ = c21664919jo;
        this.LIZLLL = interfaceC466660IBp;
    }
}
