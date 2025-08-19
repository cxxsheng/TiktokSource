package X;

import com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sZH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1636080sZH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IRevFloatingBannerManager.Element.values().length];
        try {
            iArr[IRevFloatingBannerManager.Element.PublicScreen.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.ui.RevFloatingBannerManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevFloatingBannerManager.Element.EntryAnim.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.ui.RevFloatingBannerManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
