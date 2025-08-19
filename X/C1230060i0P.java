package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;

/* renamed from: X.0i0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1230060i0P {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2CardMonitorAction.values().length];
        try {
            iArr[C2CardMonitorAction.BIND_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.com3.DebugComponent$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
