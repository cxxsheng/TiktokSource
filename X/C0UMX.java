package X;

import com.bytedance.android.xr.group.room.StateResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UMX, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UMX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StateResult.values().length];
        try {
            iArr[StateResult.DOWNGRADE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.man.eco12.ResolutionOptUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StateResult.REVERSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.man.eco12.ResolutionOptUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StateResult.KEEP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.man.eco12.ResolutionOptUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
