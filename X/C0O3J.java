package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* renamed from: X.0O3J, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3J {
    public static final HashMap<String, Typeface> LIZ = new HashMap<>();

    public static Typeface LIZ(Context context) {
        Typeface typefaceLIZIZ = LIZIZ(context, "fonts/ByteNumber-Bold.ttf");
        if (typefaceLIZIZ == null) {
            return LIZIZ(context, "fonts/DIN_Alternate.ttf");
        }
        return typefaceLIZIZ;
    }

    public static Typeface LIZIZ(Context context, String str) {
        Typeface typefaceCreateFromAsset = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap<String, Typeface> map = LIZ;
        if (!map.containsKey(str) && context != null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(context.getApplicationContext().getAssets(), str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.ttf1", "gtyp", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            LIZ.put(str, typefaceCreateFromAsset);
            return typefaceCreateFromAsset;
        }
        return map.get(str);
    }
}
