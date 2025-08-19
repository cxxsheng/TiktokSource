package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;

/* renamed from: X.1923, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class AnonymousClass1923 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConvertPageType.values().length];
        LIZ = iArr;
        try {
            iArr[ConvertPageType.LIVE_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.AdHalfWebPageController$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ConvertPageType.GOODS_DETAIL_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.vie3.car4.AdHalfWebPageController$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
