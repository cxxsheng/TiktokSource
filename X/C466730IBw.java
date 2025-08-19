package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.0IBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466730IBw {
    public static AppContext LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile int LJI;
    public static volatile C0IBX LJIIJJI;
    public static C0IC6 LJIIL;
    public static final String[] LIZ = {"aid", Constants.EXTRA_KEY_APP_VERSION, "tt_data", "device_id"};
    public static final String[] LIZIZ = {"tt_data", "device_platform", "aid", "device_id", "iid"};
    public static final String[] LIZJ = {"aid", "version_code", "ab_version", "device_id", "iid", "device_platform", "app_log_priority"};
    public static final Object LJII = new Object();
    public static volatile String LJIIIIZZ = "app_log_encrypt_switch_count";
    public static final C0IC0 LJIIIZ = new C0IC1<ConcurrentHashMap<String, String>>() { // from class: X.0IC0
        @Override // X.C0IC1
        public final ConcurrentHashMap<String, String> LIZIZ() {
            return new ConcurrentHashMap<>();
        }
    };
    public static final ConcurrentHashMap<String, String> LJIIJ = new ConcurrentHashMap<>();

    public static void LIZ(Context context) {
        if (!LJ && context != null) {
            synchronized (LJII) {
                try {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, LJIIIIZZ, 0);
                    LJI = sharedPreferences.getInt("app_log_encrypt_faild_count", 0);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putInt("app_log_encrypt_faild_count", LJI + 1);
                    editorEdit.apply();
                    LJ = true;
                } finally {
                }
            }
        }
    }

    public static String LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(LJ(str, LIZ)).buildUpon();
        try {
            builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(LIZIZ(null, Uri.parse(str).getQuery().getBytes("UTF-8")), 8)));
            str = builderBuildUpon.build().toString();
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.NetUtilWrapper", "encryptUrl", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    public static void LJFF(Context context) {
        if (!LJFF && context != null) {
            synchronized (LJII) {
                try {
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, LJIIIIZZ, 0).edit();
                    if (LJI > 2) {
                        LJI -= 2;
                    } else {
                        LJI = 0;
                    }
                    editorEdit.putInt("app_log_encrypt_faild_count", LJI);
                    editorEdit.apply();
                    LJFF = true;
                } finally {
                }
            }
        }
    }

    public static byte[] LIZIZ(Context context, byte[] bArr) {
        byte[] bArrEncrypt = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (context != null) {
                LIZ(context);
                if (LJI < 3) {
                    bArrEncrypt = TTEncryptUtils.encrypt(byteArray, byteArray.length);
                    LJFF(context);
                    if (bArrEncrypt == null) {
                        C21657319ia.LIZ.LJ(StatsCountKeys.ENCRYPT_ERROR_COUNT, 1);
                    }
                }
            } else {
                bArrEncrypt = TTEncryptUtils.encrypt(byteArray, byteArray.length);
                if (bArrEncrypt == null) {
                    C21657319ia.LIZ.LJ(StatsCountKeys.ENCRYPT_ERROR_COUNT, 1);
                    return bArrEncrypt;
                }
            }
            return bArrEncrypt;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.NetUtilWrapper", "compressAndEncryptData", "java/lang/Throwable", ProfileManager.VERSION);
                C21657319ia.LIZ.LJ(StatsCountKeys.COMPRESS_ERROR_COUNT, 1);
                return null;
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    public static void LIZJ(Map<String, String> map, Map<String, String> map2) {
        try {
            if (!map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!StringUtils.isEmpty(key) && !StringUtils.isEmpty(value)) {
                            map2.put(key, value);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.NetUtilWrapper", "copyMap", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LJ(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str3 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
        }
        return builderBuildUpon.build().toString();
    }
}
