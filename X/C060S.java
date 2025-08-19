package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.060S, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C060S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ClearScreenConst$GuideType.values().length];
        try {
            iArr[ClearScreenConst$GuideType.CLEAR_MODE_CHECK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.GestureGuideCompositeWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ClearScreenConst$GuideType.SHOW_CLEAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.w.GestureGuideCompositeWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
