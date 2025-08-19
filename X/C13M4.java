package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13M4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13M4 {
    public static final Map<String, C13M8> LIZ = new ConcurrentHashMap();

    @JvmStatic
    public static final void LIZJ(String str) {
        if (!C13MF.LIZJ || str == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        concurrentHashMap.remove(str);
        concurrentHashMap.put(str, new C13M8(new C408740Ftd(C13MF.LIZJ(), C13MF.LIZIZ(), C13MF.LIZ())));
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        Integer numValueOf;
        C408740Ftd c408740Ftd;
        C408740Ftd c408740Ftd2;
        if (!C13MF.LIZJ || str == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        C13M8 c13m8 = (C13M8) concurrentHashMap.get(str);
        if (c13m8 == null) {
            return;
        }
        c13m8.LIZIZ = new C408740Ftd(C13MF.LIZJ(), C13MF.LIZIZ(), C13MF.LIZ());
        C408740Ftd c408740Ftd3 = c13m8.LIZ;
        if (c408740Ftd3 != null) {
            Integer numValueOf2 = Integer.valueOf(c408740Ftd3.LIZJ);
            C408740Ftd c408740Ftd4 = c13m8.LIZIZ;
            if (c408740Ftd4 != null) {
                numValueOf = Integer.valueOf(c408740Ftd4.LIZJ);
            } else {
                numValueOf = null;
            }
            if (Intrinsics.areEqual(numValueOf2, numValueOf) && (c408740Ftd = c13m8.LIZ) != null && c408740Ftd.LIZ >= 0.0f && c408740Ftd.LIZIZ >= 0 && c408740Ftd.LIZJ >= 0 && (c408740Ftd2 = c13m8.LIZIZ) != null && c408740Ftd2.LIZ >= 0.0f && c408740Ftd2.LIZIZ >= 0 && c408740Ftd2.LIZJ >= 0) {
                return;
            }
        }
        concurrentHashMap.remove(str);
    }

    @JvmStatic
    public static final void LIZ(String str, JSONObject jSONObject) throws JSONException {
        C13M8 c13m8;
        int i;
        int i2;
        Object objValueOf;
        int i3 = 0;
        Object objValueOf2 = 0;
        if (!PlayerSettingCenter.INSTANCE.getENABLE_BRIGHTNESS_INFO() || !C13MF.LIZJ || str == null || (c13m8 = (C13M8) ((ConcurrentHashMap) LIZ).remove(str)) == null) {
            return;
        }
        C408740Ftd c408740Ftd = c13m8.LIZ;
        if (c408740Ftd != null) {
            i = c408740Ftd.LIZJ;
        } else {
            i = 0;
        }
        jSONObject.put("is_auto_brightness", i);
        C408740Ftd c408740Ftd2 = c13m8.LIZ;
        if (c408740Ftd2 != null) {
            i2 = c408740Ftd2.LIZIZ;
        } else {
            i2 = 0;
        }
        jSONObject.put("screen_brightness_start", i2);
        C408740Ftd c408740Ftd3 = c13m8.LIZ;
        if (c408740Ftd3 != null) {
            objValueOf = Float.valueOf(c408740Ftd3.LIZ);
        } else {
            objValueOf = objValueOf2;
        }
        jSONObject.put("envr_brightness_start", objValueOf);
        C408740Ftd c408740Ftd4 = c13m8.LIZIZ;
        if (c408740Ftd4 != null) {
            i3 = c408740Ftd4.LIZIZ;
        }
        jSONObject.put("screen_brightness_end", i3);
        C408740Ftd c408740Ftd5 = c13m8.LIZIZ;
        if (c408740Ftd5 != null) {
            objValueOf2 = Float.valueOf(c408740Ftd5.LIZ);
        }
        jSONObject.put("envr_brightness_end", objValueOf2);
    }
}
