package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0GAA, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GAA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyPageType.values().length];
        try {
            iArr[NearbyPageType.TAB_GROUP_BUY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$feedRequestParams$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
