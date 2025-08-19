package cn.com.chinatelecom.account.api.a;

import com.GlobalProxyLancet;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public class d {
    public static final String a = "d";
    public static final Charset b = Charset.forName("UTF-8");
    public static byte[] c = {68, 64, 94, 49, 50, 83};

    public static String a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr2[i] = bArr[i];
                for (byte b2 : c) {
                    bArr2[i] = (byte) (b2 ^ bArr2[i]);
                }
            }
            return new String(bArr2);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }
}
