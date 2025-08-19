package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState;
import com.bytedance.android.livesdk.revenue.interact.animation.RevTaskState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0QGX, reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class C0QGX {
    public static final /* synthetic */ int[] LIZ;

    static {
        RevTaskState.values();
        try {
            RevTaskState.START.ordinal();
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.int3.ani1.IRevAnimationServiceProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevTaskState.COMPLETE.ordinal();
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.int3.ani1.IRevAnimationServiceProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevTaskState.CANCEL.ordinal();
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.int3.ani1.IRevAnimationServiceProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr = new int[TaskState.values().length];
        try {
            iArr[TaskState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.int3.ani1.IRevAnimationServiceProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TaskState.COMPLETE.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.rev1.int3.ani1.IRevAnimationServiceProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TaskState.CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.rev1.int3.ani1.IRevAnimationServiceProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
