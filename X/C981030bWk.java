package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C981030bWk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TopGuideType.values().length];
        try {
            iArr[TopGuideType.GuideTypeBottomPanel.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.gu.pin5.tri5.NearbyPinComponentShowByConfigFrequencyTrigger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TopGuideType.GuideTypeFeedCard.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bi.gu.pin5.tri5.NearbyPinComponentShowByConfigFrequencyTrigger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TopGuideType.GuideTypeEnhanceSnackBar.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.bi.gu.pin5.tri5.NearbyPinComponentShowByConfigFrequencyTrigger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TopGuideType.GuideTypeDialog.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.aw.groupon.bi.gu.pin5.tri5.NearbyPinComponentShowByConfigFrequencyTrigger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
