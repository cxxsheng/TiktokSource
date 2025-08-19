package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IQL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQL {
    public static final int[] LIZ = {1, 5, -1, 6, -3};

    public static long LIZ(long j) {
        if (j == -2147483648L) {
            return j;
        }
        return (j << 60) | (j >>> 4);
    }

    public static String LIZIZ(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strRelease = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            int i3 = LIZ[i2 % 5];
            if (cCharAt >= 'a') {
                if (cCharAt <= 'z') {
                    cCharAt = (char) (cCharAt + i3);
                    if (cCharAt < 'a') {
                        cCharAt = (char) (cCharAt + 26);
                    }
                    if (cCharAt <= 'z') {
                    }
                    i = cCharAt - 26;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(cCharAt);
                strRelease = StringBuilderCache.release(sb);
            } else {
                if (cCharAt >= 'A') {
                    if (cCharAt <= 'Z') {
                        cCharAt = (char) (cCharAt + i3);
                        if (cCharAt < 'A') {
                            cCharAt = (char) (cCharAt + 26);
                        }
                        if (cCharAt <= 'Z') {
                        }
                        i = cCharAt - 26;
                    }
                } else if (cCharAt >= '0' && cCharAt <= '9') {
                    cCharAt = (char) (cCharAt + i3);
                    if (cCharAt < '0') {
                        cCharAt = (char) (cCharAt + '\n');
                    }
                    if (cCharAt > '9') {
                        i = cCharAt - '\n';
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(cCharAt);
                strRelease = StringBuilderCache.release(sb2);
            }
            cCharAt = (char) i;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append(strRelease);
            sb22.append(cCharAt);
            strRelease = StringBuilderCache.release(sb22);
        }
        return strRelease;
    }

    public static Map<String, Long> LIZJ(String str) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(";|:")) != null && strArrSplit.length != 0) {
            for (int i = 0; i < strArrSplit.length - 1; i += 2) {
                try {
                    map.put(strArrSplit[i], Long.valueOf(Long.parseLong(strArrSplit[i + 1])));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.log.log27", "paplabufstr", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return map;
    }

    public static void LJIILIIL(Map map, ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            ((HashMap) map).put("brs", arrayList);
        }
    }

    public static void LJIIJ(Object obj, Map<String, Object> map) throws JSONException {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                LIZLLL(obj, entry.getValue(), entry.getKey());
            }
        }
    }

    public static void LJ(int i, Object obj, String str) throws JSONException {
        if (i != Integer.MIN_VALUE) {
            LIZLLL(obj, Integer.valueOf(i), str);
        }
    }

    public static void LJFF(int i, String str, Map map) {
        if (i != Integer.MIN_VALUE) {
            ((HashMap) map).put(str, Integer.valueOf(i));
        }
    }

    public static void LJI(long j, Object obj, String str) throws JSONException {
        if (j != -2147483648L) {
            LIZLLL(obj, Long.valueOf(j), str);
        }
    }

    public static void LJIIIZ(Object obj, String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str2)) {
            LIZLLL(obj, str2, str);
        }
    }

    public static void LJIIJJI(String str, String str2, Map map) {
        if (!TextUtils.isEmpty(str2)) {
            ((HashMap) map).put(str, str2);
        }
    }

    public static void LJIIL(ArrayList arrayList, String str, Object obj) throws JSONException {
        if (arrayList != null && !arrayList.isEmpty()) {
            LIZLLL(obj, arrayList, str);
        }
    }

    public static void LJII(long j, String str, Map map) {
        if (j != -2147483648L) {
            ((HashMap) map).put(str, Long.valueOf(j));
        }
    }

    public static void LJIIIIZZ(Object obj, String str, float f) throws JSONException {
        if (f != Float.MIN_VALUE && f != Float.NaN) {
            LIZLLL(obj, Float.valueOf(f), str);
        }
    }

    public static void LIZLLL(Object obj, Object obj2, String str) throws JSONException {
        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
            try {
                ((JSONObject) obj).put(str, JSONObject.wrap(obj2));
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.log27", "putInternal", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        ((Map) obj).put(str, obj2);
    }
}
