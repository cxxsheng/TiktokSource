package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;

/* renamed from: X.0Soa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C736850Soa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BubbleItemType.values().length];
        try {
            iArr[BubbleItemType.EDIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.tag.h.TagStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BubbleItemType.PIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.v2.st.int9.bu.st.tag.h.TagStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BubbleItemType.DELETE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.ed.v2.st.int9.bu.st.tag.h.TagStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
