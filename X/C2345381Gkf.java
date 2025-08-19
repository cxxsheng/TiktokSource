package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.UpdateLocalViewArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewOriginArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicType;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListSubscriberDelegate$clickBuyOrItemJsEventSubscriber$1;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.shopping.ligo.container.event.AddCartExtraData;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListJumpToOtherPageEventData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345381Gkf {
    public final C0OQB LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final C2346151Glu LIZLLL;
    public final C2345551Gkw LJ;
    public final C2345321GkZ LJFF;
    public final C2346041Glj LJI;
    public final LivePromotionListSubscriberDelegate$clickBuyOrItemJsEventSubscriber$1 LJII;
    public final C2345711GlC LJIIIIZZ;
    public final C2345701GlB LJIIIZ;
    public final C2345351Gkc LJIIJ;
    public final C624630OVe LJIIJJI;
    public final C2344461GjB LJIIL;

    public final void LIZ(boolean z) {
        ViewGroup rootView = this.LIZ.getRootView();
        if (rootView != null) {
            if (z) {
                rootView.animate().translationY(0.0f).setDuration(300L).start();
            } else {
                rootView.animate().translationY(rootView.getMeasuredHeight()).setDuration(300L).start();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1GlC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1GlB] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Gkc] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0OVe] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1GjB] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Glu] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Gkw] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GkZ] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Glj] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListSubscriberDelegate$clickBuyOrItemJsEventSubscriber$1] */
    public C2345381Gkf(C2346101Glp argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.LIZ = argument;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 83));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 82));
        this.LIZLLL = new IECJsEventSubscriber() { // from class: X.1Glu
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LIZ(!params.optBoolean("show"));
            }
        };
        this.LJ = new IECJsEventSubscriber() { // from class: X.1Gkw
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                ViewGroup rootView;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.optBoolean("force_close_list") && (rootView = this.LIZ.LIZ.getRootView()) != null && rootView.getTranslationY() >= rootView.getMeasuredHeight()) {
                    LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                    if (viewModel != null) {
                        C2330211G3c.LIZLLL(viewModel, new C2345311GkY(false));
                        return;
                    }
                    return;
                }
                this.LIZ.LIZ(params.optBoolean("show"));
            }
        };
        this.LJFF = new IECJsEventSubscriber() { // from class: X.1GkZ
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                if (viewModel != null) {
                    C2330211G3c.LIZLLL(viewModel, new C2345311GkY(false));
                }
            }
        };
        this.LJI = new IECJsEventSubscriber() { // from class: X.1Glj
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                LivePromotionListViewModel livePromotionListViewModel;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                if (viewModel != null) {
                    viewModel.ql1();
                }
                LivePromotionListViewModel viewModel2 = this.LIZ.LIZ.getViewModel();
                if (viewModel2 != null && (livePromotionListViewModel = viewModel2.f6848X) != null) {
                    livePromotionListViewModel.ql1();
                }
            }
        };
        this.LJII = new IECJsEventSubscriber() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListSubscriberDelegate$clickBuyOrItemJsEventSubscriber$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:49:0x010e  */
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(org.json.JSONObject r23) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 315
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListSubscriberDelegate$clickBuyOrItemJsEventSubscriber$1.onReceiveJsEvent(org.json.JSONObject):void");
            }
        };
        this.LJIIIIZZ = new IECJsEventSubscriber() { // from class: X.1GlC
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                LivePromotionListViewModel livePromotionListViewModel;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                if (viewModel != null) {
                    viewModel.rl1(null, false);
                }
                LivePromotionListViewModel viewModel2 = this.LIZ.LIZ.getViewModel();
                if (viewModel2 != null && (livePromotionListViewModel = viewModel2.f6848X) != null) {
                    livePromotionListViewModel.rl1(null, false);
                }
            }
        };
        this.LJIIIZ = new IECJsEventSubscriber() { // from class: X.1GlB
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                LivePromotionListViewModel livePromotionListViewModel;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                if (viewModel != null) {
                    viewModel.rl1(null, false);
                }
                LivePromotionListViewModel viewModel2 = this.LIZ.LIZ.getViewModel();
                if (viewModel2 != null && (livePromotionListViewModel = viewModel2.f6848X) != null) {
                    livePromotionListViewModel.rl1(null, false);
                }
            }
        };
        this.LJIIJ = new IECJsEventSubscriber() { // from class: X.1Gkc
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                boolean z;
                LivePromotionListViewModel livePromotionListViewModel;
                C622090OLk c622090OLkHl1;
                C2219541BnB<?> c2219541BnB;
                C622090OLk c622090OLkHl12;
                C2219541BnB<?> c2219541BnB2;
                LivePromotionListViewModel livePromotionListViewModel2;
                LivePromotionListParams livePromotionListParamsFl1;
                String roomId;
                LivePromotionListViewModel viewModel;
                C0OV6 c0ov6;
                C0OV6 c0ov6LIZJ;
                RealRoomController realRoomControllerLJJIIJ;
                EntryController entryControllerLJJIIJZLJL;
                RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ;
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("related_info");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C2345381Gkf c2345381Gkf = this.LIZ;
                    LivePromotionListViewModel viewModel2 = c2345381Gkf.LIZ.getViewModel();
                    if (viewModel2 != null && (livePromotionListParamsFl1 = viewModel2.fl1()) != null && (roomId = livePromotionListParamsFl1.getRoomId()) != null && (viewModel = c2345381Gkf.LIZ.getViewModel()) != null && (c0ov6 = viewModel.o) != null && (c0ov6LIZJ = C2344151Gig.LIZJ(c0ov6, roomId)) != null && (realRoomControllerLJJIIJ = c0ov6LIZJ.LJJIIJ()) != null && (entryControllerLJJIIJZLJL = realRoomControllerLJJIIJ.LJJIIJZLJL()) != null && (relatedInfoManagerLJJLIIIJLLLLLLLZ = entryControllerLJJIIJZLJL.LJJLIIIJLLLLLLLZ()) != null) {
                        relatedInfoManagerLJJLIIIJLLLLLLLZ.LJIIJJI(strOptString, IRelatedInfoManager$FromSource.LIVE_LIST_TAB_RESORT_ABILITY);
                    }
                }
                LivePromotionListViewModel viewModel3 = this.LIZ.LIZ.getViewModel();
                if (viewModel3 != null) {
                    viewModel3.rl1(null, true);
                }
                LivePromotionListViewModel viewModel4 = this.LIZ.LIZ.getViewModel();
                if (viewModel4 != null && (livePromotionListViewModel2 = viewModel4.f6848X) != null) {
                    livePromotionListViewModel2.rl1(null, true);
                }
                LivePromotionListViewModel viewModel5 = this.LIZ.LIZ.getViewModel();
                if (viewModel5 != null && (c622090OLkHl12 = viewModel5.hl1()) != null && (c2219541BnB2 = c622090OLkHl12.h) != null) {
                    c2219541BnB2.sendEvent(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("change_store", null)));
                }
                LivePromotionListViewModel viewModel6 = this.LIZ.LIZ.getViewModel();
                if (viewModel6 != null && (livePromotionListViewModel = viewModel6.f6848X) != null && (c622090OLkHl1 = livePromotionListViewModel.hl1()) != null && (c2219541BnB = c622090OLkHl1.h) != null) {
                    c2219541BnB.sendEvent(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("change_store", null)));
                }
            }
        };
        this.LJIIJJI = new IECJsEventSubscriber() { // from class: X.0OVe
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Integer numValueOf;
                int iIntValue;
                Intrinsics.checkNotNullParameter(params, "params");
                LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                if (viewModel != null) {
                    if (Intrinsics.areEqual(params.optString("action_type"), "clear_cart")) {
                        LivePromotionListViewModel.nl1(viewModel, 1, 6, null, null, true, true, false, null, false, 460);
                    }
                    JSONArray jSONArrayOptJSONArray = params.optJSONArray("cart_list");
                    if (jSONArrayOptJSONArray != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                            String strOptString = jSONObject.optString("product_id");
                            if (strOptString != null) {
                                linkedHashMap.put(strOptString, Integer.valueOf(jSONObject.optInt("combo_num")));
                            }
                        }
                        int i2 = 0;
                        for (C0OP6 c0op6 : viewModel.p.LJIIJ.LJIIJ()) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C0OP6 c0op62 = c0op6;
                            ECPromotionCartStepperInfo stepperInfo = c0op62.getStepperInfo();
                            if (linkedHashMap.containsKey(c0op62.getProductId())) {
                                if (stepperInfo != null) {
                                    numValueOf = Integer.valueOf(stepperInfo.getCartNum());
                                } else {
                                    numValueOf = null;
                                }
                                if (!Intrinsics.areEqual(numValueOf, linkedHashMap.get(c0op62.getProductId()))) {
                                    if (stepperInfo != null) {
                                        Integer num = (Integer) linkedHashMap.get(c0op62.getProductId());
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        stepperInfo.setCartNum(iIntValue);
                                    }
                                    arrayList.add(Integer.valueOf(i2));
                                }
                            } else if (c0op62.shouldShowStepper()) {
                                if (stepperInfo != null) {
                                    if (stepperInfo.getCartNum() != 0) {
                                        stepperInfo.setCartNum(0);
                                        arrayList.add(Integer.valueOf(i2));
                                    }
                                } else {
                                    arrayList.add(Integer.valueOf(i2));
                                }
                            }
                            i2 = i3;
                        }
                        if ((!arrayList.isEmpty()) || (!linkedHashMap.isEmpty())) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new UpdateLocalViewArgument(((Number) it.next()).intValue(), UpdateLocalViewType.UPDATE_BUTTON_INFO));
                            }
                            Set setKeySet = linkedHashMap.keySet();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
                            Iterator it2 = setKeySet.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(new UpdateLocalViewOriginArgument((String) it2.next(), true));
                            }
                            C2330211G3c.LIZLLL(viewModel, new C2344561GjL(arrayList2, arrayList3));
                        }
                    }
                }
            }
        };
        this.LJIIL = new IECJsEventSubscriber() { // from class: X.1GjB
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                AddCartExtraData addCartExtraData;
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("schema");
                String strOptString2 = params.optString("card_data");
                String strOptString3 = params.optString("type");
                JSONObject jSONObject = StringExtensionsKt.toJSONObject(strOptString2);
                boolean z = false;
                if (Intrinsics.areEqual(strOptString3, "mount")) {
                    jSONObject.put("is_update", false);
                } else {
                    jSONObject.put("is_update", true);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                boolean zOptBoolean = params.optBoolean("quit_others");
                String strOptString4 = params.optString("cart_extra");
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() > 0) {
                    z = true;
                }
                if (z) {
                    try {
                        addCartExtraData = (AddCartExtraData) new Gson().fromJson(strOptString4, AddCartExtraData.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.ut.ins4.LiveListCardFloorHelper", "parseAddOnFloorData", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                    if (addCartExtraData == null) {
                        addCartExtraData = null;
                    }
                } else {
                    addCartExtraData = null;
                }
                DynamicRegion dynamicRegion = new DynamicRegion("instant_add_on_floor", DynamicType.LYNX.getValue(), strOptString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 10001);
                Intrinsics.checkNotNull(strOptString3);
                C1GO1 c1go1 = new C1GO1(dynamicRegion, strOptString3, zOptBoolean, addCartExtraData);
                LivePromotionListViewModel viewModel = this.LIZ.LIZ.getViewModel();
                if (viewModel != null) {
                    C2330211G3c.LIZLLL(viewModel, new C2344481GjD(c1go1));
                }
            }
        };
    }
}
