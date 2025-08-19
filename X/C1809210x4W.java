package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;

/* renamed from: X.0x4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1809210x4W {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LaunchAppStrategyManager.ResultType.values().length];
        try {
            iArr[LaunchAppStrategyManager.ResultType.LAUNCH_OK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LaunchAppStrategyManager.ResultType.USER_CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LaunchAppStrategyManager.ResultType.LAUNCH_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LaunchAppStrategyManager.ResultType.NEED_UPDATE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LaunchAppStrategyManager.ResultType.NOT_INSTALL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.mi.me.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LaunchAppStrategyManager.ResultType.EXCEPTION_OCCURRED.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.mi.me.m.bu.ext15.lau6.LaunchExternalAppServiceImpl$launchExternalApp$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
