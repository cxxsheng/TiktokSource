package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ModifyType;

/* renamed from: X.0UN1, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UN1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ModifyType.values().length];
        try {
            iArr[ModifyType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuBlockingWordsListPortraitPanel$openInputFragment$inputFragment$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ModifyType.CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.dan.ui.DanmakuBlockingWordsListPortraitPanel$openInputFragment$inputFragment$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
