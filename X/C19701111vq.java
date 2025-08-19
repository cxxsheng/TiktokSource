package X;

import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19701111vq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardAnimationEvent.State.values().length];
        try {
            iArr[CardAnimationEvent.State.ANIMATION_TASK_END.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.pre2.CardShowStatusReportObserverPreview$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CardAnimationEvent.State.EVENT_END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.liv8.pre2.CardShowStatusReportObserverPreview$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
