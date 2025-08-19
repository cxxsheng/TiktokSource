package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.monitor.TraceType;

/* renamed from: X.1G9Y, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1G9Y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TraceType.values().length];
        try {
            iArr[TraceType.CARD_BIND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mon.JankReasonAnalyzer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TraceType.CARD_CREATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.mon.JankReasonAnalyzer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TraceType.CARD_MEASURE_LAYOUT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.mon.JankReasonAnalyzer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
