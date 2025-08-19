package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.01V6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01V6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, Map map) {
        HashMap map2 = (HashMap) map;
        if (!map2.containsKey(str) || TextUtils.isEmpty((CharSequence) map2.get(str))) {
            if (str2 == null) {
                str2 = "";
            }
            map2.put(str, str2);
        }
    }
}
