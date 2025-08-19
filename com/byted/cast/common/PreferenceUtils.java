package com.byted.cast.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class PreferenceUtils {
    public static final String TAG = "PreferenceUtils";

    public static boolean isByteUserToB() {
        return false;
    }

    public static String getDeviceID(Context context) {
        return getValue(context, "device_id", (String) null);
    }

    public static boolean isBoeCode(Context context) {
        return getValue(context, "switch_boe_code", false);
    }

    public static boolean isDeviceIdGeneratedByRandomUUID(Context context) {
        return getValue(context, "npush_id_generated_by_random_uuid", false);
    }

    public static HashMap<String, String> getDlnaDevicesIp(Context context) {
        return getHashMapValue(context, "device_ip_source", "dlna_device_ip_source");
    }

    public static int getByteLicenseDomainType(Context context) {
        if (context == null) {
            return 0;
        }
        return KevaSpAopHook.getSharedPreferences(context, "cast_setting", 0).getInt("license_domain", 0);
    }

    public static void enableBoeCode(Context context, boolean z) {
        setValue(context, "switch_boe_code", z);
    }

    public static void setDeviceID(Context context, String str) {
        setValue(context, "device_id", str);
    }

    public static void setDeviceIdGeneratedByRandomUUID(Context context, boolean z) {
        setValue(context, "npush_id_generated_by_random_uuid", z);
    }

    public static String getBDLinkServiceInfo(Context context, String str) {
        return getValue(context, prefixSPKey(str, "new_bdlink_service_info"), (String) null);
    }

    public static String getBDCloudDomain(Context context, String str) {
        if (context == null) {
            return str;
        }
        return KevaSpAopHook.getSharedPreferences(context, "cast_setting", 0).getString("bdcloud_domain", str);
    }

    public static String getByteGrayDomain(Context context, String str) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return str;
        }
        return KevaSpAopHook.getSharedPreferences(context2, "cast_setting", 0).getString("gray_domain", str);
    }

    public static String prefixSPKey(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String getToBCastDid(String str, ContextManager.CastContext castContext) {
        Context context = Constants.sAppContext;
        if (context == null) {
            return str;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "cast_setting", 0);
        String string = sharedPreferences.getString("tob_fake_did", "");
        if (TextUtils.isEmpty(string)) {
            string = Utils.tryGetDidFromAppLog(castContext);
            if (TextUtils.isEmpty(string)) {
                string = Utils.generateCastDid();
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("tob_fake_did", string);
            editorEdit.apply();
        }
        return string;
    }

    public static int getBDLinkValue(Context context, String str, int i) {
        return KevaSpAopHook.getSharedPreferences(context, "BDLink", 0).getInt(str, i);
    }

    public static void saveDlnaDevicesIp(Context context, String str, String str2) throws JSONException {
        HashMap<String, String> dlnaDevicesIp = getDlnaDevicesIp(context);
        dlnaDevicesIp.put(str, str2);
        setValue(context, "device_ip_source", "dlna_device_ip_source", dlnaDevicesIp);
    }

    public static void setBDLinkServiceInfo(Context context, String str, String str2) {
        setValue(context, prefixSPKey(str, "new_bdlink_service_info"), str2);
    }

    public static void setBDLinkValue(Context context, String str, int i) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "BDLink", 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public static HashMap<String, String> getHashMapValue(Context context, String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return map;
        }
        try {
            JSONArray jSONArray = new JSONArray(KevaSpAopHook.getSharedPreferences(context2, str, 0).getString(str2, ""));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames != null) {
                    for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArrayNames, i2);
                        map.put(string, JSONObjectProtectorUtils.getString(jSONObject, string));
                    }
                }
            }
        } catch (JSONException e) {
            Logger.d(TAG, e.getMessage());
        }
        return map;
    }

    public static boolean getValue(Context context, String str, boolean z) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return z;
        }
        return KevaSpAopHook.getSharedPreferences(context2, "ByteCast", 0).getBoolean(str, z);
    }

    public static String getValue(Context context, String str, String str2) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return str2;
        }
        return KevaSpAopHook.getSharedPreferences(context2, "ByteCast", 0).getString(str, str2);
    }

    public static void setValue(Context context, String str, boolean z) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context2, "ByteCast", 0).edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public static void setValue(Context context, String str, String str2) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context2, "ByteCast", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static int getValue(Context context, String str, String str2, int i) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return i;
        }
        return KevaSpAopHook.getSharedPreferences(context2, str, 0).getInt(str2, i);
    }

    public static String getValue(Context context, String str, String str2, String str3) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return str3;
        }
        return KevaSpAopHook.getSharedPreferences(context2, "ByteCast", 0).getString(prefixSPKey(str, str2), str3);
    }

    public static void setValue(Context context, String str, String str2, int i) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context2, str, 0).edit();
        editorEdit.putInt(str2, i);
        editorEdit.apply();
    }

    public static void setValue(Context context, String str, String str2, HashMap<String, String> map) throws JSONException {
        if (Constants.sAppContext == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                Logger.d(TAG, e.getMessage());
            }
        }
        jSONArray.put(jSONObject);
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(Constants.sAppContext, str, 0).edit();
        editorEdit.putString(str2, jSONArray.toString());
        editorEdit.apply();
    }

    public static void setValue(Context context, String str, String str2, String str3) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context2, "ByteCast", 0).edit();
        editorEdit.putString(prefixSPKey(str, str2), str3);
        editorEdit.apply();
    }

    public static void setValue(Context context, String str, String str2, String str3, int i) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context2, str, 0).edit();
        editorEdit.putInt(prefixSPKey(str2, str3), i);
        editorEdit.apply();
    }

    public static int getValue(Context context, String str, String str2, String str3, int i) {
        Context context2 = Constants.sAppContext;
        if (context2 == null) {
            return i;
        }
        return KevaSpAopHook.getSharedPreferences(context2, str, 0).getInt(prefixSPKey(str2, str3), i);
    }
}
