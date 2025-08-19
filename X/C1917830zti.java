package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.collect.mob.VisibilityMonitor;

/* renamed from: X.0zti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1917830zti {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VisibilityMonitor.VisibilityStatus.values().length];
        try {
            iArr[VisibilityMonitor.VisibilityStatus.VISIBLE_FULLY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.mob.VisibilityMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
