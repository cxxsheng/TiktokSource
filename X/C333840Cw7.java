package X;

import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0Cw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333840Cw7 {
    public static final C333840Cw7 LIZ = new C333840Cw7();
    public static int LIZIZ = BusinessSample.getIESEC_DETAIL_HEAD_SEARCH_PLAN();

    public static boolean LIZ() {
        if (ECAppInfoService.INSTANCE.isSaas()) {
            LIZIZ = 2;
        }
        if (LIZIZ == 2) {
            C335180CyH.LIZ.getClass();
            if (!C335180CyH.LIZIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
