package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027180cjB {
    public static C1027270cjK LIZ(List list) throws JSONException {
        List<String> list2;
        C1027270cjK c1027270cjK = new C1027270cjK();
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C1027190cjC c1027190cjC = (C1027190cjC) it.next();
                    jSONArray.put(c1027190cjC.LIZJ());
                    jSONArray2.put(c1027190cjC.LIZLLL());
                    if (Intrinsics.areEqual("sell_point", c1027190cjC.LIZJ())) {
                        c1027270cjK.LIZIZ = c1027190cjC.LIZIZ();
                    } else if (Intrinsics.areEqual("privilege_tag", c1027190cjC.LIZJ()) || Intrinsics.areEqual("common_tag", c1027190cjC.LIZJ())) {
                        if (!TextUtils.isEmpty(c1027190cjC.LIZIZ())) {
                            if (c1027270cjK.LIZJ == null) {
                                c1027270cjK.LIZJ = new ArrayList();
                            }
                            String strLIZIZ = c1027190cjC.LIZIZ();
                            if (strLIZIZ != null && (list2 = c1027270cjK.LIZJ) != null) {
                                list2.add(strLIZIZ);
                            }
                        }
                    }
                }
            }
            jSONObject.put("type", jSONArray);
            jSONObject.put("doc", jSONArray2);
            c1027270cjK.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return c1027270cjK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.an.eca1", "tra3exgstag", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return c1027270cjK;
        }
    }

    public static C1027270cjK LIZIZ(String str) throws JSONException {
        List<String> list;
        C1027270cjK c1027270cjK = new C1027270cjK();
        try {
            List<C1027190cjC> list2 = (List) new Gson().fromJson(str, new TypeToken<List<? extends C1027190cjC>>() { // from class: X.0cjA
            }.getType());
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            if (list2 != null) {
                for (C1027190cjC c1027190cjC : list2) {
                    jSONArray.put(c1027190cjC.LIZJ());
                    jSONArray2.put(c1027190cjC.LIZLLL());
                    if (Intrinsics.areEqual("sell_point", c1027190cjC.LIZJ())) {
                        c1027270cjK.LIZIZ = c1027190cjC.LIZIZ();
                    } else if (Intrinsics.areEqual("privilege_tag", c1027190cjC.LIZJ()) || Intrinsics.areEqual("common_tag", c1027190cjC.LIZJ())) {
                        if (!TextUtils.isEmpty(c1027190cjC.LIZIZ())) {
                            if (c1027270cjK.LIZJ == null) {
                                c1027270cjK.LIZJ = new ArrayList();
                            }
                            String strLIZIZ = c1027190cjC.LIZIZ();
                            if (strLIZIZ != null && (list = c1027270cjK.LIZJ) != null) {
                                list.add(strLIZIZ);
                            }
                        }
                    }
                }
            }
            jSONObject.put("type", jSONArray);
            jSONObject.put("doc", jSONArray2);
            c1027270cjK.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return c1027270cjK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.an.eca1", "tra3extag", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return c1027270cjK;
        }
    }
}
