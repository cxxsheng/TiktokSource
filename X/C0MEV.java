package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;

/* renamed from: X.0MEV, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MEV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2Scene.values().length];
        try {
            iArr[C2Scene.HOMEPAGE_SQUARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.AutoRefreshComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2Scene.HOMEPAGE_HANGOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.new8.com3.AutoRefreshComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
