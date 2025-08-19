package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0gRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1170030gRa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KitType.values().length];
        try {
            iArr[KitType.WEB.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.hy.im.mon.LoadUriMonitorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KitType.LYNX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.hy.im.mon.LoadUriMonitorDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
