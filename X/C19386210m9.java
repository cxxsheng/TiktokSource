package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;

/* renamed from: X.10m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19386210m9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreloadType.values().length];
        try {
            iArr[PreloadType.COLLECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.sma.ProfileTabDataPreloadHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadType.FAV.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab.sma.ProfileTabDataPreloadHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
