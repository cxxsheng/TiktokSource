package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_ext_detail_adapting_extension")
/* renamed from: X.0UOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775680UOd {

    @Group(isDefault = true, value = "线上")
    public static final C775670UOc LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;

    static {
        C775670UOc c775670UOc = new C775670UOc(false, 0);
        LIZ = c775670UOc;
        try {
            C775670UOc c775670UOc2 = (C775670UOc) ABManager.getInstance().getValueSafely(true, "im_ext_detail_adapting_extension", 31744, C775670UOc.class, c775670UOc);
            if (c775670UOc2 != null) {
                c775670UOc = c775670UOc2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.exp1.IMExtDtailAdaptingExtension", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c775670UOc = LIZ;
        }
        LIZIZ = c775670UOc.LIZJ();
        LIZJ = c775670UOc.LIZIZ();
    }
}
