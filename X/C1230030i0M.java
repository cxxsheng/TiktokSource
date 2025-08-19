package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;

/* renamed from: X.0i0M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1230030i0M {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2CardMonitorAction.values().length];
        try {
            iArr[C2CardMonitorAction.COVER_LOAD_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.com3.UpdateCacheComponent$observeFirstPagePicLoaded$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
