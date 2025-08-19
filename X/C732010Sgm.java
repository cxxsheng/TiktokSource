package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.EffectSlotType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Sgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C732010Sgm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EffectSlotType.values().length];
        try {
            iArr[EffectSlotType.SEGMENT_INFO_STICKER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.PixtelTemplateUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectSlotType.SEGMENT_TEXT_TEMPLATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.PixtelTemplateUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectSlotType.SEGMENT_TEXT_STICKER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.PixtelTemplateUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectSlotType.SEGMENT_NEW_TEXT_TEMPLATE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ut.PixtelTemplateUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
