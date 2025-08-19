package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;

/* renamed from: X.0c2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000550c2E {
    public static boolean LIZ;

    public static void LIZ(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("enter_from", "homepage_fresh");
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        if (cityBeanLIZ != null) {
            eventMapBuilder.appendParam("city_name", cityBeanLIZ.getName());
            eventMapBuilder.appendParam("city_code", cityBeanLIZ.getCode());
        }
    }
}
