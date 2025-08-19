package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewEventType;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewPageType;

/* renamed from: X.0lNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1359560lNH {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[StickerViewPageType.values().length];
        try {
            iArr[StickerViewPageType.MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.cre2.edi.st.pa.EditStickerPanelScene$bindView$10$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StickerViewPageType.EMOJI.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.cre2.edi.st.pa.EditStickerPanelScene$bindView$10$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[StickerViewEventType.values().length];
        try {
            iArr2[StickerViewEventType.DATA_VISIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.te.cre2.edi.st.pa.EditStickerPanelScene$bindView$10$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[StickerViewEventType.BIND_DATA.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.te.cre2.edi.st.pa.EditStickerPanelScene$bindView$10$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[StickerViewEventType.CATEGORY_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.te.cre2.edi.st.pa.EditStickerPanelScene$bindView$10$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[StickerViewEventType.STICKER_CLICK.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.te.cre2.edi.st.pa.EditStickerPanelScene$bindView$10$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
