package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.NLETrackSlotLinkageType;

/* renamed from: X.0SKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C723840SKt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NLETrackSlotLinkageType.values().length];
        try {
            iArr[NLETrackSlotLinkageType.TEXT_STICKER_FOLLOW_MAIN_TRACK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLETrackSlotLinkageType.SUBTITLE_FOLLOW_MAIN_TRACK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLETrackSlotLinkageType.SUBTITLE_TEXT_TEMPLATE_FOLLOW_MAIN_TRACK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLETrackSlotLinkageType.INFO_STICKER_FOLLOW_MAIN_TRACK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLETrackSlotLinkageType.EFFECT_FOLLOW_MAIN_TRACK.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLETrackSlotLinkageType.SUB_TRACK_SLOT_FOLLOW_MAIN_TRACK_MUSIC_SYNC.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLETrackSlotLinkageType.SOUND_EFFECT_FOLLOW_MAIN_TRACK.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.featurebinding.InfiniNLEMainTrackLinkageConfigComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
