package X;

import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UJC, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiPlayerScene.values().length];
        try {
            iArr[MultiPlayerScene.IN_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.lin.pl.MultiPlayerScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiPlayerScene.PREVIEW_FEED_FULL_SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.lin.pl.MultiPlayerScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
