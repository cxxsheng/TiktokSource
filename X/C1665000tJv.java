package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.horizon.experiment.ExpData;

@ABKey("horizon_refactor_keys")
/* renamed from: X.0tJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665000tJv {
    public static final ExpData LIZ;

    static {
        ExpData expData = new ExpData(false, false);
        new ExpData(true, true);
        ExpData expData2 = (ExpData) ABManager.getInstance().getValueSafely(true, "horizon_refactor_keys", 31744, ExpData.class, expData);
        if (expData2 != null) {
            expData = expData2;
        }
        LIZ = expData;
    }
}
