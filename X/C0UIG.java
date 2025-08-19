package X;

import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task.AtlasSceneState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AtlasSceneState.values().length];
        try {
            iArr[AtlasSceneState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.mo.c.b.a.li.pe.ta.AtlasAsyncExecutor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
