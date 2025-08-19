package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: X.0Wsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841460Wsv {
    public static int LIZ(CharSequence charSequence) {
        try {
            return new String(charSequence.toString()).getBytes("GBK").length;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.mai23", "getLengthByRule$profile_release", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return charSequence.length();
        }
    }

    public static int LIZIZ(Character ch) {
        if (ch != null) {
            ch.charValue();
            try {
                return new String("" + ch).getBytes("GBK").length;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.mai23", "getLengthByRule$profile_release", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                return new String("" + ch).getBytes(Charset.defaultCharset()).length;
            }
        }
        return 0;
    }
}
