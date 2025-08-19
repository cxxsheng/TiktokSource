package X;

import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;

/* renamed from: X.0Crn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331160Crn {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final boolean LIZJ = ECSettingKeys.getPDP_ENABLE_OPT_PDP_HEAD_PIC_LOAD();
    public static final boolean LIZLLL;
    public static final boolean LJ;

    static {
        boolean z;
        boolean z2 = true;
        if (ECSettingKeys.getPDP_TOP_GUIDE_GAUSS() && C335350CyY.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        if (!C335350CyY.LIZ() || !C334320Cwt.LIZ || !z || !ECExperiments.LJFF()) {
            z2 = false;
        }
        LJ = z2;
    }
}
