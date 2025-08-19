package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.SwitchConfigEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08Gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2130408Gd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SwitchConfigEnum.values().length];
        LIZ = iArr;
        try {
            iArr[SwitchConfigEnum.XSS_CALLBACK_ID_SWITCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.con1.jsb2.JsBridge2SwitchConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SwitchConfigEnum.PERMISSION_CONFIG_SYNC_PARSE_SWITCH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lau1.con1.jsb2.JsBridge2SwitchConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SwitchConfigEnum.PERMISSION_CONFIG_DEFAULT_FETCHED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lau1.con1.jsb2.JsBridge2SwitchConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SwitchConfigEnum.PERMISSION_CONFIG_INTERNAL_INIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lau1.con1.jsb2.JsBridge2SwitchConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
