package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ixigua.create.log.LimitedLinkedHashMap;
import com.ixigua.utility.JsonUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C492601pB {
    public static final LimitedLinkedHashMap LIZ = C492701pC.LIZ;

    public static void onEvent(String str) throws JSONException {
        onEvent(Long.MIN_VALUE, str);
    }

    public static void onEventCancel(String str) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (C492601pB.class) {
                Iterator it = LIZ.keySet().iterator();
                if (it.hasNext()) {
                    ((C492801pD) it.next()).getClass();
                    throw null;
                }
            }
        }
    }

    public static void onEvent(long j, String str) throws JSONException {
        onEvent(j, str, (JSONObject) null);
    }

    public static void onEvent(String str, JSONObject jSONObject) {
        onEvent(Long.MIN_VALUE, str, jSONObject);
    }

    public static void onEvent(String str, String... strArr) {
        onEvent(Long.MIN_VALUE, str, strArr);
    }

    public static void onEvent(String str, JSONObject jSONObject, String... strArr) throws JSONException {
        JSONObject jSONObjectBuildJsonObject = JsonUtil.buildJsonObject(strArr);
        JsonUtil.appendJsonObject(jSONObjectBuildJsonObject, "log_pb", jSONObject);
        onEvent(str, jSONObjectBuildJsonObject);
    }

    public static void onEvent(long j, String str, String... strArr) throws JSONException {
        JSONObject jSONObjectBuildJsonObject;
        if (strArr != null) {
            jSONObjectBuildJsonObject = JsonUtil.buildJsonObject(strArr);
        } else {
            jSONObjectBuildJsonObject = null;
        }
        onEvent(j, str, jSONObjectBuildJsonObject);
    }

    public static void onEvent(long j, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectAppendJsonObject = jSONObject;
        if (j != Long.MIN_VALUE) {
            jSONObjectAppendJsonObject = JsonUtil.appendJsonObject(jSONObjectAppendJsonObject, "task_id", String.valueOf(j));
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(O.C("micro_app_", str), jSONObjectAppendJsonObject, "com.ixigua.create.base.utils.AppLogCompat", "com.ixigua.create.base.utils.AppLogCompat", "onEvent", "(JLjava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
    }
}
