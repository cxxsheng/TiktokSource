package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;

/* renamed from: X.0Qhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C681700Qhp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.values().length];
        try {
            iArr[RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.LARGE_56_56.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.doc1.ut.DockBarLayoutUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.LARGE_FONT_SIZE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.doc1.ut.DockBarLayoutUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
