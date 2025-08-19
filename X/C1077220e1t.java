package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;

/* renamed from: X.0e1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1077220e1t {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QUIModuleBusinessScene.values().length];
        try {
            iArr[QUIModuleBusinessScene.FEED_LAYER_MASK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.mu.FeedMusicPlayListAnchorService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
