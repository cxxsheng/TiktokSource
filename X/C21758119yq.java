package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.crypto.bdle.BDLECryptoManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21758119yq {
    public static final String LIZ = C21758119yq.class.getSimpleName();

    public static String LIZJ(ServiceInfo serviceInfo) {
        String str;
        Map<String, String> map;
        if (serviceInfo != null && (map = serviceInfo.deviceParams) != null && map.containsKey("cryptoUniqueKey")) {
            str = serviceInfo.deviceParams.get("cryptoUniqueKey");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static void LIZIZ(ContextManager.CastContext castContext, SourceDeviceInfo sourceDeviceInfo) {
        boolean z;
        long j;
        String cryptoVersion;
        CastLogger logger = ContextManager.getLogger(castContext);
        String str = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillDeviceInfoWithFeatureInfo: deviceInfo: ");
        sb.append(sourceDeviceInfo);
        logger.d(str, StringBuilderCache.release(sb));
        C21758019yp.LIZ(castContext, null, "CRYPTO_ACTION_FILL_DEVICE_INFO", "start", "", -1, "");
        if (castContext != null) {
            if (C2211531BaG.LIZ(castContext) && BDLECryptoManager.INSTANCE.isSupportCrypto(castContext)) {
                z = true;
            } else {
                z = false;
            }
            long j2 = sourceDeviceInfo.bitmap;
            if (z) {
                j = j2 | 1;
            } else {
                j = j2 & (-2);
            }
            sourceDeviceInfo.bitmap = j;
            String selfPSK = "";
            if (!z) {
                cryptoVersion = "";
            } else {
                cryptoVersion = BDLECryptoManager.INSTANCE.getCryptoVersion(castContext, null);
            }
            sourceDeviceInfo.encryptVersion = cryptoVersion;
            if (z) {
                selfPSK = BDLECryptoManager.INSTANCE.getSelfPSK(castContext, null);
            }
            sourceDeviceInfo.preSharedKey = selfPSK;
            if (z) {
                C21758019yp.LIZ(castContext, null, "CRYPTO_ACTION_FILL_DEVICE_INFO", "success", "", -1, "");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("configSupport crypto: ");
            sb2.append(C2211531BaG.LIZ(castContext));
            sb2.append(", module support crypto: ");
            sb2.append(BDLECryptoManager.INSTANCE.isSupportCrypto(castContext));
            C21758019yp.LIZ(castContext, null, "CRYPTO_ACTION_FILL_DEVICE_INFO", "failure", StringBuilderCache.release(sb2), 102, "self device not support crypto feature");
            return;
        }
        C21758019yp.LIZ(castContext, null, "CRYPTO_ACTION_FILL_DEVICE_INFO", "failure", "", 101, "castcontext or deviceInfo is null");
    }

    public static String LIZLLL(ContextManager.CastContext castContext, String str, String str2) {
        int i;
        if (castContext != null && !TextUtils.isEmpty(str)) {
            BDLECryptoManager bDLECryptoManager = BDLECryptoManager.INSTANCE;
            if (bDLECryptoManager.isInCrypto(str)) {
                return bDLECryptoManager.decrypt(castContext, str, str2);
            }
        }
        boolean zIsInCrypto = BDLECryptoManager.INSTANCE.isInCrypto(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("castcontext: ");
        sb.append(castContext);
        sb.append(", isInCrypto: ");
        sb.append(zIsInCrypto);
        String strRelease = StringBuilderCache.release(sb);
        if (zIsInCrypto) {
            i = 401;
        } else {
            i = 402;
        }
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", strRelease, i, "castcontext or deviceUniqueKey is null, or not in crypto");
        return "DEFAULT_CRYPTO_RESULT_ERROR";
    }

    public static String LJ(ContextManager.CastContext castContext, String str, String str2) {
        int i;
        if (castContext != null && !TextUtils.isEmpty(str)) {
            BDLECryptoManager bDLECryptoManager = BDLECryptoManager.INSTANCE;
            if (bDLECryptoManager.isInCrypto(str)) {
                return bDLECryptoManager.encrypt(castContext, str, str2);
            }
        }
        boolean zIsInCrypto = BDLECryptoManager.INSTANCE.isInCrypto(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("castcontext: ");
        sb.append(castContext);
        sb.append(", isInCrypto: ");
        sb.append(zIsInCrypto);
        String strRelease = StringBuilderCache.release(sb);
        if (zIsInCrypto) {
            i = 301;
        } else {
            i = 302;
        }
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_ENCRYPT", "failure", strRelease, i, "castcontext or deviceUniqueKey is null, or not in crypto");
        return "DEFAULT_CRYPTO_RESULT_ERROR";
    }

    public static String LJFF(ContextManager.CastContext castContext, String str, String str2) {
        int i;
        int i2;
        CastLogger logger = ContextManager.getLogger(castContext);
        String str3 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryEncryptCmdIfNeed: deviceUniqueKey: ");
        sb.append(str);
        sb.append(", originCmdText: ");
        sb.append(str2);
        logger.d(str3, StringBuilderCache.release(sb));
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_ENCRYPT", "start", "", -1, "");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "DEFAULT_CRYPTO_RESULT_ERROR";
        if (castContext != null && !TextUtils.isEmpty(str) && BDLECryptoManager.INSTANCE.isInCrypto(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString(MiPushMessage.KEY_CONTENT, "");
                String strLJ = LJ(castContext, str, strOptString);
                if (!TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strLJ)) {
                    jSONObject.putOpt(MiPushMessage.KEY_CONTENT, strLJ);
                    if (TextUtils.equals(strOptString, strLJ)) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    jSONObject.putOpt("encrypt", Integer.valueOf(i2));
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.cas.com9.ut.CmdUtil", "tryEncryptCmdIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("json error: ");
                sb2.append(th.getLocalizedMessage());
                C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_ENCRYPT", "failure", "", 303, StringBuilderCache.release(sb2));
                CastLogger logger2 = ContextManager.getLogger(castContext);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryEncryptCmdIfNeed error: ");
                sb3.append(th.getLocalizedMessage());
                logger2.d(str3, StringBuilderCache.release(sb3));
            }
            CastLogger logger3 = ContextManager.getLogger(castContext);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tryEncryptCmdIfNeed: deviceUniqueKey: ");
            sb4.append(str);
            sb4.append(", result: ");
            sb4.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            logger3.d(str3, StringBuilderCache.release(sb4));
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        boolean zIsInCrypto = BDLECryptoManager.INSTANCE.isInCrypto(str);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("castcontext: ");
        sb5.append(castContext);
        sb5.append(", isInCrypto: ");
        sb5.append(zIsInCrypto);
        String strRelease = StringBuilderCache.release(sb5);
        if (zIsInCrypto) {
            i = 301;
        } else {
            i = 302;
        }
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_ENCRYPT", "failure", strRelease, i, "castcontext or deviceUniqueKey is null, or not in crypto");
        return "DEFAULT_CRYPTO_RESULT_ERROR";
    }

    public static String LIZ(ContextManager.CastContext castContext, String str, String str2, String str3) {
        JSONObject jSONObject;
        String strRelease = str2;
        CastLogger logger = ContextManager.getLogger(castContext);
        String str4 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryDecryptCmdIfNeed: deviceUniqueKey: ");
        sb.append(str);
        sb.append(", originCmdText: ");
        sb.append(strRelease);
        logger.d(str4, StringBuilderCache.release(sb));
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "start", "", -1, "");
        if (castContext != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(strRelease);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.cas.com9.ut.CmdUtil", "tryDecryptCmdIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
                CastLogger logger2 = ContextManager.getLogger(castContext);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryDecryptCmdIfNeed error: ");
                sb2.append(th.getLocalizedMessage());
                logger2.i(str4, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("json error: ");
                sb3.append(th.getLocalizedMessage());
                C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", "", 404, StringBuilderCache.release(sb3));
            }
            if (jSONObject.optInt("encrypt", 0) == 1) {
                String strLIZLLL = LIZLLL(castContext, str, jSONObject.optString(MiPushMessage.KEY_CONTENT, ""));
                if (!TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strLIZLLL)) {
                    int iIndexOf = strRelease.indexOf("\"content\":") + 10;
                    int iIndexOf2 = strRelease.indexOf("\"", iIndexOf + 1);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease.substring(0, iIndexOf));
                    sb4.append(strLIZLLL);
                    sb4.append(strRelease.substring(iIndexOf2 + 1));
                    strRelease = StringBuilderCache.release(sb4);
                }
                CastLogger logger3 = ContextManager.getLogger(castContext);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("tryDecryptCmdIfNeed: deviceUniqueKey: ");
                sb5.append(str);
                sb5.append(", result: ");
                sb5.append(strRelease);
                logger3.d(str4, StringBuilderCache.release(sb5));
            } else {
                C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", "", 403, "cmd is not in encrypt mode");
            }
            strRelease = "DEFAULT_CRYPTO_RESULT_ERROR";
            CastLogger logger32 = ContextManager.getLogger(castContext);
            StringBuilder sb52 = StringBuilderCache.get();
            sb52.append("tryDecryptCmdIfNeed: deviceUniqueKey: ");
            sb52.append(str);
            sb52.append(", result: ");
            sb52.append(strRelease);
            logger32.d(str4, StringBuilderCache.release(sb52));
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("castcontext: ");
            sb6.append(castContext);
            C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", StringBuilderCache.release(sb6), 401, "castcontext or deviceUniqueKey is null");
            strRelease = "DEFAULT_CRYPTO_RESULT_ERROR";
        }
        if (TextUtils.equals("DEFAULT_CRYPTO_RESULT_ERROR", strRelease)) {
            return str3;
        }
        return strRelease;
    }
}
