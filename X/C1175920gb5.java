package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.tabguide.IndicatorSetColorFrom;

/* renamed from: X.0gb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1175920gb5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IndicatorSetColorFrom.values().length];
        try {
            iArr[IndicatorSetColorFrom.AMBIENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.TabSelectedIndicatorViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IndicatorSetColorFrom.IMAGE_GUIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.tab6.TabSelectedIndicatorViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
