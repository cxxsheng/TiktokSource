package X;

import android.text.TextUtils;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qe4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562170qe4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str == null) {
                str = "";
            }
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    public static GeckoConfig LIZJ(C1562160qe3 c1562160qe3, String str) {
        GeckoConfig geckoConfig = c1562160qe3.LIZLLL.get(str);
        if (geckoConfig == null) {
            return c1562160qe3.LIZJ;
        }
        return geckoConfig;
    }

    public static String LIZ(String str, String str2) {
        if (str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            sb.append(StringsKt__StringsKt.removePrefix(str2, (CharSequence) "/"));
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
