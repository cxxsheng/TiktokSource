package X;

import com.bytedance.android.livesdk.revenue.service.interactivity.RevMockMessageSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIF, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevMockMessageSource.values().length];
        try {
            iArr[RevMockMessageSource.GIFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.int.RevInteractivityServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
