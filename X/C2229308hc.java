package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2229308hc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NearbyPageType pageType, boolean z, Boolean bool, Boolean bool2, long j) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Pair[] pairArr = new Pair[2];
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("type", obj);
        pairArr[1] = TuplesKt.to("duration", String.valueOf(j));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (bool != null) {
            if (!bool.booleanValue()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            mapHashMapOf.put("diamond_req_result", obj2);
        }
        if (bool2 != null) {
            bool2.booleanValue();
            if (bool2.booleanValue()) {
                str = ProfileManager.VERSION;
            }
            mapHashMapOf.put("feed_req_result", str);
        }
        mapHashMapOf.put("page_type", C979750bUg.LIZLLL(pageType));
        C1002310c54.LIZJ("nearby_dual_page_show_monitor", mapHashMapOf);
    }
}
