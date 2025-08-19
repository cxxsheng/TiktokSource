package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;

/* renamed from: X.0l9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1351210l9o {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioPlayMode.values().length];
        try {
            iArr[AudioPlayMode.PLAY_IN_ORDER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.vie1.ListenAwemeFragmentVM$initViewModel$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayMode.PLAY_IN_REVERSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lis1.v2.vie1.ListenAwemeFragmentVM$initViewModel$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
