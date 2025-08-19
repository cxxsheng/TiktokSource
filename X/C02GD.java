package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02GD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GD {
    public static String LIZ(String str, String str2) throws UnsupportedEncodingException {
        try {
            if (str2 == null) {
                str = URLEncoder.encode(str, "ISO_8859_1");
            } else if (!Intrinsics.areEqual(str2, "null_encoding")) {
                str = URLEncoder.encode(str, str2);
            }
            Intrinsics.checkNotNullExpressionValue(str, "{\n                if (en…          }\n            }");
            return str;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.ba.ru.n.htt6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }
}
