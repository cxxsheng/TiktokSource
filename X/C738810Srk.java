package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;

/* renamed from: X.0Srk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C738810Srk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BubbleItemType.values().length];
        try {
            iArr[BubbleItemType.EDIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.has4.h.HashTagStickerCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
