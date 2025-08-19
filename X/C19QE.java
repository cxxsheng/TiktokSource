package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;

/* renamed from: X.19QE, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C19QE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QAvoidModuleType.values().length];
        try {
            iArr[QAvoidModuleType.Container.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.avo.FeedAvoidPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QAvoidModuleType.Component.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.uim.avo.FeedAvoidPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
