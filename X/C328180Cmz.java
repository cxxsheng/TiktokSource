package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuSpecInfo;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328180Cmz {
    public static final String LIZJ(CommonMeta commonMeta) {
        JSONObject jSONObjectLJIJI;
        Intrinsics.checkNotNullParameter(commonMeta, "<this>");
        String entranceInfo = commonMeta.getEntranceInfo();
        if (entranceInfo != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            return jSONObjectLJIJI.optString("log_extra");
        }
        return null;
    }

    public static final String LIZIZ(CommonMeta commonMeta) {
        JSONObject jSONObjectLJIJI;
        String creativeId;
        Intrinsics.checkNotNullParameter(commonMeta, "<this>");
        ECAdLogExtra adLogExtra = commonMeta.getAdLogExtra();
        if (adLogExtra == null || (creativeId = adLogExtra.getCreativeId()) == null) {
            String entranceInfo = commonMeta.getEntranceInfo();
            if (entranceInfo != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                return jSONObjectLJIJI.optString("creative_id");
            }
            return null;
        }
        return creativeId;
    }

    public static final JSONObject LIZLLL(CommonMeta commonMeta) {
        Intrinsics.checkNotNullParameter(commonMeta, "<this>");
        JsonObject pdpLynxData = commonMeta.getPdpLynxData();
        if (pdpLynxData != null) {
            try {
                return FastJSONObject.LIZIZ(pdpLynxData);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.dt.met3.com166", "gpdplyd", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return null;
            }
        }
        return null;
    }

    public static final float LJFF(CommonMeta commonMeta) {
        Intrinsics.checkNotNullParameter(commonMeta, "<this>");
        if (commonMeta.getEnlargeStandardSize() != null && !Intrinsics.areEqual(commonMeta.getEnlargeStandardSize(), 0.0f)) {
            return commonMeta.getEnlargeStandardSize().floatValue();
        }
        return 375.0f;
    }

    public static final Map<String, Object> LIZ(CommonMeta commonMeta) {
        String strOptString;
        Intrinsics.checkNotNullParameter(commonMeta, "<this>");
        try {
            Pair[] pairArr = new Pair[6];
            String sourcePage = commonMeta.getSourcePage();
            String str = "";
            if (sourcePage == null) {
                sourcePage = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", sourcePage);
            String productId = commonMeta.getProductId();
            if (productId == null) {
                productId = "";
            }
            pairArr[1] = TuplesKt.to("product_id", productId);
            String shopId = commonMeta.getShopId();
            if (shopId == null) {
                shopId = "";
            }
            pairArr[2] = TuplesKt.to("shop_id", shopId);
            String liveRoomId = commonMeta.getLiveRoomId();
            if (liveRoomId == null) {
                liveRoomId = "";
            }
            pairArr[3] = TuplesKt.to("room_id", liveRoomId);
            String searchId = commonMeta.getSearchId();
            if (searchId == null) {
                searchId = "";
            }
            pairArr[4] = TuplesKt.to("search_id", searchId);
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(commonMeta.getEntranceInfo());
            if (jSONObjectLJIJI != null) {
                strOptString = jSONObjectLJIJI.optString("query_id");
            } else {
                strOptString = null;
            }
            if (strOptString != null) {
                str = strOptString;
            }
            pairArr[5] = TuplesKt.to("search_keyword", str);
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.dt.met3.com166", "gadlexd", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return new LinkedHashMap();
        }
    }

    public static final String LJ(CommonMeta commonMeta, String[] strArr) {
        SkuSpecInfo skuSpecInfo;
        List<String> specIds;
        Object orNull;
        Intrinsics.checkNotNullParameter(commonMeta, "<this>");
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                String str = strArr[i];
                int i3 = i2 + 1;
                List<SkuSpecInfo> skuSpecInfo2 = commonMeta.getSkuSpecInfo();
                if (skuSpecInfo2 != null && (skuSpecInfo = (SkuSpecInfo) CollectionsKt___CollectionsKt.getOrNull(skuSpecInfo2, i2)) != null && (specIds = skuSpecInfo.getSpecIds()) != null) {
                    Integer numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends String>) specIds, str));
                    if (numValueOf.intValue() != -1) {
                        int iIntValue = numValueOf.intValue();
                        List<String> specNames = skuSpecInfo.getSpecNames();
                        if (specNames == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(specNames, iIntValue)) == null) {
                            orNull = "";
                        }
                        arrayList.add(orNull);
                    }
                }
                i++;
                i2 = i3;
            }
        }
        if (arrayList.size() > 0) {
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "，", null, null, 0, null, null, 62, null);
        }
        List<SkuSpecInfo> skuSpecInfo3 = commonMeta.getSkuSpecInfo();
        if (skuSpecInfo3 != null) {
            Iterator<T> it = skuSpecInfo3.iterator();
            while (it.hasNext()) {
                String specDefault = ((SkuSpecInfo) it.next()).getSpecDefault();
                if (specDefault != null) {
                    arrayList.add(specDefault);
                }
            }
        }
        if (!(!arrayList.isEmpty())) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "，", null, null, 0, null, null, 62, null);
    }
}
