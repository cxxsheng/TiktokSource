package X;

import android.content.Context;
import android.content.res.Configuration;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;

/* renamed from: X.05bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1425105bC {
    public static final int LIZ(int i, int i2, Context context) {
        int i3;
        if (i2 == 2) {
            i3 = 32;
        } else {
            i3 = 16;
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = i3 | (configuration.uiMode & (-49));
        return ResourcesCompat.getColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration).getResources(), i, null);
    }
}
