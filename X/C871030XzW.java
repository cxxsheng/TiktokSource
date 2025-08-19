package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig;

/* renamed from: X.0XzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C871030XzW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchFlexLayoutConfig.Style.values().length];
        try {
            iArr[SearchFlexLayoutConfig.Style.GRIDS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFlexLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchFlexLayoutConfig.Style.SPLICING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.w.SearchFlexLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
