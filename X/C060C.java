package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.060C, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C060C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ClearScreenConst$GuideType.values().length];
        LIZ = iArr;
        try {
            iArr[ClearScreenConst$GuideType.CLEAR_MODE_CHECK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.int3.AudiencePortraitInteractionFragment$22", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ClearScreenConst$GuideType.SHOW_CLEAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.int3.AudiencePortraitInteractionFragment$22", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
