package X;

import com.ss.android.ugc.aweme.services.MainServiceImpl;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522260KTl {
    public static void LIZ(int i, String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).notifyRnAndH5(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("data", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("poi_id", poiId), TuplesKt.to("status", Integer.valueOf(i))))), TuplesKt.to("eventName", "collect_poi"))));
    }
}
