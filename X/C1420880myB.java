package X;

import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0myB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1420880myB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveEffectScene.values().length];
        try {
            iArr[LiveEffectScene.GiftMenuPreview.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerSelectDialogFactory$createLiveStickerSelectDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveEffectScene.GiftMenuLive.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.st.ui.LiveStickerSelectDialogFactory$createLiveStickerSelectDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
