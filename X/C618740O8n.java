package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.0O8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C618740O8n {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshState.values().length];
        try {
            iArr[RefreshState.None.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.poc.PocketRefreshHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshState.PullDownToRefresh.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.de.poc.PocketRefreshHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshState.Refreshing.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.de.poc.PocketRefreshHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
