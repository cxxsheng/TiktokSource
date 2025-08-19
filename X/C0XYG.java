package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0XYG, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XYG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PopViewState.values().length];
        try {
            iArr[PopViewState.ON_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.popguide.TabPopGuideTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopViewState.ON_IGNORED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.popguide.TabPopGuideTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
