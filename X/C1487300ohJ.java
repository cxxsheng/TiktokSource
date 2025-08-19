package X;

import com.bytedance.android.livesdk.revenue.service.feature.IRevFeatureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ohJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1487300ohJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IRevFeatureService.RevFeatureType.values().length];
        try {
            iArr[IRevFeatureService.RevFeatureType.STATIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.fea.RevPortraitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevFeatureService.RevFeatureType.DYNAMIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.fea.RevPortraitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevFeatureService.RevFeatureType.MONITOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.fea.RevPortraitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevFeatureService.RevFeatureType.DYNAMIC_MONITOR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.se.fea.RevPortraitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
