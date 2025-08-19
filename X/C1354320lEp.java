package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.infosticker.repository.api.InfoStickerState;

/* renamed from: X.0lEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1354320lEp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfoStickerState.values().length];
        try {
            iArr[InfoStickerState.INFO_STICKER_STATE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.inf3.v.in.main1.InfoStickerStateNewViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfoStickerState.INFO_STICKER_STATE_DOWNLOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.inf3.v.in.main1.InfoStickerStateNewViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfoStickerState.INFO_STICKER_STATE_NOT_DOWNLOAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.t.inf3.v.in.main1.InfoStickerStateNewViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.t.inf3.v.in.main1.InfoStickerStateNewViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.t.inf3.v.in.main1.InfoStickerStateNewViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
