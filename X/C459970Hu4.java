package X;

import com.GlobalProxyLancet;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0Hu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459970Hu4 {
    public static String LIZ;
    public static C459990Hu6 LIZIZ;
    public static Integer LIZJ;

    public static Integer LIZIZ() {
        int iIntValue;
        Integer num = LIZJ;
        if (num == null) {
            iIntValue = -1;
        } else {
            iIntValue = num.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
