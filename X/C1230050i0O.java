package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;

/* renamed from: X.0i0O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1230050i0O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2CardMonitorAction.values().length];
        try {
            iArr[C2CardMonitorAction.ON_VIEW_DETACHED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.pe.CommonMonitorComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2CardMonitorAction.COVER_LOAD_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.new8.com3.pe.CommonMonitorComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2CardMonitorAction.COVER_LOAD_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2p.im.new8.com3.pe.CommonMonitorComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
