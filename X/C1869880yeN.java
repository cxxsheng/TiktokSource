package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.pipeline.task.PreCreateScene;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1869880yeN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreCreateScene.values().length];
        try {
            iArr[PreCreateScene.STRETCH_TREE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.pip1.ta.PreCreateNodeView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreCreateScene.PROTO_TREE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.pip1.ta.PreCreateNodeView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
