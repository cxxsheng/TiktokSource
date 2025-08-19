package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;

/* renamed from: X.0mSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401500mSv {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(FragmentActivity fragmentActivity) {
        int i;
        if (C1401510mSw.LIZ()) {
            i = 80;
        } else {
            i = 72;
        }
        return DimensUtilKt.LIZIZ(Integer.valueOf(i + 64)) + LIZIZ(fragmentActivity);
    }

    public static int LIZIZ(FragmentActivity fragmentActivity) {
        boolean z;
        if (fragmentActivity != null) {
            z = !DeviceUtils.hasNavBar(fragmentActivity);
        } else {
            z = false;
        }
        boolean zLIZ = C1401510mSw.LIZ();
        if (z) {
            if (zLIZ) {
                return DimensUtilKt.LIZIZ(28);
            }
            return DimensUtilKt.LIZIZ(20);
        }
        if (zLIZ) {
            return DimensUtilKt.LIZIZ(16);
        }
        return DimensUtilKt.LIZIZ(8);
    }
}
