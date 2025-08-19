package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;

/* renamed from: X.0XVT, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XVT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleBarEvent.values().length];
        try {
            iArr[TitleBarEvent.EVENT_LOAD_FULL_USER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.mol.MoleFansShake$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarEvent.EVENT_CLEAR_DATA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.tit.mol.MoleFansShake$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarEvent.EVENT_ON_DESTROY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.pan.tit.mol.MoleFansShake$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
