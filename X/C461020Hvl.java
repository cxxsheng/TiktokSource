package X;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.zip.CRC32;

/* renamed from: X.0Hvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461020Hvl {
    public static byte[] LIZIZ(String str) {
        CRC32 crc32 = new CRC32();
        crc32.update(str.getBytes());
        long value = crc32.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("|");
        sb.append(value);
        return Base64.encode(StringBuilderCache.release(sb).getBytes(), 0);
    }

    public static String LIZ(byte[] bArr) {
        try {
            String str = new String(Base64.decode(bArr, 0));
            int iLastIndexOf = str.lastIndexOf("|");
            String strSubstring = str.substring(0, iLastIndexOf);
            String strSubstring2 = str.substring(iLastIndexOf + 1);
            CRC32 crc32 = new CRC32();
            crc32.update(strSubstring.getBytes());
            if (strSubstring2.equals(Long.toString(crc32.getValue()))) {
                return strSubstring;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.dataunion.SimpleCipher", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
