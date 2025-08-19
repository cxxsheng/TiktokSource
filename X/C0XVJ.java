package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;

/* renamed from: X.0XVJ, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XVJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleBarEvent.values().length];
        try {
            iArr[TitleBarEvent.EVENT_ON_PAUSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.mol.MoleSetCover$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarEvent.EVENT_ON_RESUME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.tit.mol.MoleSetCover$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarEvent.EVENT_ON_DESTROY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.pan.tit.mol.MoleSetCover$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
