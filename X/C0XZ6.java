package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleFloor;

/* renamed from: X.0XZ6, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XZ6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MoleFloor.values().length];
        try {
            iArr[MoleFloor.FIRST_FLOOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.PandaMoles$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MoleFloor.SECOND_FLOOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.tit.PandaMoles$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
