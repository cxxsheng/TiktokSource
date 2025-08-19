package com.bytedance.android.ec.core.monitor;

import android.net.Uri;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECSchemaCheckHelper {
    public static final ECSchemaCheckHelper INSTANCE = new ECSchemaCheckHelper();

    public static final class CheckParam {
        public final List<String> checkRules;
        public final String key;

        public final List<String> getCheckRules() {
            return this.checkRules;
        }

        public final String getKey() {
            return this.key;
        }

        public CheckParam(String key, List<String> checkRules) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(checkRules, "checkRules");
            this.key = key;
            this.checkRules = checkRules;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CheckParam(String key, String checkRule) {
            this(key, (List<String>) CollectionsKt__CollectionsJVMKt.listOf(checkRule));
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [long] */
    public final boolean checkSingleParamSingleRule(String str, String checkRule) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        int iHashCode = checkRule.hashCode();
        if (iHashCode != -1276666629) {
            String str2 = "java/lang/Exception";
            String str3 = "c.b.a.e.co.mon.ecs37";
            if (iHashCode != -850029332) {
                if (iHashCode != 1612879795 || !checkRule.equals("is_json_string")) {
                    return true;
                }
                if (StringUtilKt.isNotNullOrEmpty(str)) {
                    try {
                        new JSONObject(str);
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.ecs37", "chsinparsinrul", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            } else {
                if (!checkRule.equals("valid_number")) {
                    return true;
                }
                if (str != null) {
                    try {
                        str2 = Long.parseLong(str);
                        str3 = 0;
                        if (str2 > 0) {
                            return true;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, str3, "chsinparsinrul", str2, ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e2);
                    }
                }
            }
        } else {
            if (!checkRule.equals("presence")) {
                return true;
            }
            if (str != null && str.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public final void checkSchemaParams(String schema, String str, String destPage, CheckParam checkParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(destPage, "destPage");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        checkSchemaParams(schema, str, destPage, CollectionsKt__CollectionsJVMKt.listOf(checkParams));
    }

    public final void checkSchemaParams(String schema, String str, String destPage, List<CheckParam> checkParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(destPage, "destPage");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        Uri uri = Uri.parse(schema);
        for (CheckParam checkParam : checkParams) {
            String queryParameter = uri.getQueryParameter(checkParam.getKey());
            for (String str2 : checkParam.getCheckRules()) {
                if (!INSTANCE.checkSingleParamSingleRule(queryParameter, str2)) {
                    ECBusinessMonitor.INSTANCE.monitorSchemaError(str, destPage, schema, checkParam.getKey(), str2, null);
                }
            }
        }
    }

    public final void checkSchemaParamsDetail(String schema, String scene, JSONObject context, List<CheckParam> checkParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        Uri uri = Uri.parse(schema);
        for (CheckParam checkParam : checkParams) {
            String queryParameter = uri.getQueryParameter(checkParam.getKey());
            for (String str : checkParam.getCheckRules()) {
                if (!INSTANCE.checkSingleParamSingleRule(queryParameter, str)) {
                    ECBusinessMonitor.INSTANCE.monitorSchemaErrorDetail(checkParam.getKey(), str, null, scene, context);
                }
            }
        }
    }

    public final void checkJsonStringParam(String eventName, String jsonString, String location, JSONObject context, List<CheckParam> checkParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        JSONObject jSONObject = new JSONObject(jsonString);
        for (CheckParam checkParam : checkParams) {
            String strOptString = jSONObject.optString(checkParam.getKey());
            for (String str : checkParam.getCheckRules()) {
                if (!INSTANCE.checkSingleParamSingleRule(strOptString, str)) {
                    ECBusinessMonitor.INSTANCE.monitorJsonParamError(eventName, checkParam.getKey(), str, location, null, context);
                }
            }
        }
    }

    public final void checkSchemaParmasExtra(String schema, String str, String str2, List<CheckParam> checkParams, HashMap<String, String> map) {
        String str3;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        Uri uri = Uri.parse(schema);
        for (CheckParam checkParam : checkParams) {
            String queryParameter = uri.getQueryParameter(checkParam.getKey());
            for (String str4 : checkParam.getCheckRules()) {
                if (!INSTANCE.checkSingleParamSingleRule(queryParameter, str4)) {
                    ECBusinessMonitor eCBusinessMonitor = ECBusinessMonitor.INSTANCE;
                    String str5 = "";
                    if (str == null) {
                        str3 = "";
                    } else {
                        str3 = str;
                    }
                    if (str2 != null) {
                        str5 = str2;
                    }
                    eCBusinessMonitor.monitorSchemaErrorExtra(schema, str3, str5, checkParam.getKey(), str4, map);
                }
            }
        }
    }
}
