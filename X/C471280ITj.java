package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ITj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471280ITj {
    public static void LIZJ(JSONObject jSONObject) throws JSONException {
        Object objLIZLLL = LIZLLL(MiPushMessage.KEY_EXTRA, jSONObject);
        if (objLIZLLL instanceof String) {
            try {
                jSONObject.put(MiPushMessage.KEY_EXTRA, new JSONObject((String) objLIZLLL));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.ut.jso11", "convertExtraStringToJSON", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception when convert extra string ");
                sb.append(e);
                LuckyDogLogger.e("JSONUtils", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("activity_info");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objLIZLLL = LIZLLL(next + ".activity_custom", jSONObjectOptJSONObject);
                if (objLIZLLL instanceof String) {
                    try {
                        JSONObject jSONObject2 = new JSONObject((String) objLIZLLL);
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject2 != null) {
                            jSONObjectOptJSONObject2.put("activity_custom", jSONObject2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.ut.jso11", "convertActivityCustomStringToJSON", "java/lang/Exception", ProfileManager.VERSION);
                        LuckyDogLogger.e("JSONUtils", "exception when translate to json " + e);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject3 != null) {
                            jSONObjectOptJSONObject3.put("activity_custom", new JSONObject());
                        }
                    }
                }
            }
        }
    }

    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        String string;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common_info");
        if (jSONObjectOptJSONObject != null) {
            Object objLIZLLL = LIZLLL(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject);
            if (objLIZLLL instanceof String) {
                try {
                    jSONObjectOptJSONObject.put(MiPushMessage.KEY_EXTRA, new JSONObject((String) objLIZLLL));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.ut.jso11", "convertCommonInfoExtraStringToJSON", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception when convert extra string ");
                    sb.append(e);
                    LuckyDogLogger.e("JSONUtils", StringBuilderCache.release(sb));
                    return;
                }
            }
            if (objLIZLLL instanceof JSONObject) {
                Iterator<String> itKeys = ((JSONObject) objLIZLLL).keys();
                Intrinsics.checkExpressionValueIsNotNull(itKeys, "extra.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        Object obj = ((JSONObject) objLIZLLL).get(next);
                        if (obj != null) {
                            string = obj.toString();
                        } else {
                            string = null;
                        }
                        ((JSONObject) objLIZLLL).put(next, new JSONObject(string));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.set1.commonsettings.ut.jso11", "convertCommonInfoExtraStringToJSON", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Exception when convert extra value string ");
                        sb2.append(e2);
                        LuckyDogLogger.e("JSONUtils", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public static Object LIZLLL(String str, JSONObject jSONObject) {
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key error, check has correct key ");
                sb.append(str);
                LuckyDogLogger.w("JSONUtils", StringBuilderCache.release(sb));
            }
            if (arrayList.size() > 1) {
                int size = arrayList.size() - 1;
                for (int i = 0; i < size; i++) {
                    if (jSONObject != null) {
                        jSONObject = jSONObject.optJSONObject((String) arrayList.get(i));
                    } else {
                        jSONObject = null;
                    }
                }
                if (jSONObject == null) {
                    return null;
                }
                return jSONObject.opt((String) arrayList.get(arrayList.size() - 1));
            }
            if (arrayList.size() == 1) {
                return jSONObject.opt((String) arrayList.get(0));
            }
            return jSONObject.opt(str);
        }
        if (str.length() > 0) {
            return jSONObject.opt(str);
        }
        return jSONObject;
    }
}
