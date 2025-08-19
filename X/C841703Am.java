package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.smart.feature.SearchSmartFeatureConfig;

/* renamed from: X.03Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C841703Am {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchSmartFeatureConfig.FeatureType.values().length];
        try {
            iArr[SearchSmartFeatureConfig.FeatureType.SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.str.sma.fea.SearchSmartFeatureServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchSmartFeatureConfig.FeatureType.KEYS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.str.sma.fea.SearchSmartFeatureServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchSmartFeatureConfig.FeatureType.BIZS_AND_KEYS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.mix.str.sma.fea.SearchSmartFeatureServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
