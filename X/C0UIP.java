package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.center.EntryScene;

/* renamed from: X.0UIP, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntryScene.values().length];
        try {
            iArr[EntryScene.PERSONAL_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ProfileServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
