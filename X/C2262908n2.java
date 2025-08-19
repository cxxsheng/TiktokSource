package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingShowStyle;

/* renamed from: X.08n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2262908n2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiLoadingShowStyle.values().length];
        try {
            iArr[PoiLoadingShowStyle.LOCAL_LIFE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoDefaultLoadMore$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiLoadingShowStyle.LOCAL_LIFE_WITH_DOUBLE_BALL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.dit.v.DitoDefaultLoadMore$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
