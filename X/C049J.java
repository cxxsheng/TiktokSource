package X;

import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.android.format.ui.FormatHeadLineTextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049J {
    public static Typeface LIZ;

    public static boolean LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fontPath: ");
        sb.append(str);
        ALogger.i("FormatFontUtil", StringBuilderCache.release(sb));
        boolean z = false;
        if (str == null) {
            return false;
        }
        if (str.length() > 0 && new File(str).exists()) {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fontPath is Exsit: ");
        sb2.append(z);
        ALogger.i("FormatFontUtil", StringBuilderCache.release(sb2));
        return z;
    }

    public static void LIZIZ(FormatHeadLineTextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        try {
            if (LIZ == null) {
                LIZ = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(str);
            }
            Typeface typeface = LIZ;
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.ut.FormatFontUtil", "setevsur", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("FormatFontUtil", e.toString());
        }
    }
}
