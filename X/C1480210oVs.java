package X;

import com.bytedance.android.livesdk.revenue.service.effect.RevStickerPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1480210oVs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevStickerPanel.values().length];
        try {
            iArr[RevStickerPanel.STICKER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.ef.RevEffectServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevStickerPanel.EFFECT_ATMOSPHERE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.ef.RevEffectServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
