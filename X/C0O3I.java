package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* renamed from: X.0O3I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3I {
    public static final HashMap<String, Typeface> LIZ = new HashMap<>();

    public static void LIZIZ(DmtTextView dmtTextView) {
        if (dmtTextView == null) {
            return;
        }
        Context context = dmtTextView.getContext();
        Typeface typefaceLIZ = LIZ(context, "fonts/ByteNumber-Bold.ttf");
        if (typefaceLIZ == null) {
            typefaceLIZ = LIZ(context, "fonts/DIN_Alternate.ttf");
        }
        if (dmtTextView.getTypeface() != typefaceLIZ) {
            dmtTextView.setTypeface(typefaceLIZ);
        }
    }

    public static Typeface LIZ(Context context, String str) {
        Typeface typefaceCreateFromAsset = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap<String, Typeface> map = LIZ;
        if (!map.containsKey(str) && context != null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(context.getApplicationContext().getAssets(), str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ut.ttf1", "gtyp", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            LIZ.put(str, typefaceCreateFromAsset);
            return typefaceCreateFromAsset;
        }
        return map.get(str);
    }
}
