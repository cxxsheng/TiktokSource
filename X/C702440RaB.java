package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;

/* renamed from: X.0RaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C702440RaB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IStickerGuideMob.StickerGuideType.values().length];
        try {
            iArr[IStickerGuideMob.StickerGuideType.GIF.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.gu.RecordStickerGuideFactoryKt$recordStickerGuideFactory$2$3$onMob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IStickerGuideMob.StickerGuideType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.pa.gu.RecordStickerGuideFactoryKt$recordStickerGuideFactory$2$3$onMob$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
