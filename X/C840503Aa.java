package X;

import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.03Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C840503Aa {
    public static C812502zg LIZ(C1025120cfr c1025120cfr) {
        if (c1025120cfr != null) {
            try {
                if (c1025120cfr.isAdded()) {
                    return (C812502zg) new ViewModelProvider(c1025120cfr).get(C812502zg.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.tr.fee206", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
