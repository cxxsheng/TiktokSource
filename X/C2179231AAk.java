package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutDragGuide;

/* renamed from: X.1AAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179231AAk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuetLayoutDragGuide.LayoutModeEnum.values().length];
        try {
            iArr[DuetLayoutDragGuide.LayoutModeEnum.UP_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.due.DuetLayoutDragGuide$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuetLayoutDragGuide.LayoutModeEnum.THREE_SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.due.DuetLayoutDragGuide$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
