package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20308514Rs {
    public static final CopyOnWriteArrayList<C438700H2b<Object>> LIZ = new CopyOnWriteArrayList<>();
    public static Object LIZIZ;
    public static Object LIZJ;
    public static String LIZLLL;

    public static Object LIZ() {
        return LIZIZ;
    }

    public final String toString() {
        String canonicalName;
        String canonicalName2;
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = LIZIZ;
            if (obj != null) {
                canonicalName = obj.getClass().getCanonicalName();
            } else {
                canonicalName = null;
            }
            jSONObject.put("resumedPage", canonicalName);
            JSONArray jSONArray = new JSONArray();
            Iterator<C438700H2b<Object>> it = LIZ.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "list.iterator()");
            while (it.hasNext()) {
                Object obj2 = it.next().get();
                if (obj2 != null) {
                    canonicalName2 = obj2.getClass().getCanonicalName();
                } else {
                    canonicalName2 = null;
                }
                jSONArray.put(canonicalName2);
            }
            jSONObject.put("stack", jSONArray);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.TopPageStack", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…ray)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LIZIZ(Object obj) {
        LIZIZ = obj;
    }
}
