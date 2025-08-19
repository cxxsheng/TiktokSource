package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.digg.DiggAlienationResManager;

/* renamed from: X.14Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20275314Ey {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DiggAlienationResManager.ResType.values().length];
        try {
            iArr[DiggAlienationResManager.ResType.ICON_DIGG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dig1.DiggAlienationResManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DiggAlienationResManager.ResType.DOUBLE_DIGG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.dig1.DiggAlienationResManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
