package X;

import android.graphics.RectF;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.134T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134T {
    public static boolean LIZ;
    public static long LIZIZ;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;

    public static boolean LJIIIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ > 60000) {
            LIZ = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
            LIZIZ = jCurrentTimeMillis;
        }
        return LIZ;
    }

    public static JSONArray LIZ() {
        ConcurrentLinkedDeque<Pair<String, Pair<Float, Float>>> concurrentLinkedDequeLJIIIZ = C1212510hY6.LIZ.LJIIIZ();
        JSONArray jSONArray = new JSONArray();
        Iterator<Pair<String, Pair<Float, Float>>> it = concurrentLinkedDequeLJIIIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            jSONArray.put(it.next().getFirst());
        }
        return jSONArray;
    }

    public static JSONArray LIZIZ() {
        ConcurrentLinkedDeque<Pair<String, Pair<Float, Float>>> concurrentLinkedDequeLJIIIZ = C1212510hY6.LIZ.LJIIIZ();
        JSONArray jSONArray = new JSONArray();
        Iterator<Pair<String, Pair<Float, Float>>> it = concurrentLinkedDequeLJIIIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            jSONArray.put(it.next().getSecond());
        }
        return jSONArray;
    }

    public static float LIZJ() {
        Float f;
        Map<String, Object> map;
        C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
        Object obj = null;
        if (c962250b2SLIZ != null && (map = c962250b2SLIZ.LJ) != null) {
            obj = ((LinkedHashMap) map).get("finger_size");
        }
        if ((obj instanceof Float) && (f = (Float) obj) != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static float LIZLLL() {
        Float f;
        Map<String, Object> map;
        C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
        Object obj = null;
        if (c962250b2SLIZ != null && (map = c962250b2SLIZ.LJ) != null) {
            obj = ((LinkedHashMap) map).get("pressure");
        }
        if ((obj instanceof Float) && (f = (Float) obj) != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static boolean LJIIIIZZ() {
        Integer num;
        Map<String, Object> extra;
        InterfaceC595170NFw recentlyUsedHand = C1212510hY6.LIZ.getRecentlyUsedHand();
        Object obj = null;
        if (recentlyUsedHand != null && (extra = recentlyUsedHand.getExtra()) != null) {
            obj = extra.get("cross_hand");
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static JSONArray LJ() {
        C19908012o7 c19908012o7;
        Map<String, Object> map;
        C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
        Object obj = null;
        if (c962250b2SLIZ != null && (map = c962250b2SLIZ.LJ) != null) {
            obj = ((LinkedHashMap) map).get("slide_speed");
        }
        if (!(obj instanceof C19908012o7) || (c19908012o7 = (C19908012o7) obj) == null) {
            c19908012o7 = new C19908012o7(-1.0f, -1.0f, -1.0f);
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(Float.valueOf(c19908012o7.LIZ));
        jSONArray.put(Float.valueOf(c19908012o7.LIZIZ));
        jSONArray.put(Float.valueOf(c19908012o7.LIZJ));
        return jSONArray;
    }

    public static int LJFF() {
        RectF rectF;
        int i;
        C1868100ybV c1868100ybVLJ = C1212510hY6.LIZ.LJ();
        if (c1868100ybVLJ != null && (rectF = c1868100ybVLJ.LIZIZ) != null) {
            if (LIZJ == -1 || LIZLLL == -1) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                LIZJ = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
                LIZLLL = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
            }
            if (LIZJ >= 3 && (i = LIZLLL) >= 3) {
                return (((int) (rectF.top / (i / 3))) * 3) + ((int) (rectF.left / (r2 / 3))) + 1;
            }
        }
        return -1;
    }

    public static JSONArray LJII() {
        Object obj;
        Float f;
        float fFloatValue;
        Float f2;
        Map<String, Object> map;
        Map<String, Object> map2;
        SmartOHRService smartOHRService = C1212510hY6.LIZ;
        C962250b2S c962250b2SLIZ = smartOHRService.LIZ();
        Object obj2 = null;
        if (c962250b2SLIZ != null && (map2 = c962250b2SLIZ.LJ) != null) {
            obj = ((LinkedHashMap) map2).get("touch_major");
        } else {
            obj = null;
        }
        if (obj instanceof Float) {
            f = (Float) obj;
        } else {
            f = null;
        }
        float fFloatValue2 = 0.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        C962250b2S c962250b2SLIZ2 = smartOHRService.LIZ();
        if (c962250b2SLIZ2 != null && (map = c962250b2SLIZ2.LJ) != null) {
            obj2 = ((LinkedHashMap) map).get("touch_minor");
        }
        if ((obj2 instanceof Float) && (f2 = (Float) obj2) != null) {
            fFloatValue2 = f2.floatValue();
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(Float.valueOf(fFloatValue));
        jSONArray.put(Float.valueOf(fFloatValue2));
        return jSONArray;
    }

    public static JSONArray LJI() {
        RectF rectF;
        Number numberValueOf;
        Object objValueOf;
        Number numberValueOf2;
        Object objValueOf2;
        Number numberValueOf3;
        Object objValueOf3;
        Number numberValueOf4;
        Object objValueOf4;
        C1868100ybV c1868100ybVLJ = C1212510hY6.LIZ.LJ();
        if (c1868100ybVLJ != null) {
            rectF = c1868100ybVLJ.LIZIZ;
        } else {
            rectF = null;
        }
        if (LIZJ == -1 || LIZLLL == -1) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            LIZJ = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
            LIZLLL = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
        }
        if (LIZJ == 0) {
            objValueOf = 0;
        } else {
            if (rectF != null) {
                numberValueOf = Float.valueOf(rectF.left);
            } else {
                numberValueOf = -1;
            }
            objValueOf = Float.valueOf(numberValueOf.floatValue() / LIZJ);
        }
        if (LIZJ == 0) {
            objValueOf2 = 0;
        } else {
            if (rectF != null) {
                numberValueOf2 = Float.valueOf(rectF.right);
            } else {
                numberValueOf2 = -1;
            }
            objValueOf2 = Float.valueOf(numberValueOf2.floatValue() / LIZJ);
        }
        if (LIZLLL == 0) {
            objValueOf3 = 0;
        } else {
            if (rectF != null) {
                numberValueOf3 = Float.valueOf(rectF.top);
            } else {
                numberValueOf3 = -1;
            }
            objValueOf3 = Float.valueOf(numberValueOf3.floatValue() / LIZLLL);
        }
        if (LIZLLL == 0) {
            objValueOf4 = 0;
        } else {
            if (rectF != null) {
                numberValueOf4 = Float.valueOf(rectF.bottom);
            } else {
                numberValueOf4 = -1;
            }
            objValueOf4 = Float.valueOf(numberValueOf4.floatValue() / LIZLLL);
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(objValueOf);
        jSONArray.put(objValueOf2);
        jSONArray.put(objValueOf3);
        jSONArray.put(objValueOf4);
        return jSONArray;
    }
}
