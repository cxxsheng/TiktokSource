package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecScene;

/* renamed from: X.1AAI, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FlashMobRecScene.values().length];
        try {
            iArr[FlashMobRecScene.FLASH_MOB_EDIT_SCENE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla2.FlashMobRecScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FlashMobRecScene.TEXT_STICKER_EDIT_PANEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.fla2.FlashMobRecScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FlashMobRecScene.VIDEO_EDIT_PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.fla2.FlashMobRecScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
