package X;

import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1431520nFL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveStickerDialog.Companion.SpecialTabType.values().length];
        try {
            iArr[LiveStickerDialog.Companion.SpecialTabType.SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.vie1.StickerDataViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveStickerDialog.Companion.SpecialTabType.FAVORITE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.st.vie1.StickerDataViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ef.st.vie1.StickerDataViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
