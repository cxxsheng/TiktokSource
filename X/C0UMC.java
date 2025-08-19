package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UMC, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UMC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewViewShowingStatus.values().length];
        try {
            iArr[PreviewViewShowingStatus.SHOWED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.act18.red.PreviewActivitiesRedPacketController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewViewShowingStatus.NOT_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.w.act18.red.PreviewActivitiesRedPacketController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
