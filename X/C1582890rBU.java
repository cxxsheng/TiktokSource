package X;

import com.bytedance.android.live.core.log.ALogger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582890rBU {
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final ArrayList<Long> LIZIZ = new ArrayList<>();
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA);
    public static String LIZLLL;

    @JvmStatic
    public static final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("LiveKeyboard", info);
    }

    @JvmStatic
    public static final void LIZ(Exception exception, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(exception, "exception");
        ALogger.e("LiveKeyboard", msg, exception);
    }

    @JvmStatic
    public static final void LIZJ(String info, boolean z) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("LiveKeyboard", info);
        if (z) {
            LIZ.add(info);
            LIZIZ.add(Long.valueOf(System.currentTimeMillis()));
        }
    }
}
