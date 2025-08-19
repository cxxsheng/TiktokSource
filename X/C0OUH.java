package X;

import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import java.util.ArrayList;

/* renamed from: X.0OUH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUH {
    public static boolean LIZ(Integer num, boolean z) {
        int iIntValue;
        ArrayList<String> ecom_live_block_explain_bar_by_instant_type = ECLiveABUtils.INSTANCE.getECOM_LIVE_BLOCK_EXPLAIN_BAR_BY_INSTANT_TYPE();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (ecom_live_block_explain_bar_by_instant_type.contains(String.valueOf(iIntValue)) || !z) {
            return false;
        }
        return true;
    }
}
