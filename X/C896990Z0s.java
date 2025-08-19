package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Z0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C896990Z0s {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CacheType.values().length];
        try {
            iArr[CacheType.PRE_RENDER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.ti.TimelineReporter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CacheType.REUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.mon.ti.TimelineReporter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
