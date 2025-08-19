package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.profile.enterlocation.ItemPosition;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aE6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C931030aE6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ItemPosition.values().length];
        try {
            iArr[ItemPosition.IN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.li.pr.enterlocation.EnterLocationStrategyV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ItemPosition.BELOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.li.pr.enterlocation.EnterLocationStrategyV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ItemPosition.UPON.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.li.pr.enterlocation.EnterLocationStrategyV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
