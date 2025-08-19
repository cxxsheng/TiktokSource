package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("miniapp_cloud_preload")
/* renamed from: X.0IS1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS1 {

    @Group(isDefault = true, value = "最近7天使用")
    public static final C0IS2 LIZ;
    public static final C0IS2 LIZIZ;

    static {
        C0IS2 c0is2 = new C0IS2(false, 7, 0L);
        LIZ = c0is2;
        try {
            C0IS2 c0is22 = (C0IS2) ABManager.getInstance().getValueSafely(true, "miniapp_cloud_preload", 31744, C0IS2.class, c0is2);
            if (c0is22 != null) {
                c0is2 = c0is22;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.MiniAppCloudPreloadAB", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c0is2 = LIZ;
        }
        LIZIZ = c0is2;
    }
}
