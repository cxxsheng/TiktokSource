package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType;

/* renamed from: X.0ULQ, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DescWidthChangeType.values().length];
        try {
            iArr[DescWidthChangeType.NEW_STORY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.ut.FeedDescLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DescWidthChangeType.JX_STYLE_2.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.men1.ut.FeedDescLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DescWidthChangeType.EXPAND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.men1.ut.FeedDescLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DescWidthChangeType.DEFAULT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.men1.ut.FeedDescLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
