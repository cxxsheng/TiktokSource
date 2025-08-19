package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;

/* renamed from: X.13IF, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C13IF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TabLandGuideTriggerEventType.values().length];
        try {
            iArr[TabLandGuideTriggerEventType.ShoppingInner.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.TabLandGuideMobEventReportKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TabLandGuideTriggerEventType.PlayProgress.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.TabLandGuideMobEventReportKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
