package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471690IUy {
    public static ArrayList LIZ(JSONArray jSONArray) {
        String string;
        boolean z;
        if (jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                if (string != null && string.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    arrayList.add(string);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.SettingsBridgeUtils", "getKeyList", "org/json/JSONException", ProfileManager.VERSION);
                LuckyDogLogger.d("LuckyDogGetBatchSettingsInfoModule", e.getLocalizedMessage());
            }
        }
        return arrayList;
    }

    public static JSONObject LIZIZ(String str, ArrayList arrayList) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
                jSONObject2.put(str2, C1153710g1G.LIZJ(str, (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0), (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1), (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 2)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.js.SettingsBridgeUtils", "getSettingsList", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.d("LuckyDogGetBatchSettingsInfoModule", th.getLocalizedMessage());
            }
        }
        try {
            jSONObject.put("settings", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.SettingsBridgeUtils", "getSettingsList", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
