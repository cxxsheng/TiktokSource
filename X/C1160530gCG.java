package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0gCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160530gCG {
    public static final Map<String, C1160530gCG> LIZIZ = new HashMap();
    public final SharedPreferences LIZ;

    public C1160530gCG(Context context) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, "pedometer_sdk_configs.prefs", 0);
    }

    public static C1160530gCG LIZ(Context context) {
        C1160530gCG c1160530gCG;
        Map<String, C1160530gCG> map = LIZIZ;
        C1160530gCG c1160530gCG2 = (C1160530gCG) ((HashMap) map).get("pedometer_sdk_configs.prefs");
        if (c1160530gCG2 == null) {
            synchronized (C1160530gCG.class) {
                c1160530gCG = (C1160530gCG) ((HashMap) map).get("pedometer_sdk_configs.prefs");
                if (c1160530gCG == null) {
                    c1160530gCG = new C1160530gCG(context);
                    ((HashMap) map).put("pedometer_sdk_configs.prefs", c1160530gCG);
                }
            }
            return c1160530gCG;
        }
        return c1160530gCG2;
    }

    public final void LIZIZ(String str, int i) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }
}
