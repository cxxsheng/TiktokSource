package X;

import X.C2048107tU;
import X.C329040CoN;
import X.C329050CoO;
import X.C329060CoP;
import X.C396401Zf;
import Y.AConsumerS95S0100000_7;
import Y.AOSubscribeS760S0100000_7;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.ShopRecommendRevisionResponse;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0CoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329040CoN extends CommonActionHandler<C329050CoO> {
    public final AnchorV4VM a;

    public C329040CoN(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    public static boolean LIZIZ(C329050CoO c329050CoO) {
        Map<String, String> mapLIZLLL;
        String str;
        if (c329050CoO == null || (mapLIZLLL = c329050CoO.LIZLLL()) == null || (str = mapLIZLLL.get("required_component_list")) == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "shop_recommend_add_cart", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final void LIZ(SlcContext slcContext, ISlice iSlice, Map<String, ? extends Object> map) {
        ActionContext actionContext;
        List<Map> list;
        Object obj;
        String str;
        Map map2;
        ActionContext actionContext2;
        Object obj2 = ((HashMap) map).get("slice_group");
        if ((obj2 instanceof List) && (list = (List) obj2) != null) {
            for (Map map3 : list) {
                if (map3 != null) {
                    obj = map3.get("slice_id");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    Object obj3 = map3.get("incoming_data");
                    if ((obj3 instanceof Map) && (map2 = (Map) obj3) != null) {
                        if (slcContext != null && (actionContext2 = slcContext.getActionContext()) != null) {
                            C0CXH.LIZLLL.getClass();
                            SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ(str, null, map2);
                            ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                            ActionExtensionKt.setSlcContext(actionUIContext, slcContext);
                            actionContext2.handleAction(slcCommonActionLIZ, actionUIContext, null);
                        }
                        String sliceId = iSlice.getSliceId();
                        if (sliceId != null) {
                            this.a.P3.put(sliceId, Boolean.TRUE);
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        if (slcContext != null && (actionContext = slcContext.getActionContext()) != null) {
            C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
            String sliceId2 = iSlice.getSliceId();
            c324500Ch3.getClass();
            SlcCommonAction slcCommonActionLIZ2 = C324500Ch3.LIZ(sliceId2, null, map);
            ActionUIContext actionUIContext2 = new ActionUIContext(null, null, null, 4, null);
            ActionExtensionKt.setSlcContext(actionUIContext2, slcContext);
            actionContext.handleAction(slcCommonActionLIZ2, actionUIContext2, null);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C329050CoO> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Map map2;
        Map map3;
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        if (map != null) {
            String strLJIILL = C0DZ4.LJIILL(map.get("url_path"));
            boolean zAsBoolean = ExtensionsKt.asBoolean(map.get("use_post"));
            Object obj = map.get("params");
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                map2 = null;
            }
            boolean zAsBoolean2 = ExtensionsKt.asBoolean(map.get("use_cache"));
            Object obj2 = map.get(MiPushMessage.KEY_EXTRA);
            if (obj2 instanceof Map) {
                map3 = (Map) obj2;
            } else {
                map3 = null;
            }
            Object obj3 = map.get("cache_id");
            if (obj3 instanceof String) {
                str = (String) obj3;
            } else {
                str = null;
            }
            C329050CoO c329050CoO = new C329050CoO(strLJIILL, Boolean.valueOf(zAsBoolean), map2, map3, Boolean.valueOf(zAsBoolean2), str, Boolean.valueOf(ExtensionsKt.asBoolean(map.get("allow_duplicate"))));
            String strLJ = c329050CoO.LJ();
            if (strLJ != null && strLJ.length() != 0) {
                if (LIZIZ(c329050CoO) && map != null) {
                    this.a.y.putAll(map);
                }
                return CheckParamResult.Companion.normalResult(c329050CoO);
            }
        }
        return CheckParamResult.Companion.errorResult("url_path is nil");
    }

    /* JADX WARN: Type inference failed for: r0v47, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.util.Collection] */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C329050CoO c329050CoO, final ActionUIContext actionUIContext) {
        Object service;
        ?? r3;
        boolean z;
        String strLJ;
        final ISlice slice;
        C2048107tU actual;
        long j;
        boolean z2;
        JSONArray jSONArrayOptJSONArray;
        String strLJ2;
        SlcContext slcContext;
        SlcContext slcContext2;
        final C329050CoO c329050CoO2 = c329050CoO;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = null;
        if (actionUIContext != null && (slcContext2 = ActionExtensionKt.getSlcContext(actionUIContext)) != null) {
            service = slcContext2.getService("async_fetch_data_url_list");
        } else {
            service = null;
        }
        if (TypeIntrinsics.isMutableList(service)) {
            r3 = (List) service;
        } else {
            r3 = 0;
        }
        objectRef.element = r3;
        if (r3 != 0 && !r3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String[] strArr = new String[1];
            if (c329050CoO2 == null || (strLJ2 = c329050CoO2.LJ()) == null) {
                strLJ2 = "";
            }
            strArr[0] = strLJ2;
            objectRef.element = CollectionsKt__CollectionsKt.mutableListOf(strArr);
            if (actionUIContext != null && (slcContext = ActionExtensionKt.getSlcContext(actionUIContext)) != null) {
                slcContext.registerService("async_fetch_data_url_list", objectRef.element);
            }
        } else {
            Iterable iterable = (Iterable) objectRef.element;
            if (c329050CoO2 != null) {
                strLJ = c329050CoO2.LJ();
            } else {
                strLJ = null;
            }
            if (CollectionsKt___CollectionsKt.contains(iterable, strLJ) && (c329050CoO2 == null || Intrinsics.areEqual(c329050CoO2.LIZ(), Boolean.FALSE))) {
                return;
            }
        }
        if (c329050CoO2 != null && actionUIContext != null && (slice = ActionExtensionKt.getSlice(actionUIContext)) != null) {
            final String strLIZIZ = c329050CoO2.LIZIZ();
            if ((strLIZIZ == null || !C337620D5h.LIZJ(strLIZIZ)) && (strLIZIZ = slice.getSliceId()) == null) {
                strLIZIZ = "";
            }
            if (slice.getSliceId() != null) {
                AnchorV4DataManager.LIZ.getClass();
                C329060CoP c329060CoP = AnchorV4DataManager.LJIIIIZZ.get(AnchorV4DataManager.LJ);
                if (c329060CoP != null) {
                    actual = c329060CoP.getActual(strLIZIZ);
                } else {
                    actual = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (actual != null) {
                    j = actual.LIZIZ;
                } else {
                    j = 0;
                }
                if (jCurrentTimeMillis - j <= 120000) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Intrinsics.areEqual(c329050CoO2.LJFF(), Boolean.TRUE) && z2 && actual != null) {
                    Map<String, String> mapLIZJ = c329050CoO2.LIZJ();
                    if (mapLIZJ != null) {
                        str = mapLIZJ.get("show_banner_strategy");
                    }
                    if (Intrinsics.areEqual(str, "same_style_goods") && ((jSONArrayOptJSONArray = actual.LIZ.optJSONArray("product_list")) == null || jSONArrayOptJSONArray.length() < 3)) {
                        this.a.Kl1();
                    }
                    LIZ(ActionExtensionKt.getSlcContext(actionUIContext), slice, C396401Zf.LIZIZ(actual.LIZ));
                    TypeIntrinsics.asMutableCollection(objectRef.element).remove(c329050CoO2.LJ());
                    return;
                }
                String strLJ3 = c329050CoO2.LJ();
                if (strLJ3 != null && strLJ3.length() != 0) {
                    Observable.create(new AOSubscribeS760S0100000_7(c329050CoO2, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.slice.action.AsyncFetchDataActionHandler$onHandle$1$1$1$3$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                            String str2;
                            String string;
                            boolean zBooleanValue;
                            String string2;
                            SliceGroup sliceGroup;
                            List<ISlice> slices;
                            ISlice iSlice;
                            Map<String, Object> data;
                            Object obj;
                            Map<String, Object> feedsOtherReqParams;
                            JSONArray jSONArrayOptJSONArray2;
                            JSONObject jSONObject2 = jSONObject;
                            Map<String, String> mapLIZJ2 = c329050CoO2.LIZJ();
                            Context context = null;
                            if (mapLIZJ2 != null) {
                                str2 = mapLIZJ2.get("show_banner_strategy");
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.areEqual(str2, "same_style_goods") && ((jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("product_list")) == null || jSONArrayOptJSONArray2.length() < 3)) {
                                this.a.Kl1();
                            }
                            C329040CoN c329040CoN = this;
                            C329050CoO c329050CoO3 = c329050CoO2;
                            c329040CoN.getClass();
                            if (C329040CoN.LIZIZ(c329050CoO3)) {
                                C329040CoN c329040CoN2 = this;
                                Intrinsics.checkNotNull(jSONObject2);
                                c329040CoN2.getClass();
                                try {
                                    ShopRecommendRevisionResponse shopRecommendRevisionResponse = (ShopRecommendRevisionResponse) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), ShopRecommendRevisionResponse.class);
                                    if (shopRecommendRevisionResponse != null && (feedsOtherReqParams = shopRecommendRevisionResponse.getFeedsOtherReqParams()) != null && (!feedsOtherReqParams.isEmpty())) {
                                        Map<String, Object> map = c329040CoN2.a.y;
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
                                        Object obj2 = linkedHashMap2.get("params");
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<out kotlin.String, kotlin.Any?>");
                                        linkedHashMap.putAll((Map) obj2);
                                        linkedHashMap.putAll(shopRecommendRevisionResponse.getFeedsOtherReqParams());
                                        linkedHashMap2.put("params", linkedHashMap);
                                        c329040CoN2.a.y.putAll(linkedHashMap2);
                                    }
                                    AnchorV4VM anchorV4VM = c329040CoN2.a;
                                    Boolean hasMore = shopRecommendRevisionResponse.getHasMore();
                                    if (hasMore != null) {
                                        zBooleanValue = hasMore.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    anchorV4VM.A = zBooleanValue;
                                    if (shopRecommendRevisionResponse.getSliceGroups() != null && (!r0.isEmpty())) {
                                        ArrayList arrayList = new ArrayList();
                                        List<ISlice> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(shopRecommendRevisionResponse.getSliceGroups());
                                        if (listFilterNotNull != null) {
                                            for (ISlice iSlice2 : listFilterNotNull) {
                                                if (!(iSlice2 instanceof SliceGroup) || (sliceGroup = (SliceGroup) iSlice2) == null || (slices = sliceGroup.getSlices()) == null || (iSlice = (ISlice) CollectionsKt___CollectionsKt.getOrNull(slices, 0)) == null || (data = iSlice.getData()) == null || (obj = data.get("product_id")) == null || (string2 = obj.toString()) == null) {
                                                    string2 = "0";
                                                }
                                                c329040CoN2.a.z.put(string2, iSlice2);
                                                arrayList.add(iSlice2);
                                            }
                                        }
                                        c329040CoN2.a.mm1(arrayList);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.act1.asy17", "uins9d", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                }
                            }
                            C329040CoN c329040CoN3 = this;
                            SlcContext slcContext3 = ActionExtensionKt.getSlcContext(actionUIContext);
                            ISlice iSlice3 = slice;
                            Intrinsics.checkNotNull(jSONObject2);
                            c329040CoN3.LIZ(slcContext3, iSlice3, C396401Zf.LIZIZ(jSONObject2));
                            try {
                                Object obj3 = ((HashMap) C396401Zf.LIZIZ(jSONObject2)).get("toast");
                                if (obj3 != null && (string = obj3.toString()) != null) {
                                    ActionUIContext actionUIContext2 = actionUIContext;
                                    ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                                    SlcContext slcContext4 = ActionExtensionKt.getSlcContext(actionUIContext2);
                                    if (slcContext4 != null) {
                                        context = slcContext4.getContext();
                                    }
                                    eCHostUIService.showToast(context, string, false, false);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.sh.sl.act1.AsyncFetchDataActionHandler$onHandle$1$1$1$3$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("AsyncFetchDataActionHandler ");
                                sb.append(e2);
                                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                            }
                            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                            String sliceId = strLIZIZ;
                            C2048107tU c2048107tU = new C2048107tU(jSONObject2, System.currentTimeMillis());
                            anchorV4DataManager.getClass();
                            Intrinsics.checkNotNullParameter(sliceId, "sliceId");
                            String str3 = AnchorV4DataManager.LJ;
                            if (str3 != null) {
                                HashMap<String, C329060CoP> map2 = AnchorV4DataManager.LJIIIIZZ;
                                C329060CoP c329060CoP2 = map2.get(str3);
                                if (c329060CoP2 != null) {
                                    c329060CoP2.putActual(sliceId, c2048107tU);
                                } else {
                                    C329060CoP c329060CoP3 = new C329060CoP();
                                    c329060CoP3.putActual(sliceId, c2048107tU);
                                    map2.put(str3, c329060CoP3);
                                }
                            }
                            TypeIntrinsics.asMutableCollection(objectRef.element).remove(c329050CoO2.LJ());
                            return Unit.INSTANCE;
                        }
                    }, 96), new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(objectRef, (Ref.ObjectRef<List<?>>) c329050CoO2, (C329050CoO) 166), 96));
                } else {
                    TypeIntrinsics.asMutableCollection(objectRef.element).remove(c329050CoO2.LJ());
                }
            }
        }
    }
}
