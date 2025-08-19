package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;

/* renamed from: X.0tHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final /* synthetic */ class C1663370tHI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractStickerParams.InteractSceneType.values().length];
        try {
            iArr[InteractStickerParams.InteractSceneType.VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.InteractSceneTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractStickerParams.InteractSceneType.INTERACT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.InteractSceneTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
