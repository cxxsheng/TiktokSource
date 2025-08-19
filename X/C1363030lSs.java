package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.views.LiveWindowEvent;

/* renamed from: X.0lSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1363030lSs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveWindowEvent.values().length];
        LIZ = iArr;
        try {
            iArr[LiveWindowEvent.ATTACH_TO_EDGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.AppbrandLiveWindow$16", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[LiveWindowEvent.CLICK_BACK_ARROW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.vie3.AppbrandLiveWindow$16", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
