package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0bVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C980470bVq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyPageType.values().length];
        try {
            iArr[NearbyPageType.TAB_GROUP_BUY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.NearbyC2Feed$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyPageType.PAGE_GROUP_BUY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.c2.f.NearbyC2Feed$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
