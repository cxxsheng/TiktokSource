package X;

import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1Gne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347231Gne {
    public static int LIZ(boolean z) {
        if (z) {
            return R.drawable.__res_0x7f0819e6;
        }
        if (EComABUtils.isUseNewCartIconStyle()) {
            if (EComABUtils.isToolbarIconOpt()) {
                return R.drawable.__res_0x7f08439d;
            }
            return R.drawable.__res_0x7f0819e8;
        }
        return R.drawable.__res_0x7f0819e7;
    }
}
