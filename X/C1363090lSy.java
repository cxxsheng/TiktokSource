package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowLayout;

/* renamed from: X.0lSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1363090lSy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveWindowLayout.LiveWindowStatus.values().length];
        try {
            iArr[LiveWindowLayout.LiveWindowStatus.RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.LiveWindowLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveWindowLayout.LiveWindowStatus.LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.vie3.LiveWindowLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
