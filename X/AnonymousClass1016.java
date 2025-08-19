package X;

import com.bytedance.android.ec.hybrid.xelement.ecomdraglist.DragDirection;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1016, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class AnonymousClass1016 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DragDirection.values().length];
        try {
            iArr[DragDirection.DIRECTION_HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.ecomdraglist.ECLynxDragListView$DragHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DragDirection.DIRECTION_VERTICAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.xe.ecomdraglist.ECLynxDragListView$DragHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
