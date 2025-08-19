package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;

/* renamed from: X.0ZQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903660ZQj {
    public static int LIZ;

    public static int LIZ(Context context) throws Resources.NotFoundException {
        if (context == null) {
            return 0;
        }
        int i = LIZ;
        if (i != 0) {
            return i;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
        LIZ = dimensionPixelSize;
        return dimensionPixelSize;
    }
}
