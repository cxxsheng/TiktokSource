package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0baV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C983360baV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RemoveType.values().length];
        try {
            iArr[RemoveType.REMOVE_SELF.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.NearbyC2Feed$triggerRemoveCard$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RemoveType.REMOVE_RECOMMEND_AFTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.c2.f.NearbyC2Feed$triggerRemoveCard$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
