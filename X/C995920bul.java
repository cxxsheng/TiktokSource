package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0bul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C995920bul {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[NearbyPageType.values().length];
        try {
            iArr[NearbyPageType.TAB_GROUP_BUY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyPageType.PAGE_GROUP_BUY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[NearbyC2CardState.values().length];
        try {
            iArr2[NearbyC2CardState.BACKGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NearbyC2CardState.ON_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NearbyC2CardState.ON_RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
