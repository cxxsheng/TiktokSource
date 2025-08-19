package X;

import com.bytedance.android.live.broadcastgame.opengame.service.PanelStateReportService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1476940oQb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PanelStateReportService.PanelState.EnumC0068PanelState.values().length];
        try {
            iArr[PanelStateReportService.PanelState.EnumC0068PanelState.Show.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.se.PanelStateReportService$PanelState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PanelStateReportService.PanelState.EnumC0068PanelState.Hide.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.se.PanelStateReportService$PanelState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
