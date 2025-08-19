package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;

/* renamed from: X.0XVB, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XVB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleBarEvent.values().length];
        try {
            iArr[TitleBarEvent.EVENT_LOAD_FULL_USER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.mol.MoleTitle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
