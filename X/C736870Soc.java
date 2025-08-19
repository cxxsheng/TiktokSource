package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;

/* renamed from: X.0Soc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C736870Soc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BubbleItemType.values().length];
        try {
            iArr[BubbleItemType.PLAY_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.rep5.h.ReplyStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BubbleItemType.SET_TIME_RANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.v2.st.int9.bu.st.rep5.h.ReplyStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
