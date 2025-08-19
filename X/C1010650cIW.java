package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyPoiInfoStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010650cIW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(FeedShopCardStruct feedShopCardStruct, long j, int i) {
        if (feedShopCardStruct != null) {
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(j));
            LIZ(map, feedShopCardStruct, i);
            C1002310c54.LIZJ("life_offline_module_duration", map);
        }
    }

    public static void LIZLLL(FeedShopCardStruct feedShopCardStruct, String str, int i) {
        if (feedShopCardStruct != null) {
            HashMap map = new HashMap();
            map.put("action_type", str);
            LIZ(map, feedShopCardStruct, i);
            C1002310c54.LIZJ("life_offline_feedback_click", map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.HashMap r11, com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct r12, int r13) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1010650cIW.LIZ(java.util.HashMap, com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct, int):void");
    }

    public static void LIZJ(String clickArea, FeedShopCardStruct feedShopCardStruct, NearbyPoiInfoStruct nearbyPoiInfoStruct, int i) {
        String code;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if (feedShopCardStruct != null) {
            HashMap map = new HashMap();
            map.put("action_type", clickArea);
            if (Intrinsics.areEqual("click_rec_poi", clickArea) && nearbyPoiInfoStruct != null) {
                map.put("card_poi_id", nearbyPoiInfoStruct.getNearbyPoiId());
                PoiBackendType backendType = nearbyPoiInfoStruct.getBackendType();
                String str = null;
                if (backendType != null) {
                    code = backendType.getCode();
                } else {
                    code = null;
                }
                map.put("card_poi_backend_type", code);
                PoiAddress addressInfo = nearbyPoiInfoStruct.getAddressInfo();
                if (addressInfo != null) {
                    str = addressInfo.cityCode;
                }
                map.put("card_poi_device_samecity", C547560LSt.LIZ(Boolean.valueOf(C1010130cHg.LIZ(str))));
                if (nearbyPoiInfoStruct.getDistance() != null) {
                    try {
                        String distance = nearbyPoiInfoStruct.getDistance();
                        if (distance == null) {
                            distance = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        map.put("card_poi_device_distance_m", String.valueOf((int) Double.parseDouble(distance)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.fee84", "mcl", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parse card poi distance error: ");
                        sb.append(e.getMessage());
                        CrashlyticsWrapper.log("FeedShopCardMobHelper", StringBuilderCache.release(sb));
                    }
                }
            }
            LIZ(map, feedShopCardStruct, i);
            C1002310c54.LIZJ("life_offline_module_click", map);
        }
    }
}
