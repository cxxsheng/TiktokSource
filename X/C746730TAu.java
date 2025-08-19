package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;

/* renamed from: X.0TAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C746730TAu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishSettingName.values().length];
        try {
            iArr[PublishSettingName.ANCHORS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.PublishPageWhiteListSettingsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishSettingName.PERMISSION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.set6.PublishPageWhiteListSettingsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishSettingName.SOCIAL_LAST_SELECT_PERMISSION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.com.set6.PublishPageWhiteListSettingsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishSettingName.SOCIAL_SELECT_PERMISSION_REMIND.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.ui.com.set6.PublishPageWhiteListSettingsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
