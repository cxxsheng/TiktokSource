package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;

/* renamed from: X.0RrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C713060RrJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrackPanelSlotType.values().length];
        try {
            iArr[TrackPanelSlotType.EFFECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.featurebinding.configs.SubTrackMusicSyncLinkageConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.MUSIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.featurebinding.configs.SubTrackMusicSyncLinkageConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.NLE_RENDER_INFO_STICKER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.featurebinding.configs.SubTrackMusicSyncLinkageConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.featurebinding.configs.SubTrackMusicSyncLinkageConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.SUBTITLE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.featurebinding.configs.SubTrackMusicSyncLinkageConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.featurebinding.configs.SubTrackMusicSyncLinkageConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
