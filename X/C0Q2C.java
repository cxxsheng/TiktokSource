package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicGetType;
import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q2C, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q2C {
    public static final /* synthetic */ int[] LIZ;

    static {
        DynamicUpdateType.values();
        try {
            DynamicUpdateType.AVATAR.ordinal();
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ha.f.AvatarFeedDynamicHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr = new int[DynamicGetType.values().length];
        try {
            iArr[DynamicGetType.AVATAR.ordinal()] = 1;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.dyn.ha.f.AvatarFeedDynamicHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
