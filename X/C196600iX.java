package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_hint_bitmap_pos_error_fix")
/* renamed from: X.00iX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196600iX {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
            if (SettingsManager.getInstance().getIntValue("im_hint_bitmap_pos_error_fix", 1) != 1) {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMHintBitmapPosErrorFix", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
