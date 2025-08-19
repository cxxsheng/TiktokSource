package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("ec_guide_predict_product_config")
/* renamed from: X.0Fp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405910Fp4 {

    @Group(isDefault = true, value = "非电商视频左滑有承接默认组")
    public static final C1026590ciE LIZ;
    public static final C1026590ciE LIZIZ;

    static {
        C1026590ciE c1026590ciE = new C1026590ciE(null, null, null, null, null, null, null, null, null, null, null);
        LIZ = c1026590ciE;
        try {
            C1026590ciE c1026590ciE2 = (C1026590ciE) ABManager.getInstance().getValueSafely(true, "ec_guide_predict_product_config", 31744, C1026590ciE.class, c1026590ciE);
            if (c1026590ciE2 != null) {
                c1026590ciE = c1026590ciE2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ECGuidePredictProductConfig", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1026590ciE = LIZ;
        }
        LIZIZ = c1026590ciE;
    }
}
