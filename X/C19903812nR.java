package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("poi_request_prefetch")
/* renamed from: X.12nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903812nR {

    @Group
    public static C19903912nS LIZ;

    public static C19903912nS LIZ() {
        C19903912nS c19903912nS;
        C19903912nS c19903912nS2 = LIZ;
        if (c19903912nS2 != null) {
            return c19903912nS2;
        }
        try {
            c19903912nS = (C19903912nS) SettingsManager.getInstance().getValueSafely("poi_request_prefetch", C19903912nS.class, LIZ);
            if (c19903912nS == null) {
                c19903912nS = new C19903912nS(20, 20, new C19904012nT(false, 3, 10));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre3.new41.set.pre122", "g", "java/lang/Exception", ProfileManager.VERSION);
            c19903912nS = new C19903912nS(20, 20, new C19904012nT(false, 3, 10));
        }
        LIZ = c19903912nS;
        return c19903912nS;
    }
}
