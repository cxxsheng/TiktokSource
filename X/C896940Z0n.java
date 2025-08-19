package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Z0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C896940Z0n {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CacheType.values().length];
        try {
            iArr[CacheType.PRE_RENDER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.we.SearchWebViewContainer$load$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
