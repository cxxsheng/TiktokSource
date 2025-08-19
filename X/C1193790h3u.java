package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BasicInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SectionConfig;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0h3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193790h3u {
    public InterfaceC1193810h3w LIZ;
    public String LIZIZ;
    public List<SearchAggregateCommodity> LIZJ;
    public SectionConfig LIZLLL;
    public SearchAggregateCommodity LJ;
    public ResultSectionConfig LJFF;
    public boolean LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public List<SearchAggregateCommodity> LJIIJJI;
    public boolean LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0h3t] */
    public final void LIZIZ() {
        LoadMoreConfig loadMoreConfig;
        InterfaceC1193810h3w interfaceC1193810h3w;
        Integer numValueOf;
        LoadMoreConfig loadMoreConfig2;
        LoadMoreConfig loadMoreConfig3;
        SectionConfig sectionConfig = this.LIZLLL;
        if (sectionConfig != null && (loadMoreConfig = sectionConfig.getLoadMoreConfig()) != null && loadMoreConfig.getHasMore() && (interfaceC1193810h3w = this.LIZ) != 0) {
            ResultSectionConfig resultSectionConfig = this.LJFF;
            SectionConfig sectionConfig2 = this.LIZLLL;
            Integer numValueOf2 = null;
            if (sectionConfig2 != null && (loadMoreConfig3 = sectionConfig2.getLoadMoreConfig()) != null) {
                numValueOf = Integer.valueOf(loadMoreConfig3.getCursor());
            } else {
                numValueOf = null;
            }
            SectionConfig sectionConfig3 = this.LIZLLL;
            if (sectionConfig3 != null && (loadMoreConfig2 = sectionConfig3.getLoadMoreConfig()) != null) {
                numValueOf2 = Integer.valueOf(loadMoreConfig2.getShownCount());
            }
            interfaceC1193810h3w.lC0(resultSectionConfig, numValueOf, numValueOf2, new InterfaceC1198660hBl<ECSearchCommodityResponse>() { // from class: X.0h3t
                @Override // X.InterfaceC1198660hBl
                public final void onException(Throwable th) {
                    SectionConfig sectionConfig4 = this.LIZ.LIZLLL;
                    if (sectionConfig4 != null) {
                        sectionConfig4.setLoadMoreConfig(null);
                    }
                }

                @Override // X.InterfaceC1198660hBl
                public final void onSuccess(ECSearchCommodityResponse eCSearchCommodityResponse) {
                    String ecomSearchPassThrough;
                    BasicInfo basicInfo;
                    LoadMoreConfig loadMoreConfig4;
                    ECSearchCommodityResponse result = eCSearchCommodityResponse;
                    Intrinsics.checkNotNullParameter(result, "result");
                    C1193790h3u c1193790h3u = this.LIZ;
                    BizData bizDataLJJLIIIJLJLI = result.LJJLIIIJLJLI();
                    String ecomSearchAllPassThrough = null;
                    if (bizDataLJJLIIIJLJLI != null && (loadMoreConfig4 = bizDataLJJLIIIJLJLI.getLoadMoreConfig()) != null) {
                        ecomSearchPassThrough = loadMoreConfig4.getEcomSearchPassThrough();
                    } else {
                        ecomSearchPassThrough = null;
                    }
                    c1193790h3u.LJIIIZ = ecomSearchPassThrough;
                    C1193790h3u c1193790h3u2 = this.LIZ;
                    BizData bizDataLJJLIIIJLJLI2 = result.LJJLIIIJLJLI();
                    if (bizDataLJJLIIIJLJLI2 != null && (basicInfo = bizDataLJJLIIIJLJLI2.getBasicInfo()) != null) {
                        ecomSearchAllPassThrough = basicInfo.getEcomSearchAllPassThrough();
                    }
                    c1193790h3u2.LJIIJ = ecomSearchAllPassThrough;
                }

                /* JADX WARN: Removed duplicated region for block: B:145:0x0205  */
                /* JADX WARN: Removed duplicated region for block: B:146:0x020b  */
                @Override // X.InterfaceC1198660hBl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onComplete(com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse r18) {
                    /*
                        Method dump skipped, instructions count: 553
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1193780h3t.onComplete(java.lang.Object):void");
                }
            }, MapsKt__MapsKt.mapOf(TuplesKt.to("ecomSearchPassThrough", this.LJIIIZ), TuplesKt.to("ecomSearchAllPassThrough", this.LJIIJ)));
        }
    }

    public final void LIZJ(int i, String str, String str2, List list) {
        LogPbBean logPb;
        String channel;
        String searchEntrance;
        PhotoEnterModel photoEnterModelBD0;
        String btm;
        String strDK;
        String textType;
        JsonObject jsonObject;
        String enterFrom;
        PhotoEnterModel photoEnterModelBD02;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append('_');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(str, str2)) {
            if (str == null) {
                str = "";
            }
            strRelease = str;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it.next();
                if (searchAggregateCommodity.getLogInfo() == null) {
                    searchAggregateCommodity.setLogInfo(MapsKt__MapsKt.mapOf(TuplesKt.to("product_rank", Integer.valueOf(i)), TuplesKt.to("search_id", strRelease)));
                } else {
                    Map<String, Object> logInfo = searchAggregateCommodity.getLogInfo();
                    Intrinsics.checkNotNull(logInfo, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                    Map mapAsMutableMap = TypeIntrinsics.asMutableMap(logInfo);
                    mapAsMutableMap.put("product_rank", Integer.valueOf(i));
                    mapAsMutableMap.put("search_id", strRelease);
                }
                SectionConfig sectionConfig = this.LIZLLL;
                if (sectionConfig != null) {
                    logPb = sectionConfig.getLogPb();
                } else {
                    logPb = null;
                }
                searchAggregateCommodity.setLogPbBean(logPb);
                ResultSectionConfig resultSectionConfig = this.LJFF;
                if (resultSectionConfig != null) {
                    channel = resultSectionConfig.getChannel();
                } else {
                    channel = null;
                }
                searchAggregateCommodity.setSearchChannel(channel);
                InterfaceC1193810h3w interfaceC1193810h3w = this.LIZ;
                if (interfaceC1193810h3w != null && (photoEnterModelBD02 = interfaceC1193810h3w.BD0()) != null) {
                    searchEntrance = photoEnterModelBD02.getSearchEntrance();
                } else {
                    searchEntrance = null;
                }
                searchAggregateCommodity.setSearchEntrance(searchEntrance);
                InterfaceC1193810h3w interfaceC1193810h3w2 = this.LIZ;
                if (interfaceC1193810h3w2 != null) {
                    photoEnterModelBD0 = interfaceC1193810h3w2.BD0();
                } else {
                    photoEnterModelBD0 = null;
                }
                InterfaceC1193810h3w interfaceC1193810h3w3 = this.LIZ;
                if (interfaceC1193810h3w3 == null || (btm = interfaceC1193810h3w3.getBtm()) == null) {
                    btm = "";
                }
                InterfaceC1193810h3w interfaceC1193810h3w4 = this.LIZ;
                if (interfaceC1193810h3w4 != null) {
                    strDK = interfaceC1193810h3w4.dK();
                } else {
                    strDK = null;
                }
                Integer numValueOf = Integer.valueOf(i);
                LogPbBean logPbBean = searchAggregateCommodity.getLogPbBean();
                if (C1193820h3x.LIZ()) {
                    Map<String, Object> logInfo2 = searchAggregateCommodity.getLogInfo();
                    if (logInfo2 == null) {
                        logInfo2 = new HashMap<>();
                    }
                    Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(logInfo2);
                    searchAggregateCommodity.setLogInfo(mutableMap);
                    if (photoEnterModelBD0 != null && (enterFrom = photoEnterModelBD0.getEnterFrom()) != null) {
                        mutableMap.put("enter_from", enterFrom);
                    }
                    if (strRelease != null) {
                        mutableMap.put("search_id", strRelease);
                    }
                    if (numValueOf != null) {
                        mutableMap.put("rank_new", Integer.valueOf(numValueOf.intValue()));
                    }
                    if (logPbBean != null) {
                        try {
                            jsonObject = (JsonObject) JsonParseUtils.LIZJ(JsonParseUtils.LIZLLL(logPbBean), JsonObject.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.lyn47", "buildSimilarCardLogData", "java/lang/Exception", ProfileManager.VERSION);
                            jsonObject = new JsonObject();
                        }
                        mutableMap.put("log_pb", jsonObject);
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    if (photoEnterModelBD0 != null) {
                        String groupId = photoEnterModelBD0.getGroupId();
                        if (groupId != null) {
                            jsonObject2.addProperty("group_id", groupId);
                        }
                        String productId = photoEnterModelBD0.getProductId();
                        if (productId != null) {
                            jsonObject2.addProperty("current_product_id", productId);
                        }
                    }
                    if (strDK != null) {
                        jsonObject2.addProperty("search_coord", strDK);
                    }
                    if (!StringsKt__StringsKt.isBlank(btm)) {
                        jsonObject2.addProperty("page_btm", btm);
                    }
                    mutableMap.put("photo_search_data", jsonObject2);
                }
                Integer resultType = searchAggregateCommodity.getResultType();
                if (resultType != null && resultType.intValue() == 11) {
                    CommodityText textInfo = searchAggregateCommodity.getTextInfo();
                    if (textInfo != null) {
                        textType = textInfo.getTextType();
                    } else {
                        textType = null;
                    }
                    if (Intrinsics.areEqual(textType, "load_more_button")) {
                        i--;
                    }
                }
                i++;
            }
        }
    }

    public final void LIZ(PhotoSearchModelV1 photoSearchModelV1, String str, ResultSectionConfig resultSectionConfig, List list, SectionConfig sectionConfig, boolean z, String str2, String str3, String str4) {
        this.LIZ = photoSearchModelV1;
        this.LIZIZ = str;
        this.LJFF = resultSectionConfig;
        List<SearchAggregateCommodity> list2 = this.LIZJ;
        if (list2 != null) {
            list2.clear();
        }
        this.LIZJ = list;
        this.LIZLLL = sectionConfig;
        this.LJI = z;
        this.LJII = str2;
        this.LJIIIIZZ = resultSectionConfig.getSearchId();
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIL = false;
        List<SearchAggregateCommodity> list3 = this.LJIIJJI;
        if (list3 != null) {
            ((ArrayList) list3).clear();
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((SearchAggregateCommodity) it.next()).setSectionId(this.LIZIZ);
            }
        }
        LIZJ(0, str2, this.LJIIIIZZ, list);
    }
}
