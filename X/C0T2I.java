package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;

/* renamed from: X.0T2I, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0T2I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TextStickerEditText.FillMode.values().length];
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_COLOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.edi.adv3.ADVEditorTextStickerEditorScene$initTextStyle$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.tex8.edi.adv3.ADVEditorTextStickerEditorScene$initTextStyle$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.tex8.edi.adv3.ADVEditorTextStickerEditorScene$initTextStyle$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.st.tex8.edi.adv3.ADVEditorTextStickerEditorScene$initTextStyle$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.st.tex8.edi.adv3.ADVEditorTextStickerEditorScene$initTextStyle$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
