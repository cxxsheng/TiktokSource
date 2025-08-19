package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_media_choose_vh_leak_fix")
/* renamed from: X.00hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C193200hz {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_media_choose_vh_leak_fix", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMediaChooseVHLeak", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
