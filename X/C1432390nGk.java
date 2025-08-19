package X;

import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerNormalTabDataSourceType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1432390nGk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StickerNormalTabDataSourceType.values().length];
        try {
            iArr[StickerNormalTabDataSourceType.Favorite.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerNormalTabView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StickerNormalTabDataSourceType.Campaign.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerNormalTabView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
