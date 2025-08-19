package X;

import android.app.Application;
import android.content.res.Resources;
import com.GlobalProxyLancet;

/* renamed from: X.0QKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672860QKr {
    public static Resources LIZ;

    public static Resources LIZ() {
        Resources resources = LIZ;
        if (resources != null) {
            return resources;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ != null) {
            LIZ = applicationLIZ.getResources();
        }
        Resources resources2 = LIZ;
        if (resources2 == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        }
        return resources2;
    }
}
