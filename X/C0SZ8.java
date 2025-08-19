package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;

/* renamed from: X.0SZ8, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SZ8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BubbleItemType.values().length];
        try {
            iArr[BubbleItemType.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.inf3.InfoStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BubbleItemType.SET_TIME_RANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.inf3.InfoStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BubbleItemType.PIN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.edi1.inf3.InfoStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BubbleItemType.EDIT_SUBTITLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.edi1.inf3.InfoStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
