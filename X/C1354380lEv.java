package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.infosticker.repository.api.SearchStickerState;

/* renamed from: X.0lEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1354380lEv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchStickerState.values().length];
        try {
            iArr[SearchStickerState.SEARCH_STICKER_STICKER_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.inf3.v.in.sea.InfoStickerSearchListViewModel$SearchStateViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchStickerState.SEARCH_STICKER_STICKER_DOWNLOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.inf3.v.in.sea.InfoStickerSearchListViewModel$SearchStateViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchStickerState.SEARCH_STICKER_STICKER_NOT_DOWNLOAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.t.inf3.v.in.sea.InfoStickerSearchListViewModel$SearchStateViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchStickerState.SEARCH_STICKER_STICKER_DOWNLOAD_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.t.inf3.v.in.sea.InfoStickerSearchListViewModel$SearchStateViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchStickerState.SEARCH_STICKER_STICKER_DOWNLOAD_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.t.inf3.v.in.sea.InfoStickerSearchListViewModel$SearchStateViewModel$downloadStickerActual$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
