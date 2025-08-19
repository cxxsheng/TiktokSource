package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1533490pto {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SccConfig.SccLevel.values().length];
        try {
            iArr[SccConfig.SccLevel.NOTICE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.BulletContainerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SccConfig.SccLevel.DENY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ui.com.BulletContainerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
