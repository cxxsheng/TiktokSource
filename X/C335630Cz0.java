package X;

import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0Cz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335630Cz0 {
    public static final boolean LIZ;

    static {
        boolean zLJJIIZ;
        if (ECAppInfoService.INSTANCE.isAweme()) {
            zLJJIIZ = BusinessSample.LJJIIJ();
        } else {
            zLJJIIZ = ECExperiments.LJJIIZ();
        }
        LIZ = zLJJIIZ;
    }
}
