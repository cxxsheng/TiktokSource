package X;

import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1800890wr6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthEvent.values().length];
        try {
            iArr[AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.per.con8.man.MiniGameAuthUIManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthEvent.EVENT_FACIAL_VERIFY_PROTOCOL_CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.per.con8.man.MiniGameAuthUIManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthEvent.EVENT_THIRD_PART_AUTHORIZE_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.per.con8.man.MiniGameAuthUIManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthEvent.EVENT_ON_POPUP_SHOW.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.m.per.con8.man.MiniGameAuthUIManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
