package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.02Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C604202Hd {
    public static final int LIZ(float f, int i) {
        if (f <= 0.0f) {
            return i;
        }
        try {
            return MathKt__MathJVMKt.roundToInt(i * f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ut.isi1", "sidbarrou2tsca1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ISideBarLargeModeProcessor, Int roundToScale error: " + e);
            return i;
        }
    }
}
