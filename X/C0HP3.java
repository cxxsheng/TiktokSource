package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HP3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HP3 {
    public final Map<String, String> LIZ = new ConcurrentHashMap();

    public final String LIZJ(String str) throws JSONException {
        boolean zContains;
        String strSubstring;
        boolean z;
        int i = 0;
        if (str == null) {
            zContains = false;
        } else {
            zContains = str.contains("%%secretKey=");
        }
        if (zContains) {
            strSubstring = str.substring(0, str.indexOf("%%secretKey="));
            String strSubstring2 = str.substring(str.lastIndexOf("=") + 1);
            if (!TextUtils.isEmpty(strSubstring2)) {
                ((ConcurrentHashMap) this.LIZ).put(strSubstring, strSubstring2);
            }
            z = true;
        } else {
            strSubstring = str;
            z = false;
        }
        if ((z || str.contains("secretKey")) && (str.length() == strSubstring.length() || strSubstring.contains("secretKey"))) {
            Boolean boolValueOf = Boolean.valueOf(z);
            CrashlyticsWrapper.log("ImageEncryptUtils parse failed: rawUrl=" + str + ", parseUrl=" + strSubstring + ", contain=" + boolValueOf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("service", "secret_key_parse_error");
                jSONObject.put("raw_url", str);
                jSONObject.put("parse_url", strSubstring);
                if (boolValueOf.booleanValue()) {
                    i = 1;
                }
                jSONObject.put("is_contain", i);
                MonitorUtils.monitorCommonLog("im_error_event", jSONObject);
                return strSubstring;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.ima65", "mosec1kpaer", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return strSubstring;
    }

    public static Pair<byte[], Integer> LIZ(byte[] bArr, String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int length = str.length() / 2;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr2[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 12, bArr.length);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(Arrays.copyOfRange(bArr, 0, 12));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange);
        return new Pair<>(bArrDoFinal, Integer.valueOf(bArrDoFinal.length));
    }

    public final Pair LIZIZ(InputStream inputStream, long j, String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            String str2 = (String) ((ConcurrentHashMap) this.LIZ).get(str);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray != null) {
                    Pair<byte[], Integer> pairLIZ = LIZ(byteArray, str2);
                    inputStream = new ByteArrayInputStream((byte[]) pairLIZ.first);
                    j = ((Integer) pairLIZ.second).intValue();
                }
            } finally {
                ((ConcurrentHashMap) this.LIZ).remove(str);
            }
        }
        return new Pair(inputStream, Long.valueOf(j));
    }
}
