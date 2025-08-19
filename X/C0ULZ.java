package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;

/* renamed from: X.0ULZ, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NLynxShotScene.values().length];
        try {
            iArr[NLynxShotScene.DIAMOND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ut.NLynxShotHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLynxShotScene.FEED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bas1.ut.NLynxShotHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
