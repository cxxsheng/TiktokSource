package X;

import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1932807at {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevToolbarConstants.values().length];
        try {
            iArr[RevToolbarConstants.Gift.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.to.RevToolbarAnimServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
