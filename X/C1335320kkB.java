package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trends.utils.TrendsType;

/* renamed from: X.0kkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1335320kkB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrendsType.values().length];
        try {
            iArr[TrendsType.HOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.tre.TrendsDetailFeedPanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
