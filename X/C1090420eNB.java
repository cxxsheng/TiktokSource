package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;

/* renamed from: X.0eNB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1090420eNB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IRenameManager.RecommendEntranceScene.values().length];
        try {
            iArr[IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.RenameManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRenameManager.RecommendEntranceScene.SHARE_PANEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.rec2.RenameManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
