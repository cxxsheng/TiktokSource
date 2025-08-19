package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892390Yss {
    public static final C892390Yss LIZ = new C892390Yss();

    public static void LIZ(BaseAdapter baseAdapter, C892400Yst event) {
        List data;
        Object obj;
        Map map;
        String rawData;
        String waterfallLayoutRawData;
        String originSingleRawData;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        SearchCommodityDynamicPatch searchCommodityDynamicPatchClone;
        SearchCommodityDynamicPatch dynamicPatch;
        SearchCommodityDynamicPatch dynamicPatch2;
        SearchCommodityDynamicPatch dynamicPatch3;
        Object obj2;
        Object objOpt;
        Object objOpt2;
        Object objOpt3;
        Intrinsics.checkNotNullParameter(event, "event");
        List<String> list = event.LIZ;
        Map<String, Object> map2 = event.LIZIZ;
        if (list != null && !list.isEmpty() && baseAdapter != null && (data = baseAdapter.getData()) != null) {
            int i = 0;
            for (Object obj3 : data) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj3;
                if (map2 != null) {
                    obj = map2.get(String.valueOf(searchAggregateCommodity.getDocId()));
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                SearchCommodityDynamicPatch dynamicPatch4 = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch4 != null) {
                    rawData = dynamicPatch4.getRawData();
                } else {
                    rawData = null;
                }
                SearchCommodityDynamicPatch dynamicPatch5 = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch5 != null) {
                    waterfallLayoutRawData = dynamicPatch5.getWaterfallLayoutRawData();
                } else {
                    waterfallLayoutRawData = null;
                }
                SearchCommodityDynamicPatch dynamicPatch6 = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch6 != null) {
                    originSingleRawData = dynamicPatch6.getOriginSingleRawData();
                } else {
                    originSingleRawData = null;
                }
                if (rawData != null) {
                    try {
                        jSONObject = new JSONObject(rawData);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.lis.ut.ECSearchListUpdateEventHandler", "handleListUpdateEvent", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    jSONObject = null;
                }
                if (waterfallLayoutRawData != null) {
                    jSONObject2 = new JSONObject(waterfallLayoutRawData);
                } else {
                    jSONObject2 = null;
                }
                if (originSingleRawData == null) {
                    jSONObject3 = null;
                } else {
                    jSONObject3 = new JSONObject(originSingleRawData);
                }
                boolean z = false;
                for (String str : list) {
                    if (map != null) {
                        obj2 = map.get(str);
                    } else {
                        obj2 = null;
                    }
                    if (jSONObject == null) {
                        objOpt = null;
                    } else {
                        objOpt = jSONObject.opt(str);
                    }
                    if (!Intrinsics.areEqual(obj2, objOpt)) {
                        if (jSONObject != null) {
                            jSONObject.put(str, obj2);
                        }
                        z = true;
                    }
                    if (jSONObject2 == null) {
                        objOpt2 = null;
                    } else {
                        objOpt2 = jSONObject2.opt(str);
                    }
                    if (!Intrinsics.areEqual(obj2, objOpt2)) {
                        if (jSONObject2 != null) {
                            jSONObject2.put(str, obj2);
                        }
                        z = true;
                    }
                    if (jSONObject3 == null) {
                        objOpt3 = null;
                    } else {
                        objOpt3 = jSONObject3.opt(str);
                    }
                    if (!Intrinsics.areEqual(obj2, objOpt3)) {
                        if (jSONObject3 != null) {
                            jSONObject3.put(str, obj2);
                        }
                        z = true;
                    }
                }
                if (z) {
                    SearchCommodityDynamicPatch dynamicPatch7 = searchAggregateCommodity.getDynamicPatch();
                    if (dynamicPatch7 != null) {
                        searchCommodityDynamicPatchClone = dynamicPatch7.clone();
                    } else {
                        searchCommodityDynamicPatchClone = null;
                    }
                    searchAggregateCommodity.setDynamicPatch(searchCommodityDynamicPatchClone);
                    if (jSONObject != null && (dynamicPatch3 = searchAggregateCommodity.getDynamicPatch()) != null) {
                        dynamicPatch3.setRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    if (jSONObject2 != null && (dynamicPatch2 = searchAggregateCommodity.getDynamicPatch()) != null) {
                        dynamicPatch2.setWaterfallLayoutRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                    if (jSONObject3 != null && (dynamicPatch = searchAggregateCommodity.getDynamicPatch()) != null) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        dynamicPatch.updateOriginSingleRawData(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    baseAdapter.notifyItemChanged(i);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                i = i2;
            }
        }
    }
}
