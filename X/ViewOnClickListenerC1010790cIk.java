package X;

import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.MainPoiViewHolder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SpuInfoStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class ViewOnClickListenerC1010790cIk implements View.OnClickListener, View.OnLongClickListener {
    public final /* synthetic */ MainPoiViewHolder a;

    public ViewOnClickListenerC1010790cIk(MainPoiViewHolder mainPoiViewHolder) {
        this.a = mainPoiViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(view, this);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1010790cIk.class.getName());
            LIZ(view, this);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZIZ(view, this);
        }
        OperateMonitor.onLongClick(view, ViewOnClickListenerC1010790cIk.class.getName());
        return LIZIZ(view, this);
    }

    public static boolean LIZIZ(View view, ViewOnClickListenerC1010790cIk viewOnClickListenerC1010790cIk) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(viewOnClickListenerC1010790cIk.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.MainPoiViewHolder$InnerCardClickListener", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_MainPoiViewHolder$InnerCardClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC2154508Pk interfaceC2154508Pk = viewOnClickListenerC1010790cIk.a.LIZLLL;
        if (interfaceC2154508Pk != null) {
            interfaceC2154508Pk.LJJJJI("long_press", null);
        }
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(View view, ViewOnClickListenerC1010790cIk viewOnClickListenerC1010790cIk) throws JSONException {
        SimplePoiInfoStruct poiInfoStruct;
        String str;
        InterfaceC2154508Pk interfaceC2154508Pk;
        List<SpuInfoStruct> listSpuInfoList;
        SpuInfoStruct spuInfoStruct;
        String spuId;
        SimplePoiInfoStruct poiInfoStruct2;
        double dDoubleValue;
        String simpleName = null;
        if (view == null) {
            viewOnClickListenerC1010790cIk.getClass();
        } else {
            if (Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LJIIIIZZ)) {
                FeedShopCardStruct feedShopCardStruct = viewOnClickListenerC1010790cIk.a.LJ;
                if (feedShopCardStruct != null && (listSpuInfoList = feedShopCardStruct.spuInfoList()) != null && (spuInfoStruct = (SpuInfoStruct) CollectionsKt___CollectionsKt.getOrNull(listSpuInfoList, 0)) != null && (spuId = spuInfoStruct.getSpuId()) != null) {
                    MainPoiViewHolder mainPoiViewHolder = viewOnClickListenerC1010790cIk.a;
                    FeedShopCardStruct feedShopCardStruct2 = mainPoiViewHolder.LJ;
                    if (feedShopCardStruct2 != null) {
                        poiInfoStruct2 = feedShopCardStruct2.getPoiInfoStruct();
                    } else {
                        poiInfoStruct2 = null;
                    }
                    Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://poi/goodsdetail").buildUpon().appendQueryParameter("activity_id", spuId).appendQueryParameter("detail_enter_page", "homepage_hot").appendQueryParameter("detail_enter_method", "life_offline_poi_click_groupbuy").appendQueryParameter("popup", ProfileManager.VERSION);
                    MainPoiViewHolder mainPoiViewHolder2 = viewOnClickListenerC1010790cIk.a;
                    if (poiInfoStruct2 != null) {
                        builderAppendQueryParameter.appendQueryParameter("poi_id", poiInfoStruct2.getPoiId());
                        builderAppendQueryParameter.appendQueryParameter("poi_backend_type", poiInfoStruct2.getPoiBackendType());
                        boolean zLIZIZ = FeedShopCardStructKt.LIZIZ(mainPoiViewHolder2.LJ);
                        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                        HashMap<String, String> map = new HashMap<>();
                        String distance = poiInfoStruct2.getDistance();
                        if (distance == null) {
                            distance = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(distance);
                        if (doubleOrNull != null) {
                            dDoubleValue = doubleOrNull.doubleValue();
                        } else {
                            dDoubleValue = -1.0d;
                        }
                        map.put("poi_device_distance_m", String.valueOf((long) dDoubleValue));
                        JSONObject jSONObjectLIZ = C997300bwz.LIZ(null, NearbyPageType.TAB_NEARBY);
                        jSONObjectLIZ.put("has_poi_struct_module", C547560LSt.LIZ(Boolean.valueOf(zLIZIZ)));
                        map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
                        builderAppendQueryParameter.appendQueryParameter("trace_session_id", iPoiServiceLLJJJJLIIL.generateSession(map));
                    }
                    String string = builderAppendQueryParameter.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    SmartRouter.buildRoute(mainPoiViewHolder.LIZ.getContext(), string).open();
                }
            } else {
                FeedShopCardStruct feedShopCardStruct3 = viewOnClickListenerC1010790cIk.a.LJ;
                if (feedShopCardStruct3 != null && (poiInfoStruct = feedShopCardStruct3.getPoiInfoStruct()) != null) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//poi/detail");
                    C207643167a c207643167a = new C207643167a();
                    c207643167a.LJIILIIL = "homepage_hot";
                    if (!Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LIZIZ) && !Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LIZJ)) {
                        if (Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LIZLLL)) {
                            str = "life_offline_poi_click_rec_dish";
                        } else if (Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LJIILL)) {
                            str = "life_offline_poi_click_detail";
                        } else {
                            str = "";
                        }
                    } else {
                        str = "life_offline_poi_click_title";
                    }
                    c207643167a.LJJJJIZL = str;
                    c207643167a.LJII = poiInfoStruct.getPoiId();
                    HashMap<String, String> map2 = new HashMap<>();
                    MainPoiViewHolder mainPoiViewHolder3 = viewOnClickListenerC1010790cIk.a;
                    JSONObject jSONObjectLIZ2 = C997300bwz.LIZ(null, NearbyPageType.TAB_NEARBY);
                    jSONObjectLIZ2.put("has_poi_struct_module", C547560LSt.LIZ(Boolean.valueOf(FeedShopCardStructKt.LIZIZ(mainPoiViewHolder3.LJ))));
                    map2.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ2));
                    c207643167a.LJJLIIIJLJLI = map2;
                    smartRouteBuildRoute.withParam("poi_bundle", c207643167a.LJI());
                    smartRouteBuildRoute.open();
                }
            }
            if (!Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LIZIZ) && !Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LIZJ)) {
                if (Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LIZLLL)) {
                    InterfaceC2154508Pk interfaceC2154508Pk2 = viewOnClickListenerC1010790cIk.a.LIZLLL;
                    if (interfaceC2154508Pk2 != null) {
                        interfaceC2154508Pk2.LJJJJI("click_rec_dish", null);
                    }
                } else if (Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LJIIIIZZ)) {
                    InterfaceC2154508Pk interfaceC2154508Pk3 = viewOnClickListenerC1010790cIk.a.LIZLLL;
                    if (interfaceC2154508Pk3 != null) {
                        interfaceC2154508Pk3.LJJJJI("click_groupbuy", null);
                    }
                } else if (Intrinsics.areEqual(view, viewOnClickListenerC1010790cIk.a.LIZIZ.LJIILL) && (interfaceC2154508Pk = viewOnClickListenerC1010790cIk.a.LIZLLL) != null) {
                    interfaceC2154508Pk.LJJJJI("click_detail", null);
                }
            } else {
                InterfaceC2154508Pk interfaceC2154508Pk4 = viewOnClickListenerC1010790cIk.a.LIZLLL;
                if (interfaceC2154508Pk4 != null) {
                    interfaceC2154508Pk4.LJJJJI("click_title", null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1010790cIk.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.MainPoiViewHolder$InnerCardClickListener", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_MainPoiViewHolder$InnerCardClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
