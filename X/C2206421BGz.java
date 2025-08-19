package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;

/* renamed from: X.1BGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2206421BGz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2PreloadType.values().length];
        try {
            iArr[C2PreloadType.BOTTOM_TAB_TOUCH_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.se.pre148.C2RecommendPreloadCoverTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreloadType.TAB_TOUCH_DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2r.se.pre148.C2RecommendPreloadCoverTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreloadType.PRE_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2r.se.pre148.C2RecommendPreloadCoverTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
