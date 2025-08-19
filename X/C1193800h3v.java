package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0h3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193800h3v {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ECSearchCommodityResponse result, PhotoEnterModel photoEnterModel, String pageBtm, String str, String str2) {
        PageData pageDataLJJLIIIJLLLLLLLZ;
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        List<SearchAggregateCommodity> items;
        JsonObject jsonObject;
        String enterFrom;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        if (C1193820h3x.LIZ() && (pageDataLJJLIIIJLLLLLLLZ = result.LJJLIIIJLLLLLLLZ()) != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
            for (FeedSection feedSection : feedSections) {
                if (feedSection != null && (items = feedSection.getItems()) != null) {
                    for (SearchAggregateCommodity searchAggregateCommodity : items) {
                        Map<String, Object> logInfo = searchAggregateCommodity.getLogInfo();
                        if (logInfo == null) {
                            logInfo = new HashMap<>();
                        }
                        Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(logInfo);
                        searchAggregateCommodity.setLogInfo(mutableMap);
                        if (photoEnterModel != null && (enterFrom = photoEnterModel.getEnterFrom()) != null) {
                            mutableMap.put("enter_from", enterFrom);
                        }
                        if (str != null) {
                            mutableMap.put("search_id", str);
                        }
                        if (result.getLogPb() != null) {
                            try {
                                jsonObject = (JsonObject) JsonParseUtils.LIZJ(JsonParseUtils.LIZLLL(result.getLogPb()), JsonObject.class);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.lyn47", "bulycarld", "java/lang/Exception", ProfileManager.VERSION);
                                jsonObject = new JsonObject();
                            }
                            mutableMap.put("log_pb", jsonObject);
                        }
                        JsonObject jsonObject2 = new JsonObject();
                        if (photoEnterModel != null) {
                            String groupId = photoEnterModel.getGroupId();
                            if (groupId != null) {
                                jsonObject2.addProperty("group_id", groupId);
                            }
                            String productId = photoEnterModel.getProductId();
                            if (productId != null) {
                                jsonObject2.addProperty("current_product_id", productId);
                            }
                        }
                        if (str2 != null) {
                            jsonObject2.addProperty("search_coord", str2);
                        }
                        if (!StringsKt__StringsKt.isBlank(pageBtm)) {
                            jsonObject2.addProperty("page_btm", pageBtm);
                        }
                        mutableMap.put("photo_search_data", jsonObject2);
                    }
                }
            }
        }
    }

    public static void LIZIZ(C1197550h9y result, PhotoEnterModel photoEnterModel, String pageBtm, String str, String str2) {
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        JsonObject jsonObject;
        String enterFrom;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        if (C1193820h3x.LIZ() && (businessData = result.getBusinessData()) != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                BusinessDataItem next = it.next();
                JsonObject log = next.getLog();
                if (log == null) {
                    log = new JsonObject();
                }
                next.setLog(log);
                if (photoEnterModel != null && (enterFrom = photoEnterModel.getEnterFrom()) != null) {
                    log.addProperty("enter_from", enterFrom);
                }
                if (str != null) {
                    log.addProperty("search_id", str);
                }
                if (result.getLogPb() != null) {
                    try {
                        jsonObject = (JsonObject) JsonParseUtils.LIZJ(JsonParseUtils.LIZLLL(result.getLogPb()), JsonObject.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.lyn47", "bulycarld", "java/lang/Exception", ProfileManager.VERSION);
                        jsonObject = new JsonObject();
                    }
                    log.add("log_pb", jsonObject);
                }
                JsonObject jsonObject2 = new JsonObject();
                if (photoEnterModel != null) {
                    String groupId = photoEnterModel.getGroupId();
                    if (groupId != null) {
                        jsonObject2.addProperty("group_id", groupId);
                    }
                    String productId = photoEnterModel.getProductId();
                    if (productId != null) {
                        jsonObject2.addProperty("current_product_id", productId);
                    }
                }
                if (str2 != null) {
                    jsonObject2.addProperty("search_coord", str2);
                }
                if (!StringsKt__StringsKt.isBlank(pageBtm)) {
                    jsonObject2.addProperty("page_btm", pageBtm);
                }
                log.add("photo_search_data", jsonObject2);
            }
        }
    }
}
