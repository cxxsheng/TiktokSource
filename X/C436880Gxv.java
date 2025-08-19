package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.common.applog.AppLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Gxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436880Gxv {
    public static final Map<String, List<String>> LIZ = new ConcurrentHashMap();
    public static volatile List<String> LIZIZ = null;

    public static boolean LIZ(String str) {
        if (!AppLog.sCustomHeaderControlled || LIZIZ == null || LIZIZ.isEmpty() || LIZIZ.contains(str)) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(SharedPreferences.Editor editor, JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            LIZIZ = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    LIZIZ.add(strOptString);
                }
            }
            AppLog.refreshCustomHeaderInMemory();
            if (editor != null) {
                editor.putString("header_custom_allow", jSONArray.toString());
                return;
            }
            return;
        }
        LIZIZ = null;
        if (editor != null) {
            editor.remove("header_custom_allow");
        }
    }

    public static void LIZJ(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray jSONArrayOptJSONArray;
        Map<String, List<String>> map = LIZ;
        if (!((ConcurrentHashMap) map).isEmpty()) {
            ((ConcurrentHashMap) map).clear();
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null && jSONArrayOptJSONArray.length() != 0) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            hashSet.add(strOptString);
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ((ConcurrentHashMap) LIZ).put(next, new ArrayList(hashSet));
                    }
                }
            }
        }
        if (editor != null) {
            if (((ConcurrentHashMap) LIZ).isEmpty()) {
                editor.remove("params_block");
            } else {
                editor.putString("params_block", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }
}
