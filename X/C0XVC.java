package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;

/* renamed from: X.0XVC, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XVC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleBarEvent.values().length];
        try {
            iArr[TitleBarEvent.EVENT_CLEAR_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.mol.MoleMoreMyBtnNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarEvent.EVENT_ON_DESTROY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.tit.mol.MoleMoreMyBtnNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
