package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;

@ABKey("ecom_homepage_active_gecko")
/* renamed from: X.00ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C198400ip {
    public static final int LIZ;

    static {
        new C198400ip();
        int intValue = 1;
        if (!NewUserFirstLaunchOptAB.LIZIZ()) {
            intValue = ABManager.getInstance().getIntValue(true, "ecom_homepage_active_gecko", 31744, 0);
        }
        LIZ = intValue;
    }
}
