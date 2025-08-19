package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667519kE {
    public static volatile Boolean LIZ = Boolean.FALSE;

    public static boolean LIZIZ() {
        return !LIZ.booleanValue();
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applog_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(AbstractC21665319js abstractC21665319js) {
        if (abstractC21665319js == null) {
            return "";
        }
        if (abstractC21665319js instanceof C21672219kz) {
            return "FORWARD_EVENT";
        }
        if (abstractC21665319js instanceof C21665519ju) {
            if (!"applog_trace".equals(((C21665519ju) abstractC21665319js).z)) {
                return "EVENT_V3";
            }
            return "TRACE";
        }
        if (abstractC21665319js instanceof C21666419k3) {
            return "EVENT_V3";
        }
        if (abstractC21665319js instanceof C21665819jx) {
            return ((C21665819jx) abstractC21665319js).x.toUpperCase(Locale.ROOT);
        }
        if (abstractC21665319js instanceof C21665919jy) {
            return "LAUNCH";
        }
        if (abstractC21665319js instanceof C21666519k4) {
            return "TERMINATE";
        }
        if (!(abstractC21665319js instanceof C21666119k0)) {
            return "";
        }
        return "LOG_DATA";
    }

    public static void LIZJ(String str, C0H2H c0h2h) {
        if (!LIZIZ() && !C12ZC.LJII(str)) {
            C0H2F.y.LIZIZ(new Object[0]).LJ(LJ(str), c0h2h);
        }
    }

    public static void LIZLLL(final Object obj, String str) {
        if (!LIZIZ() && !C12ZC.LJII(str)) {
            if (obj instanceof AbstractC21665319js) {
                C0H2F.y.LIZIZ(new Object[0]).LJ(LJ(str), new C0H2H() { // from class: X.19jI
                    @Override // X.C0H2H
                    public final Object fetch() throws JSONException {
                        JSONObject jSONObjectLJIL = ((AbstractC21665319js) obj).LJIL();
                        JSONObject jSONObject = new JSONObject();
                        C0WNT.LIZIZ(jSONObjectLJIL, jSONObject);
                        try {
                            jSONObject.put("$$APP_ID", ((AbstractC21665319js) obj).f4545m);
                            jSONObject.put("$$EVENT_TYPE", C21667519kE.LIZ((AbstractC21665319js) obj));
                            jSONObject.put("$$PRIORITY", ((AbstractC21665319js) obj).o);
                            jSONObject.put("$$EVENT_LOCAL_ID", ((AbstractC21665319js) obj).q);
                            return jSONObject;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.app1.log.LogUtils$1", "fet", "org/json/JSONException", ProfileManager.VERSION);
                            return jSONObject;
                        }
                    }
                });
            } else {
                C0H2F.y.LIZIZ(new Object[0]).LIZLLL(obj, LJ(str));
            }
        }
    }
}
