package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.host.ui.LoadingShowStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ztD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1917520ztD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadingShowStyle.values().length];
        try {
            iArr[LoadingShowStyle.LOCAL_LIFE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoDefaultLoadMore$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingShowStyle.LOCAL_LIFE_WITH_DOUBLE_BALL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.dit.com.v.DitoDefaultLoadMore$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
