package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;

/* renamed from: X.0lQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1361430lQI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TextStickerEditText.FillMode.values().length];
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_COLOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerShadeController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerShadeController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerShadeController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerShadeController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerShadeController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
