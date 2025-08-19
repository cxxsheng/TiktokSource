package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWEPhotoSlidesParamsOpt")
/* renamed from: X.1Ewj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301901Ewj {
    public static final C2301891Ewi LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        C2301891Ewi c2301891Ewi = new C2301891Ewi(false, false, 300.0f, -1, -1, -1, 0.4f, 0.6f);
        C2301891Ewi c2301891Ewi2 = (C2301891Ewi) ABManager.getInstance().getValueSafely(true, "AWEPhotoSlidesParamsOpt", 31744, C2301891Ewi.class, c2301891Ewi);
        if (c2301891Ewi2 != null) {
            c2301891Ewi = c2301891Ewi2;
        }
        LIZ = c2301891Ewi;
        LIZIZ = c2301891Ewi.LIZ();
        LIZJ = c2301891Ewi.LIZIZ();
    }
}
