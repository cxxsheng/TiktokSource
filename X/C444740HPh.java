package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444740HPh extends AbstractC464700I4b {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final Map<String, String> LJII;

    @Override // X.AbstractC464700I4b
    public final String LIZJ() {
        return "dxty";
    }

    static {
        RSAPublicKey rSAPublicKey;
        String strLIZ;
        byte[] bArrDoFinal;
        String strLIZ2 = "";
        byte[] bArr = C443670HLe.LIZ;
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        while (sb.length() < 16) {
            sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt((int) (secureRandom.nextFloat() * 62)));
        }
        LIZ = sb.toString();
        LIZIZ = String.valueOf(System.currentTimeMillis());
        LIZJ = "Android-30100";
        LIZLLL = HTTP.VERSION;
        LJ = "json";
        try {
            rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC5se07mkN71qsSJHjZ2Z0+Z+4LlLvf2sz7Md38VAa3EmAOvI7vZp3hbAxicL724ylcmisTPtZQhT/9C+25AELqy9PN9JmzKpwoVTUoJvxG4BoyT49+gGVl6s6zo1byNoHUzTfkmRfmC9MC53HvG8GwKP5xtcdptFjAIcgIR7oAWQIDAQAB", 0)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.StringEncryptUtils", "lopub1k", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            rSAPublicKey = null;
        }
        byte[] bytes = LIZ.getBytes(Charset.defaultCharset());
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, rSAPublicKey);
            strLIZ = C443670HLe.LIZ(cipher.doFinal(bytes));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.kite_device.uti.StringEncryptUtils", "encryptWithRSA", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            strLIZ = "";
        }
        LJFF = strLIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("timeStamp=");
        sb2.append(LIZIZ);
        String strRelease = StringBuilderCache.release(sb2);
        String str = LIZ;
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C443670HLe.LIZ);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes2 = strRelease.getBytes("UTF-8");
            cipher2.init(1, secretKeySpec, ivParameterSpec);
            strLIZ2 = C443670HLe.LIZ(cipher2.doFinal(bytes2));
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.kite_device.uti.StringEncryptUtils", "enc1waes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        LJI = strLIZ2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("9386206798");
        sb3.append(LIZJ);
        sb3.append(LJ);
        sb3.append(LJFF);
        sb3.append(strLIZ2);
        sb3.append(LIZLLL);
        String strRelease2 = StringBuilderCache.release(sb3);
        try {
            SecretKeySpec secretKeySpec2 = new SecretKeySpec("tgIBkg304BUpjGHLSq1wYYb0Xs77pMIm".getBytes("UTF-8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec2);
            bArrDoFinal = mac.doFinal(strRelease2.getBytes("UTF-8"));
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.kite_device.uti.StringEncryptUtils", "HmacSHA1Encrypt", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            bArrDoFinal = new byte[0];
        }
        String strLIZ3 = C443670HLe.LIZ(bArrDoFinal);
        HashMap map = new HashMap();
        LJII = map;
        map.put("appId", "9386206798");
        map.put("format", LJ);
        map.put("version", LIZLLL);
        map.put("clientType", LIZJ);
        map.put("sign", strLIZ3);
        map.put("paramKey", LJFF);
        map.put("paramStr", LJI);
    }

    @Override // X.AbstractC464700I4b
    public final void LIZIZ(final C0HQW c0hqw, final C0I4Z c0i4z) {
        final C444810HPo c444810HPo = new C444810HPo();
        final String strLIZJ = C0HMC.LIZJ(c0hqw.LIZ);
        final String strLIZLLL = C0HMC.LIZLLL(c0hqw.LIZ);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        NetworkMethodEnum networkMethodEnum = NetworkMethodEnum.POST;
        Uri.Builder builderBuildUpon = Uri.parse("https://id6.me/gw/preuniq.do").buildUpon();
        for (Map.Entry entry : ((HashMap) LJII).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        AbstractC464700I4b.LIZ(c0hqw, strLIZJ, map, networkMethodEnum, strLIZLLL, "https://id6.me/gw/preuniq.do", builderBuildUpon.build().getQuery(), new InterfaceC464740I4f() { // from class: X.0HPm
            @Override // X.InterfaceC464740I4f
            public final void LIZIZ(C0HO1 c0ho1) {
                try {
                    this.LJI.LIZLLL(c0ho1, c444810HPo, c0hqw.LIZIZ, strLIZJ, strLIZLLL, jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaTelecomOperator$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                } catch (Throwable th) {
                    C0HQY.LIZLLL("[uaid] ", "电信# uaid result请求成功，开始回调~~~");
                    ((C0I4Z) c0i4z).LIZ(c444810HPo, null);
                    throw th;
                }
                C0HQY.LIZLLL("[uaid] ", "电信# uaid result请求成功，开始回调~~~");
                ((C0I4Z) c0i4z).LIZ(c444810HPo, null);
            }

            @Override // X.InterfaceC464740I4f
            public final void LIZ(C0HO1 c0ho1, WorkerStatusEnum workerStatusEnum) {
                try {
                    this.LJI.LIZLLL(c0ho1, c444810HPo, c0hqw.LIZIZ, strLIZJ, strLIZLLL, jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaTelecomOperator$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                } catch (Throwable th) {
                    C0HQY.LIZIZ("[uaid] ", "电信# uaid result请求失败，开始回调~~~");
                    ((C0I4Z) c0i4z).LIZ(c444810HPo, workerStatusEnum);
                    throw th;
                }
                C0HQY.LIZIZ("[uaid] ", "电信# uaid result请求失败，开始回调~~~");
                ((C0I4Z) c0i4z).LIZ(c444810HPo, workerStatusEnum);
            }
        });
    }

    public final void LIZLLL(C0HO1 c0ho1, C444810HPo c444810HPo, int i, String str, String str2, long j) throws JSONException {
        String strOptString;
        boolean z;
        String str3 = "";
        if (c0ho1 != null && !TextUtils.isEmpty(c0ho1.LIZLLL)) {
            try {
                JSONObject jSONObject = new JSONObject(c0ho1.LIZLLL);
                jSONObject.put("appId", i);
                jSONObject.put("carrier", str);
                jSONObject.put("networkStatus", str2);
                jSONObject.put("time", System.currentTimeMillis() - j);
                c444810HPo.LIZIZ = jSONObject;
                c444810HPo.LIZ = c0ho1.LIZIZ;
                int iOptInt = jSONObject.optInt("result", InterfaceC444840HPr.LIZIZ.intValue());
                if (iOptInt == 0) {
                    String strOptString2 = jSONObject.optString("data", "");
                    try {
                        String strLIZIZ = C443670HLe.LIZIZ(strOptString2, LIZ);
                        if (TextUtils.isEmpty(strLIZIZ)) {
                            strOptString = "";
                        } else {
                            strOptString = new JSONObject(strLIZIZ).optString("accessCode", "");
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append(" UAID Token解密成功=");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb));
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaTelecomOperator", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("UAID Token解密失败=");
                                sb2.append(e.getMessage());
                                StringBuilderCache.release(sb2);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Decryption failed: ");
                                sb3.append(e.getMessage());
                                sb3.append(", data: ");
                                sb3.append(strOptString2);
                                C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb3));
                                c444810HPo.LIZJ = strOptString;
                                c444810HPo.LIZLLL = iOptInt;
                                c444810HPo.LJ = jSONObject.optString("msg", "");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str);
                                sb4.append(" UAID解析结果=");
                                sb4.append(c444810HPo);
                                C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb4));
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        strOptString = "";
                    }
                    c444810HPo.LIZJ = strOptString;
                }
                c444810HPo.LIZLLL = iOptInt;
                c444810HPo.LJ = jSONObject.optString("msg", "");
                StringBuilder sb42 = StringBuilderCache.get();
                sb42.append(str);
                sb42.append(" UAID解析结果=");
                sb42.append(c444810HPo);
                C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb42));
                return;
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.kite_device.wo.uaid.ChinaTelecomOperator", "hres1", "org/json/JSONException", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(c0ho1.LIZLLL)) {
                    str3 = c0ho1.LIZLLL;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append(" JSON parsing error: ");
                sb5.append(e3.getMessage());
                C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb5));
                c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(str);
                sb6.append("JSON parsing error: ");
                sb6.append(e3.getMessage());
                sb6.append(",body=");
                sb6.append(str3);
                c444810HPo.LJ = StringBuilderCache.release(sb6);
                return;
            }
        }
        c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
        c444810HPo.LJ = "Empty response body";
        C0HQY.LIZIZ("[uaid] ", "Empty response body");
    }
}
