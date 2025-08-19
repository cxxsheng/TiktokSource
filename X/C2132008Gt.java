package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.DataSourceType;
import com.ss.android.ugc.aweme.privacy.model.SortSourceType;

/* renamed from: X.08Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2132008Gt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DataSourceType.values().length];
        try {
            iArr[DataSourceType.Friends.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spi.PrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataSourceType.FriendsWithoutCanNotSeeMe.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spi.PrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataSourceType.CloseFriends.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.spi.PrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataSourceType.MateWithoutCanNotSeeDaily.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.spi.PrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        SortSourceType.values();
        try {
            SortSourceType.INTIMACY.ordinal();
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.spi.PrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
