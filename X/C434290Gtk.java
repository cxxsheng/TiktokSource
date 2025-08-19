package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: X.0Gtk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434290Gtk {
    public static int LJ(String str) throws NumberFormatException {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length <= 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (i2 == 0) {
                i = Integer.parseInt(strArrSplit[i2]);
            } else {
                i = (i * 100) + Integer.parseInt(strArrSplit[i2]);
            }
        }
        return i;
    }

    public static String LIZJ(String str) {
        int iIndexOf;
        String strSubstring = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("stream-")) {
            int iIndexOf2 = str.indexOf("stream-");
            if (str.contains(".flv")) {
                iIndexOf = str.indexOf(".flv");
            } else if (str.contains("/index.m3u8")) {
                iIndexOf = str.indexOf("/index.m3u8");
            } else if (str.contains(".sdp")) {
                iIndexOf = str.indexOf(".sdp");
            } else {
                iIndexOf = -1;
            }
            if (iIndexOf > iIndexOf2) {
                String strSubstring2 = str.substring(iIndexOf2 + 7, iIndexOf);
                if (!TextUtils.isEmpty(strSubstring2)) {
                    if (!strSubstring2.contains("_")) {
                        strSubstring = "origin";
                    } else {
                        int iIndexOf3 = strSubstring2.indexOf("_");
                        if (iIndexOf3 != -1) {
                            strSubstring = strSubstring2.substring(iIndexOf3 + 1);
                        }
                    }
                }
            }
        }
        if (TextUtils.equals(strSubstring, "origin") && str.contains("only_audio=1")) {
            return "ao";
        }
        return strSubstring;
    }

    public static boolean LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
            for (int i = 0; i < iMin; i++) {
                int length = strArrSplit[i].length() - strArrSplit2[i].length();
                if (length != 0 || (length = strArrSplit[i].compareTo(strArrSplit2[i])) != 0) {
                    if (length > 0) {
                        return true;
                    }
                }
            }
            if (strArrSplit.length - strArrSplit2.length <= 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static String LIZIZ(int i, String str) {
        String str2;
        if (i != 0 && i != 1) {
            str2 = str;
        } else {
            try {
                if (TextUtils.isEmpty(str)) {
                    str = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase(Locale.getDefault());
                }
                str2 = str + "." + System.currentTimeMillis();
                if (i == 1) {
                    str2 = str2 + "." + UUID.randomUUID().toString().hashCode();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.LiveUtils", "generateSessionId", "java/lang/Exception", ProfileManager.VERSION);
                return str + "." + System.currentTimeMillis();
            }
        }
        if (i == 2) {
            return str + "." + VideoLiveManager.sAppSessionUUID + "." + VideoLiveManager.sPlaySessionIndex.incrementAndGet() + "." + AppLog.getAppId();
        }
        return str2;
    }

    public static Object LIZLLL(String str, Object obj, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has(str)) {
            if (obj == null) {
                return jSONObject.optString(str, null);
            }
            if (obj.getClass() == String.class) {
                return jSONObject.optString(str, (String) obj);
            }
            if (obj.getClass() == Integer.class) {
                return Integer.valueOf(jSONObject.optInt(str, ((Integer) obj).intValue()));
            }
            if (obj.getClass() == Float.class) {
                return Float.valueOf(Float.parseFloat(jSONObject.optString(str)));
            }
            if (obj.getClass() == Long.class) {
                return Long.valueOf(jSONObject.optLong(str, ((Long) obj).longValue()));
            }
            if (obj.getClass() == Double.class) {
                return Double.valueOf(jSONObject.optDouble(str, ((Double) obj).doubleValue()));
            }
            if (obj.getClass() == Boolean.class) {
                return Boolean.valueOf(jSONObject.optBoolean(str, false));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknow type: ");
            sb.append(str);
            MyLog.d("LiveUtils", StringBuilderCache.release(sb));
        }
        return obj;
    }
}
