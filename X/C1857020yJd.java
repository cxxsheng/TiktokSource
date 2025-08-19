package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857020yJd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(int i) {
        if (i < 8304) {
            return false;
        }
        if (i <= 11263) {
            return true;
        }
        if (i < 12288) {
            return false;
        }
        if (i <= 12543) {
            return true;
        }
        if (i < 12800) {
            return false;
        }
        if (i > 13055) {
            return i >= 126976 ? i <= 129647 : i >= 77824 && i <= 78241;
        }
        return true;
    }

    public static int LIZ(CharSequence seq) {
        Intrinsics.checkNotNullParameter(seq, "seq");
        try {
            String string = seq.toString();
            Charset charsetForName = Charset.forName("GBK");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = string.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Charset charsetForName2 = Charset.forName("ISO8859_1");
            Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
            return new String(bytes, charsetForName2).length();
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.t.ava8", "gcha18len", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static C1857050yJg LIZIZ(String str) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(str, "str");
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = Character.codePointAt(str, iCharCount);
            char cCharAt = str.charAt(iCharCount);
            if (LIZJ(iCodePointAt)) {
                iLIZ = 2;
            } else {
                iLIZ = LIZ(String.valueOf(cCharAt));
            }
            int i2 = iLIZ + i;
            if (i2 > 8) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
            i = i2;
        }
        C1857050yJg c1857050yJg = new C1857050yJg();
        c1857050yJg.LIZIZ = i;
        String strSubstring = str.substring(0, iCharCount);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        c1857050yJg.LIZ = strSubstring;
        return c1857050yJg;
    }
}
