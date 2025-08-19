package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;

/* renamed from: X.0e1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1077200e1r {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QUIModuleBusinessScene.values().length];
        try {
            iArr[QUIModuleBusinessScene.FEED_LAYER_MASK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.mu.FeedMusicStarAnchorService$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
