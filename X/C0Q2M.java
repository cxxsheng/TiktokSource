package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q2M, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q2M {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DynamicUpdateType.values().length];
        try {
            iArr[DynamicUpdateType.SEAT_ANIMATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ha.f.AudioLayoutFeedDynamicHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
