package X;

import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0fKE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127030fKE {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str) {
        if (str == null) {
            str = "#000000";
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.gol27", "pacolsaf2", "java/lang/Exception", ProfileManager.VERSION);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }
}
