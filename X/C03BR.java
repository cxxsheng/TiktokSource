package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType;

/* renamed from: X.03BR, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C03BR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SettingSearchRootSectionType.values().length];
        try {
            iArr[SettingSearchRootSectionType.ACCOUNT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.sea.SettingSearchManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SettingSearchRootSectionType.GENERAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.sea.SettingSearchManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SettingSearchRootSectionType.ABOUT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.sea.SettingSearchManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
