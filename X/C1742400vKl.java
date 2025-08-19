package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.utils.ReplaceStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0vKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1742400vKl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReplaceStrategy.values().length];
        try {
            iArr[ReplaceStrategy.SYSTEM_EMOJI.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.onl.OnlineSmallEmojiAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplaceStrategy.DOUYIN_EMOJI.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.em.sma3.onl.OnlineSmallEmojiAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplaceStrategy.ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.em.sma3.onl.OnlineSmallEmojiAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
