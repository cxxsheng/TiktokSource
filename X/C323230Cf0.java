package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Cf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323230Cf0 {
    public static int LIZ() {
        if (LIZIZ()) {
            return R.layout.__res_0x7f0d0cda;
        }
        return R.layout.__res_0x7f0d0cd9;
    }

    public static boolean LIZIZ() {
        if (C323210Cey.r == 0) {
            C323210Cey.r = ECSettingKeys.getIS_EC_PERF_OPT_ANCHOR_BLUR_CLOSE();
        }
        if (C323210Cey.r == 1) {
            return true;
        }
        return false;
    }
}
