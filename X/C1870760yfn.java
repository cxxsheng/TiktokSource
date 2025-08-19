package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.pipeline.task.CreateFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1870760yfn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CreateFrom.values().length];
        try {
            iArr[CreateFrom.CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt$buildViewTree$createFromAction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CreateFrom.STATIC_ATTRS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt$buildViewTree$createFromAction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
