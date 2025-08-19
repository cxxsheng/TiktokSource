package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;

/* renamed from: X.0RrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C713100RrN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrackPanelSlotType.values().length];
        try {
            iArr[TrackPanelSlotType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorTrackPanelComponent$createTrackPanelActionListenerDelegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.SUBTITLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorTrackPanelComponent$createTrackPanelActionListenerDelegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorTrackPanelComponent$createTrackPanelActionListenerDelegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
