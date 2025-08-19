package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.1156, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1156 {
    public static String LIZ;

    public static void LIZIZ() {
        if (C221100mU.LIZ > 0) {
            String str = LIZ;
            if (str != null) {
                RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(str);
            }
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("137335042", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
            LIZ = "137335042";
        }
    }

    public static void LIZ(int i) {
        if (C221100mU.LIZ > 0 && ArraysKt___ArraysKt.contains(new int[]{ProfileCardEntryServiceManger.CardType.MUSIC_COLLECTION.getType(), 53}, i)) {
            String str = LIZ;
            if (str != null) {
                RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(str);
            }
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("36112130", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
            LIZ = "36112130";
        }
    }
}
