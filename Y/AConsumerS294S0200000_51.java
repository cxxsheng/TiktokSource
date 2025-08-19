package Y;

import X.C02AL;
import X.C1015280cPz;
import X.C1484220ocL;
import X.C1511300pK1;
import X.C1GSS;
import X.C1HO6;
import X.C2236851Ca0;
import X.C2339791Gbe;
import X.C2339871Gbm;
import X.C2339951Gbu;
import X.C2340031Gc2;
import X.C2340451Gci;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2341361GeB;
import X.C2341761Gep;
import X.C2342301Gfh;
import X.C2343681Ghv;
import X.InterfaceC2341631Gec;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.controller.LiveLocalLifeRefluxController;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.TicketInfo;
import com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException;
import com.bytedance.locallife.live.goodsshelves.manager.PagedCacheManager;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.goodsshelves.view.ButtonBuy;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.AutoCollectCouponResponse;
import com.bytedance.locallife.live.model.CollectCouponResponse;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AConsumerS294S0200000_51 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException, NumberFormatException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
        }
    }

    public static final void accept$5(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        C2341761Gep c2341761Gep = (C2341761Gep) obj;
        if (c2341761Gep != null && (liveGoodsShelvesResponse = c2341761Gep.e) != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
            ((GoodsShelvesRepository) aConsumerS294S0200000_51.l0).LIZIZ.I.setValue(c2341761Gep);
            liveGoodsShelvesResponse.setDataType(2);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(((GoodsShelvesRepository) aConsumerS294S0200000_51.l0).LIZ);
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeViewModelLIZ.A = liveGoodsShelvesResponse.getPerfLog();
            }
            InterfaceC2341631Gec interfaceC2341631Gec = (InterfaceC2341631Gec) aConsumerS294S0200000_51.l1;
            if (interfaceC2341631Gec != null) {
                interfaceC2341631Gec.LIZ(c2341761Gep);
            }
        }
    }

    public static final void accept$8(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        String message;
        C1HO6 c1ho6 = (C1HO6) aConsumerS294S0200000_51.l0;
        List list = (List) aConsumerS294S0200000_51.l1;
        Throwable th = (Throwable) obj;
        c1ho6.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception: ");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        c1ho6.LJIIIZ("save draft error", StringBuilderCache.release(sb));
        C1HO6.LIZ(list);
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.SAVE_DRAFT;
        if (c1ho6.LJII(state)) {
            c1ho6.LJIIJ(state, IAnchorBacktrackService.State.BACKTRACK_DONE);
        }
    }

    public static final void accept$9(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        String message;
        C1HO6 c1ho6 = (C1HO6) aConsumerS294S0200000_51.l0;
        List list = (List) aConsumerS294S0200000_51.l1;
        Throwable th = (Throwable) obj;
        c1ho6.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception: ");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        c1ho6.LJIIIZ("download error", StringBuilderCache.release(sb));
        C1HO6.LIZ(list);
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.DOWNLOAD;
        if (c1ho6.LJII(state)) {
            c1ho6.LJIIJ(state, IAnchorBacktrackService.State.BACKTRACK_DONE);
        }
    }

    public static final void accept$1(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        String str;
        String string;
        Lazy lazy = ToastUtils.LIZ;
        Context context = ((ButtonBuy) aConsumerS294S0200000_51.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ToastUtils.LIZ(context, C2340471Gck.LIZIZ(R.string.__res_0x7f115274), 1);
        ((ButtonBuy) aConsumerS294S0200000_51.l0).LJJ(false);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ButtonBuy) aConsumerS294S0200000_51.l0).j;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aConsumerS294S0200000_51.l1;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340031Gc2.LIZIZ(str, "project_card", "button", "3002", "fail", "error", linkedHashMap);
    }

    public static final void accept$0(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        String statusMsg;
        String strLIZIZ;
        String str;
        String str2;
        String string;
        Integer statusCode;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            statusMsg = autoCollectCouponResponse.getStatusMsg();
        } else {
            statusMsg = null;
        }
        if (autoCollectCouponResponse != null && (statusCode = autoCollectCouponResponse.getStatusCode()) != null && statusCode.intValue() == 0) {
            ((ButtonBuy) aConsumerS294S0200000_51.l0).LJJ(true);
            str = "success";
        } else {
            Lazy lazy = ToastUtils.LIZ;
            Context context = ((ButtonBuy) aConsumerS294S0200000_51.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (autoCollectCouponResponse == null || (strLIZIZ = autoCollectCouponResponse.getStatusMsg()) == null) {
                strLIZIZ = C2340471Gck.LIZIZ(R.string.__res_0x7f115274);
            }
            ToastUtils.LIZ(context, strLIZIZ, 1);
            ((ButtonBuy) aConsumerS294S0200000_51.l0).LJJ(false);
            str = "fail";
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ButtonBuy) aConsumerS294S0200000_51.l0).j;
        if (liveGoodsShelvesViewModel == null || (str2 = liveGoodsShelvesViewModel.a) == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aConsumerS294S0200000_51.l1;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340031Gc2.LIZIZ(str2, "project_card", "button", "3002", str, statusMsg, linkedHashMap);
    }

    public static final void accept$3(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        int cronetInternalErrorCode;
        Throwable th = (Throwable) obj;
        PagedCacheManager pagedCacheManager = (PagedCacheManager) aConsumerS294S0200000_51.l0;
        pagedCacheManager.LJIIL = false;
        String str = "0";
        String str2 = "";
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            PagedCacheManager pagedCacheManager2 = (PagedCacheManager) aConsumerS294S0200000_51.l0;
            String message = th.getMessage();
            if (message != null) {
                str2 = message;
            }
            C1GSS c1gss = new C1GSS();
            String str3 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str3 != null) {
                str = str3;
            }
            pagedCacheManager2.LJIILIIL(cronetInternalErrorCode, str2, c1gss, str);
        } else if (th instanceof LiveLocalLifeApiException) {
            LiveLocalLifeApiException liveLocalLifeApiException = (LiveLocalLifeApiException) th;
            int statusCode = liveLocalLifeApiException.getStatusCode();
            String statusMsg = liveLocalLifeApiException.getStatusMsg();
            if (statusMsg != null) {
                str2 = statusMsg;
            }
            C1GSS c1gss2 = new C1GSS();
            String str4 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str4 != null) {
                str = str4;
            }
            pagedCacheManager.LJIILIIL(statusCode, str2, c1gss2, str);
        } else if (th instanceof NullPointerException) {
            String message2 = th.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            C1GSS c1gss3 = new C1GSS();
            String str5 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str5 != null) {
                str = str5;
            }
            pagedCacheManager.LJIILIIL(-2, str2, c1gss3, str);
        } else {
            String message3 = th.getMessage();
            if (message3 != null) {
                str2 = message3;
            }
            C1GSS c1gss4 = new C1GSS();
            String str6 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str6 != null) {
                str = str6;
            }
            pagedCacheManager.LJIILIIL(-10001, str2, c1gss4, str);
        }
        HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_api_fail");
    }

    public static final void accept$4(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        int cronetInternalErrorCode;
        Throwable th = (Throwable) obj;
        C2341361GeB c2341361GeB = (C2341361GeB) aConsumerS294S0200000_51.l0;
        c2341361GeB.LJIIIIZZ = false;
        String str = "0";
        String str2 = "";
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            C2341361GeB c2341361GeB2 = (C2341361GeB) aConsumerS294S0200000_51.l0;
            String message = th.getMessage();
            if (message != null) {
                str2 = message;
            }
            C1GSS c1gss = new C1GSS();
            String str3 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str3 != null) {
                str = str3;
            }
            c2341361GeB2.LJIILIIL(cronetInternalErrorCode, str2, c1gss, str);
        } else if (th instanceof LiveLocalLifeApiException) {
            LiveLocalLifeApiException liveLocalLifeApiException = (LiveLocalLifeApiException) th;
            int statusCode = liveLocalLifeApiException.getStatusCode();
            String statusMsg = liveLocalLifeApiException.getStatusMsg();
            if (statusMsg != null) {
                str2 = statusMsg;
            }
            C1GSS c1gss2 = new C1GSS();
            String str4 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str4 != null) {
                str = str4;
            }
            c2341361GeB.LJIILIIL(statusCode, str2, c1gss2, str);
        } else if (th instanceof NullPointerException) {
            String message2 = th.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            C1GSS c1gss3 = new C1GSS();
            String str5 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str5 != null) {
                str = str5;
            }
            c2341361GeB.LJIILIIL(-2, str2, c1gss3, str);
        } else {
            String message3 = th.getMessage();
            if (message3 != null) {
                str2 = message3;
            }
            C1GSS c1gss4 = new C1GSS();
            String str6 = (String) ((Map) aConsumerS294S0200000_51.l1).get("from");
            if (str6 != null) {
                str = str6;
            }
            c2341361GeB.LJIILIIL(-10001, str2, c1gss4, str);
        }
        HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_api_fail");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$6(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) throws JSONException {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2339791Gbe c2339791Gbe;
        CollectCouponResponse collectCouponResponse = (CollectCouponResponse) obj;
        if (collectCouponResponse != null) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aConsumerS294S0200000_51.l0;
            Map map = (Map) aConsumerS294S0200000_51.l1;
            liveGoodsShelvesViewModel.getClass();
            if (collectCouponResponse.getLynxData() != null) {
                liveGoodsShelvesViewModel.k.postValue(collectCouponResponse.getLynxData());
            }
            if ((collectCouponResponse.getLynxData() != null || Intrinsics.areEqual(collectCouponResponse.getNoMoreRequest(), Boolean.TRUE)) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveGoodsShelvesViewModel.a)) != null && (c2339791Gbe = liveLocalLifeViewModelLIZ.g) != null && map != null) {
                HashSet<String> hashSet = c2339791Gbe.LIZJ;
                if (hashSet != 0) {
                    Object obj2 = map.get("coupon_id");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    hashSet.add(obj2);
                }
                ArrayList<Object> arrayList = c2339791Gbe.LIZIZ;
                if (arrayList != null) {
                    arrayList.add(map);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", "native");
                jSONObject.put("coupon_collected_list", new ArrayList().add(map));
                EventCenter.enqueueEvent(new Event("POI_LIVE_ENTRY_COUPON_CHANGE_NOTIFICATION", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
            }
        }
    }

    public static final void accept$7(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) {
        C2339791Gbe c2339791Gbe;
        Object obj2;
        Set<String> set;
        Map map;
        Map map2 = (Map) obj;
        if (map2 != null) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aConsumerS294S0200000_51.l0;
            Map map3 = (Map) aConsumerS294S0200000_51.l1;
            liveGoodsShelvesViewModel.getClass();
            Object obj3 = map2.get("lynxData");
            if ((obj3 instanceof HashMap) && obj3 != null) {
                liveGoodsShelvesViewModel.k.postValue(obj3);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveGoodsShelvesViewModel.a);
                if (liveLocalLifeViewModelLIZ != null && (c2339791Gbe = liveLocalLifeViewModelLIZ.g) != null && map3 != null) {
                    Object obj4 = map3.get("collect_base_info");
                    if ((obj4 instanceof Map) && (map = (Map) obj4) != null) {
                        obj2 = map.get("coupon_id");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof String) && obj2 != null && (set = c2339791Gbe.LJI) != null && ((HashSet) set).add(obj2)) {
                        Set<String> set2 = c2339791Gbe.LJI;
                        if (set2 != null) {
                            ((HashSet) set2).add(obj2);
                        }
                        List<Object> list = c2339791Gbe.LJFF;
                        if (list != null) {
                            ((ArrayList) list).add(map3);
                        }
                        HashMap map4 = new HashMap();
                        map4.put("from", "native");
                        map4.put("coupon_collected_list", GsonProtectorUtils.toJson(LiveLifeSaaSUtil.LIZJ(), CollectionsKt__CollectionsKt.arrayListOf(map3)));
                        MsgCenter.a.LJFF(new C2236851Ca0("short_touch_coupon_center_invalid_list", map4, null, 4));
                    }
                }
            }
        }
    }

    public static final void accept$2(AConsumerS294S0200000_51 aConsumerS294S0200000_51, Object obj) throws NumberFormatException {
        String strLIZ;
        C2339951Gbu c2339951Gbu;
        String strLJJIFFI;
        C02AL c02al = (C02AL) obj;
        LiveLocalLifeRefluxController liveLocalLifeRefluxController = (LiveLocalLifeRefluxController) aConsumerS294S0200000_51.l0;
        Integer numLIZIZ = c02al.LIZIZ();
        String strLIZJ = c02al.LIZJ();
        liveLocalLifeRefluxController.getClass();
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1 = null;
        if (strLIZJ == null || strLIZJ.length() <= 0) {
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                strLIZJ = "助力成功";
            } else {
                strLIZJ = null;
            }
        }
        Activity activityLIZ = C2339871Gbm.LIZ(liveLocalLifeRefluxController.h);
        if (activityLIZ == null) {
            activityLIZ = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
        }
        if (strLIZJ != null && activityLIZ != null) {
            DuxToast.showText(activityLIZ, strLIZJ);
        }
        Integer numLIZIZ2 = c02al.LIZIZ();
        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 0) {
            String strLIZ2 = c02al.LIZ();
            if (strLIZ2 != null && strLIZ2.length() > 0) {
                LiveLocalLifeRefluxController liveLocalLifeRefluxController2 = (LiveLocalLifeRefluxController) aConsumerS294S0200000_51.l0;
                String strLIZ3 = C2340451Gci.LIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("share_play_task", strLIZ2)));
                C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                if (c2343681GhvLJFF == null || (strLJJIFFI = c2343681GhvLJFF.LJJIFFI()) == null) {
                    strLJJIFFI = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Ffalcon%2Fdouyin%2Fmp_live_lynx_entry_coupon%2Fcoupon_modal%2Findex%2Ftemplate.js&type=popup&load_taro=0&height_percent=100&width_percent=100&open_animate=0&mask_click_disable=1";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIFFI);
                sb.append("&key_session_id=");
                sb.append(strLIZ3);
                String strRelease = StringBuilderCache.release(sb);
                C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
                Context contextLJIIIZ = liveLocalLifeRefluxController2.LJIIIZ();
                c2340481Gcl.getClass();
                C2340481Gcl.LJII(contextLJIIIZ, strRelease);
                return;
            }
            return;
        }
        String strLIZ4 = c02al.LIZ();
        if (strLIZ4 == null || strLIZ4.length() <= 0) {
            return;
        }
        LiveLocalLifeRefluxController liveLocalLifeRefluxController3 = (LiveLocalLifeRefluxController) aConsumerS294S0200000_51.l0;
        HashMap map = (HashMap) aConsumerS294S0200000_51.l1;
        Integer numLIZIZ3 = c02al.LIZIZ();
        liveLocalLifeRefluxController3.getClass();
        try {
            Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
            C1484220ocL c1484220ocL = (C1484220ocL) gsonLIZJ.fromJson(strLIZ4, C1484220ocL.class);
            if (c1484220ocL == null || (strLIZ = c1484220ocL.LIZ()) == null || strLIZ.length() == 0 || (c2339951Gbu = (C2339951Gbu) gsonLIZJ.fromJson(strLIZ, C2339951Gbu.class)) == null) {
                return;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveLocalLifeRefluxController3.h);
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
            }
            Map mapLJIIZILJ = LiveLocalLifeRefluxController.LJIIZILJ(liveLocalLifeRoomInfoIl1, c2339951Gbu, numLIZIZ3);
            String json = gsonLIZJ.toJson(LiveLocalLifeRefluxController.LJIILLIIL(c2339951Gbu));
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(lifeShareCouponExt)");
            ((HashMap) mapLJIIZILJ).put("life_share_coupon_ext", json);
            C1015280cPz.LIZJ("share_coupon_collect_fail_show", mapLJIIZILJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.con2.liv316", "prcol1fai", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "解析数据异常";
            }
            liveLocalLifeRefluxController3.LJIJ(message, map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS294S0200000_51(Object obj, LiveLocalLifeRefluxController liveLocalLifeRefluxController, HashMap<String, String> map) {
        this.$t = map;
        this.l0 = obj;
        this.l1 = liveLocalLifeRefluxController;
    }
}
