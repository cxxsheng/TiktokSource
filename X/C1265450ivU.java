package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265450ivU {
    public static boolean LIZ;

    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean LIZJ(Object obj) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.fragment.app.FragmentManager").isAssignableFrom(obj.getClass());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "isAndroidX", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LJ(File file) {
        BufferedReader bufferedReader;
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "reafi", "java/lang/Throwable", ProfileManager.VERSION);
                        LIZ(bufferedReader);
                        LIZ(bufferedReader);
                        return sb.toString();
                    } catch (Throwable th2) {
                        LIZ(bufferedReader);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        LIZ(bufferedReader);
        return sb.toString();
    }

    public static void LIZLLL(File file, JSONObject jSONObject) {
        try {
            File file2 = new File(file, "fragment.txt");
            if (!file2.exists()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(LJ(file2));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filters");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put("filters", jSONObjectOptJSONObject);
            }
            LIZIZ(jSONObjectOptJSONObject, jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "lo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJFF(File file, String str) {
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        try {
            fileOutputStream = new FileOutputStream(file, false);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "wrfi", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ(fileOutputStream);
            } finally {
                LIZ(fileOutputStream);
            }
        }
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null && jSONObject2.length() > 0) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null) {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } else if (objOpt instanceof JSONObject) {
                        LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, next), JSONObjectProtectorUtils.getJSONObject(jSONObject2, next));
                    } else if (objOpt instanceof JSONArray) {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            JSONArray jSONArray = (JSONArray) objOpt;
                            if (jSONArray.length() == 1 && (jSONArray.opt(0) instanceof JSONObject) && (jSONArrayOptJSONArray.opt(0) instanceof JSONObject)) {
                                LIZIZ(JSONArrayProtectorUtils.getJSONObject(jSONArray, 0), JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0));
                            } else {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    jSONArray.put(jSONArrayOptJSONArray.get(i));
                                }
                            }
                        }
                    } else {
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.tra8.fra.FragmentLifeManager", "combineJson", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
