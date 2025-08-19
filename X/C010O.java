package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("familiar_feed_unsupported_aweme_type")
/* renamed from: X.010O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010O {
    public static final int[] LIZ;

    static {
        int[] iArr;
        try {
            iArr = (int[]) SettingsManager.getInstance().getValueSafely("familiar_feed_unsupported_aweme_type", int[].class, null);
            if (iArr == null) {
                iArr = new int[0];
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.exp1.FamiliarUnsupportedAwemeTypeSetting", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            iArr = new int[0];
        }
        LIZ = iArr;
    }
}
