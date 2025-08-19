package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;

/* renamed from: X.0XGA, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XGA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILiteComponentLifeCycle.ModuleVisibleChangeType.values().length];
        try {
            iArr[ILiteComponentLifeCycle.ModuleVisibleChangeType.Show.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.otherbusiness.ms.SideBarNotificationCellComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILiteComponentLifeCycle.ModuleVisibleChangeType.Hide.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.si.com3.otherbusiness.ms.SideBarNotificationCellComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILiteComponentLifeCycle.ModuleVisibleChangeType.REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.si.com3.otherbusiness.ms.SideBarNotificationCellComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
