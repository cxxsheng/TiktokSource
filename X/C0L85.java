package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.CustomLayoutContentProperty;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0L85, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L85 {
    public static final boolean LIZLLL(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("component");
            if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("shareContent")) == null) {
                return false;
            }
            if (jSONArrayOptJSONArray.length() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.for3", "isneeshcon2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LJ(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("component");
            if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(MiPushMessage.KEY_CONTENT)) == null) {
                return false;
            }
            if (jSONArrayOptJSONArray.length() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.for3", "isneeshnestycon2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final List<String> LIZIZ(String str) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("component");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("image")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("url")) == null) {
                        strOptString = "";
                    }
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.for3", "gcuslayimfra4", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final CustomLayoutContentProperty LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONArray(str).optJSONObject(0).optJSONObject("component").optJSONArray(MiPushMessage.KEY_CONTENT).optJSONObject(0).optJSONObject("frame");
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("width");
                float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("height");
                float fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("x");
                float fOptDouble4 = (float) jSONObjectOptJSONObject.optDouble("y");
                if (fOptDouble > 0.0f && fOptDouble2 > 0.0f && fOptDouble3 >= 0.0f && fOptDouble4 >= 0.0f) {
                    return new CustomLayoutContentProperty(fOptDouble, fOptDouble2, fOptDouble3, fOptDouble4);
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.for3", "gnestycuslaypro1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Pair LIZ(Integer num, String str) {
        int iIntValue;
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (num == null) {
                iIntValue = 0;
            } else {
                iIntValue = num.intValue();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(iIntValue);
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("combinedImageSize")) != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("x");
                float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("y");
                if (fOptDouble > 0.0f && fOptDouble2 > 0.0f) {
                    return new Pair(Float.valueOf(fOptDouble), Float.valueOf(fOptDouble2));
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.for3", "gcucuslaysi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
