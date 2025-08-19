package X;

import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.crypto.bdle.BDLECryptoManager;

/* renamed from: X.19yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21758019yp {
    public static final /* synthetic */ int LIZ = 0;

    static {
        "0123456789ABCDEF".toCharArray();
    }

    public static String LIZIZ(String str, boolean z) {
        switch (str.hashCode()) {
            case -2146660230:
                if (!str.equals("CRYPTO_ACTION_ENCRYPT")) {
                    return "invalid action";
                }
                if (z) {
                    return "bytecastsdk_indicator_crypto_encrypt";
                }
                return "ByteCast_Crypto_Encrypt";
            case -1496579674:
                if (!str.equals("CRYPTO_ACTION_FILL_DEVICE_INFO")) {
                    return "invalid action";
                }
                if (z) {
                    return "bytecastsdk_indicator_crypto_fill_deviceinfo";
                }
                return "ByteCast_Crypto_Fill_DeviceInfo";
            case -1083205312:
                if (!str.equals("CRYPTO_ACTION_PARSE_DEVICE_INFO")) {
                    return "invalid action";
                }
                if (z) {
                    return "bytecastsdk_indicator_crypto_parse_deviceinfo";
                }
                return "ByteCast_Crypto_Parse_DeviceInfo";
            case 1003141026:
                if (!str.equals("CRYPTO_ACTION_DECRYPT")) {
                    return "invalid action";
                }
                if (z) {
                    return "bytecastsdk_indicator_crypto_decrypt";
                }
                return "ByteCast_Crypto_Decrypt";
            default:
                return "invalid action";
        }
    }

    public static void LIZ(ContextManager.CastContext castContext, String str, String str2, String str3, String str4, int i, String str5) {
        BDLECryptoManager bDLECryptoManager = BDLECryptoManager.INSTANCE;
        String cryptoVersion = bDLECryptoManager.getCryptoVersion(castContext, str);
        String peerCryptoVersion = bDLECryptoManager.getPeerCryptoVersion(castContext, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfCryptoVer: ");
        sb.append(cryptoVersion);
        sb.append(", peerCryptoVer: ");
        sb.append(peerCryptoVersion);
        sb.append(", content: ");
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = LIZIZ(str2, true);
        String strLIZIZ2 = LIZIZ(str2, false);
        ContextManager.getTeaEventTrack(castContext).trackCastCryptoEvent(strLIZIZ, str3, strRelease, i, str5);
        ContextManager.getMonitor(castContext).sendByteCastCryptoEvent(strLIZIZ2, str3, strRelease, i, str5);
    }
}
