package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0flO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143870flO {
    public static final Map<String, C1143870flO> LIZIZ = new HashMap();
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "polaris_config.prefs", 0);

    public static C1143870flO LIZ() {
        C1143870flO c1143870flO;
        Map<String, C1143870flO> map = LIZIZ;
        C1143870flO c1143870flO2 = (C1143870flO) ((HashMap) map).get("polaris_config.prefs");
        if (c1143870flO2 == null) {
            synchronized (C1143870flO.class) {
                c1143870flO = (C1143870flO) ((HashMap) map).get("polaris_config.prefs");
                if (c1143870flO == null) {
                    c1143870flO = new C1143870flO();
                    ((HashMap) map).put("polaris_config.prefs", c1143870flO);
                }
            }
            return c1143870flO;
        }
        return c1143870flO2;
    }

    public final boolean LIZIZ(String str, Boolean bool) {
        return this.LIZ.getBoolean(str, bool.booleanValue());
    }

    public final void LIZJ(String str, int i) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public final void LIZLLL(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }
}
