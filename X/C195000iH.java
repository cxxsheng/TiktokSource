package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("post_item_prefetch_switch")
/* renamed from: X.00iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C195000iH {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("post_item_prefetch_switch", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.PostItemPrefetchSwitchSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
