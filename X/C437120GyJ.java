package X;

import Y.AComparatorS64S0000000_10;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437120GyJ {
    public static JSONArray LIZ(JSONArray jSONArray) {
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
        }
        Collections.sort(arrayList, new AComparatorS64S0000000_10(9));
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray2.put(it.next());
        }
        return jSONArray2;
    }

    public static synchronized boolean LIZJ(Context context, JSONArray jSONArray) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.AppListDiff", "sameWithLastUploadAppList", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
        return LIZIZ(context, jSONArray);
    }

    public static synchronized boolean LIZIZ(Context context, JSONArray jSONArray) {
        JSONArray jSONArray2;
        boolean z;
        JSONArray jSONArrayLIZ = LIZ(jSONArray);
        SharedPreferences sharedPreferences = C437130GyK.LIZ(context).LIZ;
        String string = null;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString("UGDataDeviceInfo", null);
        }
        if (TextUtils.isEmpty(string)) {
            jSONArray2 = new JSONArray();
        } else {
            jSONArray2 = new JSONArray(string);
        }
        int length = jSONArray2.length();
        z = false;
        if (jSONArrayLIZ.length() == length) {
            int i = 0;
            boolean z2 = false;
            while (true) {
                if (i < length) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayLIZ.optJSONObject(i);
                    JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i);
                    if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject.optString("packageName", "package_name_fallback_empty_1").equals(jSONObjectOptJSONObject2.optString("packageName", "package_name_fallback_empty_2"))) {
                        break;
                    }
                    i++;
                    z2 = true;
                } else {
                    z = z2;
                    break;
                }
            }
        }
        return z;
    }

    public static synchronized void LIZLLL(Context context, JSONArray jSONArray) {
        if (context != null) {
            SharedPreferences sharedPreferences = C437130GyK.LIZ(context).LIZ;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("UGDataDeviceInfo");
                editorEdit.apply();
            }
            try {
                C437130GyK c437130GyKLIZ = C437130GyK.LIZ(context);
                String string = LIZ(jSONArray).toString();
                SharedPreferences sharedPreferences2 = c437130GyKLIZ.LIZ;
                if (sharedPreferences2 != null) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putString("UGDataDeviceInfo", string);
                    editorEdit2.apply();
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListDiff", "updateLastUploadAppPackageList", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
