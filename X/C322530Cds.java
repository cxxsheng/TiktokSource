package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0Cds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322530Cds {
    public static final int LIZ;

    static {
        ECAppInfoService.INSTANCE.isDebug();
        LIZ = ECSettingKeys.getEC_PDP_FLOAT_VIDEO_OPT();
    }

    public static boolean LIZ() {
        int i = LIZ;
        if (i == 1 || i == 4) {
            return true;
        }
        return false;
    }
}
