package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ab.XplayABService;

/* renamed from: X.1278, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class AnonymousClass1278 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XplayABService.ConfigType.values().length];
        try {
            iArr[XplayABService.ConfigType.RTC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.ab.XplayABImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XplayABService.ConfigType.MIDDLEWARE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.xg.gro4.ab.XplayABImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
