package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.060T, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C060T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ClearScreenConst$GuideType.values().length];
        try {
            iArr[ClearScreenConst$GuideType.SHOW_CLICK_CLEAR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.GuidePageController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ClearScreenConst$GuideType.SHOW_CLICK_CLEAR_ENTER_ROOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.w.GuidePageController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ClearScreenConst$GuideType.SHOW_CLEAR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.w.GuidePageController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
