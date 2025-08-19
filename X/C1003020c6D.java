package X;

import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.0c6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003020c6D {
    public static volatile Boolean LIZ;
    public static volatile Boolean LIZIZ;

    public static boolean LIZ() {
        if (LIZ != null) {
            return LIZ.booleanValue();
        }
        if (C01VC.LIZJ()) {
            LIZ = Boolean.TRUE;
            return true;
        }
        LIZ = Boolean.valueOf(MainPageExperimentServiceImpl.LJI().LJFF());
        return LIZ.booleanValue();
    }

    public static boolean LIZIZ() {
        boolean z;
        if (LIZIZ != null) {
            return LIZIZ.booleanValue();
        }
        if (!LIZ() && !TiktokSkinHelper.isNightMode()) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = Boolean.valueOf(z);
        return z;
    }
}
