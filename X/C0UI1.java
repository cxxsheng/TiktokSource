package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.DetailPageType;

/* renamed from: X.0UI1, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPageType.values().length];
        try {
            iArr[DetailPageType.TENDS_DETAIL_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.GeneralActivityEntryManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPageType.MUSIC_DETAIL_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.v2.he.GeneralActivityEntryManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
