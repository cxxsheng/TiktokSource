package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q2P, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q2P {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DynamicUpdateType.values().length];
        try {
            iArr[DynamicUpdateType.GUEST_LINK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ha.GuestLinkDynamicHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SNAPSHOT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.dyn.ha.GuestLinkDynamicHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
