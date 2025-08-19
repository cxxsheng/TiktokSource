package X;

import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0DQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C343080DQh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadStatus.values().length];
        try {
            iArr[LoadStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro131.PromoListStyleProductFeedFragment$initSubscribe$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.FINISH_NO_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf6.pro131.PromoListStyleProductFeedFragment$initSubscribe$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
