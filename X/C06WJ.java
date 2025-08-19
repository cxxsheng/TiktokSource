package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06WJ, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C06WJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ClearScreenConst$AnimType.values().length];
        try {
            iArr[ClearScreenConst$AnimType.TRANS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cle3.ut.ClearScreenUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ClearScreenConst$AnimType.ALPHA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.cle3.ut.ClearScreenUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ClearScreenConst$AnimType.None.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.cle3.ut.ClearScreenUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
