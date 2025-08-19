package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;

/* renamed from: X.0l9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1351200l9n {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioPlayMode.values().length];
        try {
            iArr[AudioPlayMode.PLAY_IN_ORDER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pl.ListenAwemeNewPlayer$playerListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayMode.REPEAT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lis1.v2.pl.ListenAwemeNewPlayer$playerListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayMode.PLAY_IN_REVERSE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lis1.v2.pl.ListenAwemeNewPlayer$playerListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
