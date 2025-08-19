package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.layout.LayoutStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21039817Ez {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayoutStrategy.values().length];
        try {
            iArr[LayoutStrategy.MATCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.lay.LayoutDispatch$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayoutStrategy.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.lay.LayoutDispatch$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
