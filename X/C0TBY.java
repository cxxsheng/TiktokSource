package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;

/* renamed from: X.0TBY, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0TBY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DisplayPosition.values().length];
        try {
            iArr[DisplayPosition.ADVANCE_SETTINGS_PANEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.ScheduledPublishSettingItem$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DisplayPosition.PUBLISH_EXTEND_AREA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.set6.ite.ScheduledPublishSettingItem$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
