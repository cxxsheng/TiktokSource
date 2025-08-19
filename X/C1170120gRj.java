package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0gRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1170120gRj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KitType.values().length];
        try {
            iArr[KitType.LYNX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.loa.BulletContainerLoader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KitType.WEB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ui.com.loa.BulletContainerLoader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
