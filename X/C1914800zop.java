package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ugc.component.RateCard;

/* renamed from: X.0zop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1914800zop {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RateCard.values().length];
        try {
            iArr[RateCard.NPS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.NewPoiRateLynxView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RateCard.NPS_V2.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.u.com3.NewPoiRateLynxView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RateCard.ENTRY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.p.u.com3.NewPoiRateLynxView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
