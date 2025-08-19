package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.doctor.DoctorManager;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284380jQ1 {
    public static final AtomicInteger LIZ = new AtomicInteger(0);

    public static void LIZJ(byte[] bArr) throws JSONException {
        Iterator it = ((ArrayList) LIZLLL(bArr)).iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("DATA_DOCTOR");
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put("DATA_SEND_RESULT", CameraPositionSearchWaitTime.DEFAULT);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "sendSuccessEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZ("DATA_SEND_SUCCESS", jSONObject);
            LIZ("DATA_SEND_END", jSONObject);
        }
    }

    public static List<JSONObject> LIZLLL(byte[] bArr) {
        JSONArray jSONArrayOptJSONArray;
        if (bArr == null) {
            return null;
        }
        String str = new String(bArr);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("list")) {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray2 == null) {
                    return null;
                }
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i);
                    if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("data")) != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            arrayList.add(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2));
                        }
                    }
                }
            } else {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("data");
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    arrayList.add(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray3, i3));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
        }
        return arrayList;
    }

    public static void LIZ(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            DoctorManager.getInstance().onDataEvent(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "sene", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(JSONObject jSONObject, byte[] bArr) throws JSONException {
        Iterator it = ((ArrayList) LIZLLL(bArr)).iterator();
        while (it.hasNext()) {
            JSONObject jSONObject2 = (JSONObject) it.next();
            try {
                JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("DATA_DOCTOR");
                if (jSONObjectOptJSONObject != null) {
                    jSONObject3.put("DATA_DOCTOR", jSONObjectOptJSONObject);
                }
                LIZ("DATA_SEND_RESPONSE", jSONObject3);
                LIZ("DATA_SEND_RESPONSE_NEW", jSONObject2.put("response", jSONObject3));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "senres1e", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void onDowngradeEvent(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("DATA_DOCTOR");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            if (jSONObjectOptJSONObject.optInt("DATA_ID", -1) == -1) {
                jSONObjectOptJSONObject.put("DATA_ID", LIZ.incrementAndGet());
            }
            jSONObjectOptJSONObject.put("DATA_PROCESS", ToolUtils.getCurProcessName(C1284350jPy.LIZIZ));
            jSONObjectOptJSONObject.put("DATA_TYPE", str);
            jSONObjectOptJSONObject.put("DATA_AID", ApmContext.getAid());
            jSONObject.put("DATA_DOCTOR", jSONObjectOptJSONObject);
            DoctorManager.getInstance().onDataEvent("DATA_DOWNGRADE", new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "onDowngradeEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onReceivedEvent(String str, JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("DATA_DOCTOR");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            if (jSONObjectOptJSONObject.optInt("DATA_ID", -1) == -1) {
                jSONObjectOptJSONObject.put("DATA_ID", LIZ.incrementAndGet());
            }
            jSONObjectOptJSONObject.put("DATA_PROCESS", ToolUtils.getCurProcessName(C1284350jPy.LIZIZ));
            jSONObjectOptJSONObject.put("DATA_TYPE", str);
            jSONObjectOptJSONObject.put("DATA_SAMPLE", z);
            jSONObjectOptJSONObject.put("DATA_AID", ApmContext.getAid());
            jSONObject.put("DATA_DOCTOR", jSONObjectOptJSONObject);
            JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            DoctorManager.getInstance().onDataEvent("DATA_RECEIVE", jSONObject2);
            DoctorManager.getInstance().onDataEvent("DATA_CACHE", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "onReceivedEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
