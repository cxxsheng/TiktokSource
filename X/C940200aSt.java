package X;

import android.content.Intent;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0aSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940200aSt {
    public static String LIZ = "91101698";
    public static boolean LIZIZ;

    @JvmStatic
    public static final void LIZ(Intent intent) {
        if (LIZIZ) {
            RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent(LIZ, intent);
            LIZIZ = false;
            LIZ = "";
        }
    }
}
