package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19800512Si {
    public static Gson LIZ;

    public static Gson LJ() {
        if (LIZ == null) {
            try {
                LIZ = GsonHolder.LIZIZ().getGson();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.JsonUtil", "getGson", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("JsonUtil", "getGson", th);
            }
        }
        return LIZ;
    }

    public static String LIZLLL(Object obj) {
        try {
            Gson gsonLJ = LJ();
            if (gsonLJ != null) {
                return gsonLJ.toJson(obj);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.JsonUtil", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("JsonUtil", "encode", th);
            return null;
        }
    }

    public static Bundle LJFF(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = json.opt(next);
            if (!(objOpt instanceof JSONObject)) {
                Intrinsics.checkNotNull(next);
                FragmentBundleDataDelegateKt.put(bundle, next, objOpt);
            }
        }
        return bundle;
    }

    public static Map LJI(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = json.opt(next);
            if (objOpt instanceof JSONObject) {
                linkedHashMap.put(next, LJI((JSONObject) objOpt));
            } else {
                linkedHashMap.put(next, objOpt);
            }
        }
        return linkedHashMap;
    }

    public static List LIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object objLIZIZ = jSONArray.get(i);
                if (objLIZIZ instanceof JSONArray) {
                    objLIZIZ = LIZ((JSONArray) objLIZIZ);
                } else if (objLIZIZ instanceof JSONObject) {
                    objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
                }
                Intrinsics.checkNotNull(objLIZIZ);
                arrayList.add(objLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.JsonUtil", "convertJSONArrayToList", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("JsonUtil", "convertJSONArrayToList", th);
            }
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        HashMap map = new HashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objLIZIZ = json.get(next);
                if (objLIZIZ instanceof JSONArray) {
                    objLIZIZ = LIZ((JSONArray) objLIZIZ);
                } else if (objLIZIZ instanceof JSONObject) {
                    objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
                }
                map.put(next, objLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.JsonUtil", "con1jsonobtma", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("JsonUtil", "convertJSONObjectToMap", th);
            }
        }
        return map;
    }

    public static Object LIZJ(Class cls, String str) {
        try {
            Gson gsonLJ = LJ();
            if (gsonLJ != null) {
                return gsonLJ.fromJson(str, cls);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.JsonUtil", "dec", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("JsonUtil", "decode", th);
            return null;
        }
    }
}
