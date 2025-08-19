package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0f6Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118550f6Y {
    public static String LIZ;

    public static JSONObject LIZ() {
        try {
            HashMap map = (HashMap) GsonUtil.fromJson(LIZ, (Class) new HashMap().getClass());
            String str = (String) map.get("search_widget_bind_alasrc");
            String str2 = (String) map.get("search_widget_bind_keyword");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, str2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea35", "gwidala3p", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0171  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0f6a, java.lang.Object] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1118550f6Y.LIZIZ():java.lang.String");
    }

    public static C1118540f6X LIZJ(String str) {
        if (str != null && str.length() != 0) {
            try {
                return (C1118540f6X) new Gson().fromJson(str, C1118540f6X.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea35", "pawidi", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "search widget parseWidgetInfo error");
                return null;
            }
        }
        return null;
    }

    public static C1118540f6X LIZLLL(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    return (C1118540f6X) new GsonBuilder().create().fromJson(str, C1118540f6X.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea35", "pawiditi", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "search widget parseWidgetItemInfo error");
                return null;
            }
        }
        return null;
    }
}
