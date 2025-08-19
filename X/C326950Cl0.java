package X;

import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Cl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C326950Cl0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayerViewScene.values().length];
        try {
            iArr[PlayerViewScene.SCENE_PRODUCT_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.playerblock.PlayAbilityUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayerViewScene.SCENE_PLAY_BACK_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.de.w.playerblock.PlayAbilityUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayerViewScene.SCENE_FLOAT_WINDOW_VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc.de.w.playerblock.PlayAbilityUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayerViewScene.SCENE_HEAD_MORE_VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.anc.de.w.playerblock.PlayAbilityUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayerViewScene.SCENE_HEAD_GALLERY_VIDEO.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.sh.anc.de.w.playerblock.PlayAbilityUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
