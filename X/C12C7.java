package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueState;

/* renamed from: X.12C7, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C12C7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IQueueState.values().length];
        try {
            iArr[IQueueState.RANKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.xpl.XPlayQueueListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IQueueState.READY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.scx.eng.xpl.XPlayQueueListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IQueueState.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.scx.eng.xpl.XPlayQueueListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
