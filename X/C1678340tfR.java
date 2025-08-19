package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;

/* renamed from: X.0tfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1678340tfR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AlienCardTemplateRefreshMessage.NotifyType.values().length];
        try {
            iArr[AlienCardTemplateRefreshMessage.NotifyType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.real_time.AlienCardTemplateRealTimeTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlienCardTemplateRefreshMessage.NotifyType.MODIFY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ali.real_time.AlienCardTemplateRealTimeTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
