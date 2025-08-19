package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree;

/* renamed from: X.0JOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C495620JOz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SCAdFree.AdType.values().length];
        try {
            iArr[SCAdFree.AdType.BANNER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.SCAdFree$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SCAdFree.AdType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.SCAdFree$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SCAdFree.AdType.INTERSTITIAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.min1.ubasicbase.sta.sta2.SCAdFree$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
