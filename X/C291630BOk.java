package X;

import com.bytedance.android.livesdk.livecommerce.iron.listheader.CustomEllipsisPositionTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C291630BOk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CustomEllipsisPositionTextView.EllipsisMode.values().length];
        try {
            iArr[CustomEllipsisPositionTextView.EllipsisMode.FORWARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.CustomEllipsisPositionTextView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CustomEllipsisPositionTextView.EllipsisMode.BACKWARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ir.lis7.CustomEllipsisPositionTextView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
