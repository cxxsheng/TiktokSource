package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;

/* renamed from: X.0ztg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1917810ztg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IProfileSubTabVisibleListener.VisibleChangeType.values().length];
        try {
            iArr[IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.DitoCollectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileSubTabVisibleListener.VisibleChangeType.PARENT_TAB_SWITCH_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.col.DitoCollectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IProfileSubTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.col.DitoCollectFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
