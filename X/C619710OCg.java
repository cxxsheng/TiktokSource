package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;

/* renamed from: X.0OCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619710OCg {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Context context) {
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }
}
