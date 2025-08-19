package X;

import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CLI, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CLI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperateType.values().length];
        try {
            iArr[OperateType.APPLY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv92.mul3.pip1.LinkPipelineManager$startCheckLinkPermission$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OperateType.REPLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv92.mul3.pip1.LinkPipelineManager$startCheckLinkPermission$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OperateType.JOIN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv92.mul3.pip1.LinkPipelineManager$startCheckLinkPermission$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
