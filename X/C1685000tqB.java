package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalEvent;

/* renamed from: X.0tqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1685000tqB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OPhysicalEvent.values().length];
        try {
            iArr[OPhysicalEvent.LEFT_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.opl.mod1.phy.OBrightnessControlPresenter$onBind$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OPhysicalEvent.LEFT_SWIPING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.opl.mod1.phy.OBrightnessControlPresenter$onBind$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OPhysicalEvent.UP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.opl.mod1.phy.OBrightnessControlPresenter$onBind$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
