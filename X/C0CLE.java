package X;

import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CLE, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CLE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiLinkConfig.LinkSource.values().length];
        try {
            iArr[MultiLinkConfig.LinkSource.APPLY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv92.mul3.pip1.LinkPipelineManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiLinkConfig.LinkSource.REPLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv92.mul3.pip1.LinkPipelineManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiLinkConfig.LinkSource.JOIN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv92.mul3.pip1.LinkPipelineManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
