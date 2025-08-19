package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0gBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160350gBy {
    public static final Map<String, C1160350gBy> LIZIZ = new HashMap();
    public final SharedPreferences LIZ;

    public C1160350gBy(Context context) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, "pedometer_sdk_configs.prefs", 0);
    }

    public static C1160350gBy LIZ(Context context) {
        C1160350gBy c1160350gBy;
        Map<String, C1160350gBy> map = LIZIZ;
        C1160350gBy c1160350gBy2 = (C1160350gBy) ((HashMap) map).get("pedometer_sdk_configs.prefs");
        if (c1160350gBy2 == null) {
            synchronized (C1160350gBy.class) {
                c1160350gBy = (C1160350gBy) ((HashMap) map).get("pedometer_sdk_configs.prefs");
                if (c1160350gBy == null) {
                    c1160350gBy = new C1160350gBy(context);
                    ((HashMap) map).put("pedometer_sdk_configs.prefs", c1160350gBy);
                }
            }
            return c1160350gBy;
        }
        return c1160350gBy2;
    }

    public final void LIZIZ(String str, int i) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }
}
