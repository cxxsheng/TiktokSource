package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("ec_video_to_mall_nmin_config")
/* renamed from: X.0Fp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405920Fp5 {

    @Group(isDefault = true, value = "非电商视频左滑有承接默认组")
    public static final C1026580ciD LIZ;
    public static final C1026580ciD LIZIZ;

    static {
        C1026580ciD c1026580ciD = new C1026580ciD(null, null, null, null, null, null, null, null, null);
        LIZ = c1026580ciD;
        try {
            C1026580ciD c1026580ciD2 = (C1026580ciD) ABManager.getInstance().getValueSafely(true, "ec_video_to_mall_nmin_config", 31744, C1026580ciD.class, c1026580ciD);
            if (c1026580ciD2 != null) {
                c1026580ciD = c1026580ciD2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ECVideoToMallNMinConfig", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1026580ciD = LIZ;
        }
        LIZIZ = c1026580ciD;
    }
}
