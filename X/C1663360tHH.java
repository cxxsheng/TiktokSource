package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;

/* renamed from: X.0tHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1663360tHH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractStickerParams.InteractSceneType.values().length];
        try {
            iArr[InteractStickerParams.InteractSceneType.VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.inf2.int3.con9.w.InteractStickerWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractStickerParams.InteractSceneType.INTERACT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.inf2.int3.con9.w.InteractStickerWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
