package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;

/* renamed from: X.13sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20191213sh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TabLandGuideTriggerEventConsumer.LandType.values().length];
        try {
            iArr[TabLandGuideTriggerEventConsumer.LandType.TabId.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.abi.TabLandGuideTriggerEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TabLandGuideTriggerEventConsumer.LandType.Schema.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.abi.TabLandGuideTriggerEventConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
