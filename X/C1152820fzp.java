package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;

/* renamed from: X.0fzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1152820fzp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlatformType.values().length];
        try {
            iArr[PlatformType.LYNX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.con.CJMethodFinder$loadMethod$1$1$realHandle$1$onStart$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
