package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0GCK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCK {
    public static final Map<NearbyPageType, String> LIZ;

    static {
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        NearbyPageType nearbyPageType3 = NearbyPageType.TAB_GROUP_BUY;
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("homepage_fresh", nearbyPageType), TuplesKt.to("life_dual_idpt", nearbyPageType2), TuplesKt.to("homepage_life", nearbyPageType3));
        LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(nearbyPageType, "homepage_fresh"), TuplesKt.to(nearbyPageType3, "homepage_life"), TuplesKt.to(nearbyPageType2, "life_dual_idpt"));
    }
}
