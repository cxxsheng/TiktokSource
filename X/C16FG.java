package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;

/* renamed from: X.16FG, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C16FG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UgcSceneType.values().length];
        try {
            iArr[UgcSceneType.POI.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ev.RateEventConstants$EventFrom$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UgcSceneType.POI_UGC_LIST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.u.ev.RateEventConstants$EventFrom$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UgcSceneType.SPU_UGC_LIST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.p.u.ev.RateEventConstants$EventFrom$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UgcSceneType.LIFE_VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.p.u.ev.RateEventConstants$EventFrom$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
