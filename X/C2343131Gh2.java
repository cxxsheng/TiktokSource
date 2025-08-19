package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.BrandLabel;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.MiniCardExtra;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.PoiInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.TicketInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343131Gh2 {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("201", "用户未登录"), TuplesKt.to("202", "网络请求错误"), TuplesKt.to("203", "statusCode非0"), TuplesKt.to("204", "card_list为空"), TuplesKt.to("205", "网络请求回来之前关闭了货架"));
    public static final Map<String, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("201", "讲解卡数据为空"), TuplesKt.to("202", "网络请求异常"), TuplesKt.to("203", "横屏模式"), TuplesKt.to("204", "请求主动消失"), TuplesKt.to("205", "RoomID不一致"), TuplesKt.to("206", "消息刷新"));

    public static final void LJIIL(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C2340401Gcd.LIZ("live_life_card_show_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", errorCode), TuplesKt.to("error_msg", LIZIZ.get(errorCode))), true);
    }

    public static final void LJIILJJIL(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C2340401Gcd.LIZ("live_life_shelf_show_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", errorCode), TuplesKt.to("error_msg", LIZ.get(errorCode))), true);
    }

    public static final void LIZJ(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        Map<String, Object> extraLog;
        if (liveGoodsShelvesCard != null && (extraLog = liveGoodsShelvesCard.getExtraLog()) != null && !extraLog.isEmpty()) {
            for (Map.Entry<String, Object> entry : extraLog.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    map.put(key, value.toString());
                }
            }
        }
    }

    public static final void LJI(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String str;
        String app_id;
        Intrinsics.checkNotNullParameter(map, "map");
        if (liveGoodsShelvesCard != null && liveGoodsShelvesCard.getLive_card_type() == 20) {
            MiniCardExtra mini_card_extra = liveGoodsShelvesCard.getMini_card_extra();
            String app_name = null;
            if (mini_card_extra != null) {
                app_id = mini_card_extra.getApp_id();
            } else {
                app_id = null;
            }
            map.put("mp_id", app_id);
            MiniCardExtra mini_card_extra2 = liveGoodsShelvesCard.getMini_card_extra();
            if (mini_card_extra2 != null) {
                app_name = mini_card_extra2.getApp_name();
            }
            map.put("mp_name", app_name);
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_has_mp", str);
    }

    public static final void LJIIIIZZ(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String request_id;
        String cli_extra;
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("is_recommend_product", "0");
        if (liveGoodsShelvesCard == null || (request_id = liveGoodsShelvesCard.getRequest_id()) == null) {
            request_id = "";
        }
        map.put("spu_rec_req_id", request_id);
        if (liveGoodsShelvesCard != null) {
            cli_extra = liveGoodsShelvesCard.getCli_extra();
        } else {
            cli_extra = null;
        }
        map.put("server_parameter", cli_extra);
    }

    public static final void LIZ(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard) {
        LiveLocalLifeCardData card_data;
        LiveLocalLifeCardData card_data2;
        List<TicketInfo> tickets;
        String ticketMerchantId;
        LiveLocalLifeCardData card_data3;
        List<TicketInfo> tickets2;
        TicketInfo ticketInfo;
        List<TicketInfo> tickets3;
        TicketInfo ticketInfo2;
        Intrinsics.checkNotNullParameter(map, "map");
        String ticketMerchantId2 = null;
        if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && card_data.getTickets() != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (tickets = card_data2.getTickets()) != null && tickets.size() > 0) {
            LiveLocalLifeCardData card_data4 = liveGoodsShelvesCard.getCard_data();
            if (card_data4 != null && (tickets3 = card_data4.getTickets()) != null && (ticketInfo2 = tickets3.get(0)) != null) {
                ticketMerchantId = ticketInfo2.getTicketMerchantId();
            } else {
                ticketMerchantId = null;
            }
            if (!TextUtils.isEmpty(ticketMerchantId)) {
                if (liveGoodsShelvesCard != null && (card_data3 = liveGoodsShelvesCard.getCard_data()) != null && (tickets2 = card_data3.getTickets()) != null && (ticketInfo = tickets2.get(0)) != null) {
                    ticketMerchantId2 = ticketInfo.getTicketMerchantId();
                }
                map.put("coupon_id", ticketMerchantId2);
            }
        }
    }

    public static final void LJ(String str, Map<String, String> map) throws JSONException {
        String strOptString;
        LiveLocalLifeUtil.LIZ.getClass();
        JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(str);
        if (jSONObjectLIZJ != null && (strOptString = jSONObjectLIZJ.optString("im_tracker_extra")) != null && strOptString.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString2 = jSONObject.optString(next);
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    map.put(next, strOptString2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.tra8.liv494", "aimpar", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(java.util.Map<java.lang.String, java.lang.String> r3, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r4) {
        /*
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L5d
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r4.getCard_data()
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.live.model.GroupPurchaseMinusSale r2 = r0.getMinusSale()
            if (r2 == 0) goto L3d
            java.lang.String r0 = r2.getTaskId()
            if (r0 == 0) goto L28
            int r0 = r0.length()
            if (r0 == 0) goto L28
            java.lang.String r1 = "alliance_task_id"
            java.lang.String r0 = r2.getTaskId()
            r3.put(r1, r0)
        L28:
            java.lang.String r0 = r2.getMinusActivityId()
            if (r0 == 0) goto L3d
            int r0 = r0.length()
            if (r0 == 0) goto L3d
            java.lang.String r1 = "minus_activity_id"
            java.lang.String r0 = r2.getMinusActivityId()
            r3.put(r1, r0)
        L3d:
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r4.getCard_data()
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.live.model.GroupPurchaseMinusSale r0 = r0.getMinusSale()
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.getSaleId()
            if (r0 == 0) goto L5d
            int r0 = r0.length()
            if (r0 == 0) goto L5d
            java.lang.String r1 = "1"
        L57:
            java.lang.String r0 = "minus_exclusive_status"
            r3.put(r0, r1)
            return
        L5d:
            java.lang.String r1 = "0"
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343131Gh2.LJFF(java.util.Map, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(android.content.Context r6, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r7, java.util.Map r8) {
        /*
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r6 != 0) goto L8
            return
        L8:
            r1 = 1
            if (r7 == 0) goto L2f
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto L2f
            boolean r0 = r0.getNeedWarmUp()
            if (r0 != r1) goto L2f
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            boolean r0 = X.C2343121Gh1.LJIJ(r0)
            if (r0 != 0) goto L2f
            java.lang.String r1 = "preheat"
        L29:
            java.lang.String r0 = "seckill_status"
            r8.put(r0, r1)
        L2e:
            return
        L2f:
            r6 = 0
            if (r7 == 0) goto La7
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
        L36:
            boolean r0 = X.C2343121Gh1.LJIJ(r0)
            r5 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 == 0) goto L6c
            if (r7 == 0) goto L72
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto L6e
            long r1 = r0.getLeftQuantity()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L6c
            if (r7 == 0) goto La9
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto La9
            float r0 = r0.getQuantityPercentage()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto La9
        L6c:
            if (r7 == 0) goto L72
        L6e:
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r6 = r7.getCard_data()
        L72:
            boolean r0 = X.C2343121Gh1.LJIJ(r6)
            if (r0 == 0) goto L2e
            if (r7 == 0) goto La4
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto La4
            long r1 = r0.getLeftQuantity()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto La4
            if (r7 == 0) goto L2e
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r7.getCard_data()
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale r0 = r0.getFlashSale()
            if (r0 == 0) goto L2e
            float r0 = r0.getQuantityPercentage()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L2e
        La4:
            java.lang.String r1 = "seckill_time_not_over"
            goto L29
        La7:
            r0 = r6
            goto L36
        La9:
            java.lang.String r1 = "seckill"
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343131Gh2.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard, java.util.Map):void");
    }

    public static final void LJIIIZ(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, Map map) throws JSONException {
        LiveLocalLifeCardData card_data;
        String distanceInfoType;
        String deliveryTime;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData;
        LiveGoodsShelvesResponse value;
        int live_room_type;
        List<TicketInfo> tickets;
        String str;
        String labelText;
        String deliveryTime2;
        String distanceInfoType2;
        Intrinsics.checkNotNullParameter(map, "map");
        if (context != null && liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null) {
            PoiInfo poi = card_data.getPoi();
            String labelText2 = null;
            if (poi != null) {
                distanceInfoType = poi.getDistanceInfoType();
            } else {
                distanceInfoType = null;
            }
            if (C2340461Gcj.LIZJ(distanceInfoType)) {
                PoiInfo poi2 = card_data.getPoi();
                if (poi2 != null) {
                    distanceInfoType2 = poi2.getDistanceInfoType();
                } else {
                    distanceInfoType2 = null;
                }
                map.put("distance_info_type", distanceInfoType2);
            }
            PoiInfo poi3 = card_data.getPoi();
            if (poi3 != null) {
                deliveryTime = poi3.getDeliveryTime();
            } else {
                deliveryTime = null;
            }
            if (C2340461Gcj.LIZJ(deliveryTime)) {
                PoiInfo poi4 = card_data.getPoi();
                if (poi4 != null) {
                    deliveryTime2 = poi4.getDeliveryTime();
                } else {
                    deliveryTime2 = null;
                }
                map.put("delivery_time", deliveryTime2);
            }
            if (card_data.getRightList() != null) {
                List<String> rightList = card_data.getRightList();
                int i = 0;
                if (rightList != null && rightList.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String uniqueKey = LiveLocalLifeViewModel.f11070O;
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
                if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.b) != null && (value = mutableLiveData.getValue()) != null && (((live_room_type = value.getLive_room_type()) == 2 || live_room_type == 1) && !C2343121Gh1.LJIJJ(card_data))) {
                    BrandLabel brandLabel = card_data.getBrandLabel();
                    if (brandLabel != null) {
                        labelText2 = brandLabel.getLabelText();
                    }
                    String str2 = "";
                    if (!TextUtils.isEmpty(labelText2)) {
                        BrandLabel brandLabel2 = card_data.getBrandLabel();
                        if (brandLabel2 != null && (labelText = brandLabel2.getLabelText()) != null) {
                            str2 = labelText;
                        }
                        jSONObject.put(ProfileManager.VERSION, str2);
                    } else if (card_data.getTickets() == null || ((tickets = card_data.getTickets()) != null && tickets.isEmpty())) {
                        List<String> rightList2 = card_data.getRightList();
                        Intrinsics.checkNotNull(rightList2);
                        for (Object obj : rightList2) {
                            int i2 = i + 1;
                            if (i < 2) {
                                jSONObject.put(String.valueOf(i2), obj);
                            }
                            i = i2;
                        }
                    } else {
                        List<TicketInfo> tickets2 = card_data.getTickets();
                        Intrinsics.checkNotNull(tickets2);
                        if (tickets2.size() < 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            List<TicketInfo> tickets3 = card_data.getTickets();
                            Intrinsics.checkNotNull(tickets3);
                            sb.append(tickets3.get(0).getCouponType());
                            List<TicketInfo> tickets4 = card_data.getTickets();
                            Intrinsics.checkNotNull(tickets4);
                            sb.append(tickets4.get(0).getCouponRule());
                            jSONObject.put(ProfileManager.VERSION, StringBuilderCache.release(sb));
                            List<String> rightList3 = card_data.getRightList();
                            if (rightList3 != null && (str = rightList3.get(0)) != null) {
                                str2 = str;
                            }
                            jSONObject.put("2", str2);
                        } else {
                            List<TicketInfo> tickets5 = card_data.getTickets();
                            Intrinsics.checkNotNull(tickets5);
                            if (tickets5.size() >= 2) {
                                List<TicketInfo> tickets6 = card_data.getTickets();
                                Intrinsics.checkNotNull(tickets6);
                                for (TicketInfo ticketInfo : tickets6) {
                                    int i3 = i + 1;
                                    if (i < 2) {
                                        String strValueOf = String.valueOf(i3);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(ticketInfo.getCouponType());
                                        sb2.append(ticketInfo.getCouponRule());
                                        jSONObject.put(strValueOf, StringBuilderCache.release(sb2));
                                    }
                                    i = i3;
                                }
                            }
                        }
                    }
                }
                if (jSONObject.length() <= 0) {
                    return;
                }
                map.put("service_tag_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
    
        if (r4 != 2) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, java.lang.Boolean.FALSE) != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIJ(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r3, int r4, X.C1GS9 r5, java.lang.Boolean r6) {
        /*
            java.lang.String r2 = "0"
            r1 = 1
            if (r4 != r1) goto L16
            if (r5 == 0) goto L3e
            boolean r0 = r5.LIZIZ()
            if (r0 != 0) goto L1b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L19
        L15:
            return r2
        L16:
            r0 = 2
            if (r4 == r0) goto L21
        L19:
            if (r5 == 0) goto L3e
        L1b:
            boolean r0 = r5.LIZIZ()
            if (r0 != r1) goto L3e
        L21:
            if (r3 == 0) goto L3c
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData r0 = r3.getCard_data()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.live.goodsshelves.bean.PoiInfo r0 = r0.getPoi()
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.getPoiName()
        L33:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L15
            java.lang.String r2 = "1"
            return r2
        L3c:
            r0 = 0
            goto L33
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L15
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343131Gh2.LJIIJ(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard, int, X.1GS9, java.lang.Boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(java.util.Map<java.lang.String, java.lang.String> r4, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r5, java.lang.Boolean r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343131Gh2.LIZIZ(java.util.Map, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard, java.lang.Boolean, java.lang.String):void");
    }

    public static final void LJII(Map<String, String> map, LiveGoodsShelvesCard liveGoodsShelvesCard, Boolean bool, Integer num, String isPoiShow, boolean z) {
        String str;
        String str2;
        LiveLocalLifeCardData card_data;
        PoiInfo poi;
        String userDistance;
        PoiInfo poi2;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "nearby_switch_tab";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("shelf_show_type", str);
        if (num != null && num.intValue() == 2) {
            str2 = "nearby";
        } else {
            str2 = "all";
        }
        map.put("tab_name", str2);
        if (z && liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (poi = card_data.getPoi()) != null && poi.getUserLocateScene() == 1 && Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
            if (card_data2 == null || (poi2 = card_data2.getPoi()) == null || (userDistance = poi2.getUserDistance()) == null) {
                userDistance = "";
            }
            map.put("poi_distance", userDistance);
        }
    }

    public static final void LJIILIIL(Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String str, Boolean bool, Integer num, String str2, String str3) throws JSONException {
        String grouponId;
        String string;
        String grouponId2;
        PoiInfo poi;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        LiveLocalLifeCardData card_data = liveGoodsShelvesCard.getCard_data();
        Pair[] pairArr = new Pair[9];
        String poiId = null;
        if (card_data != null) {
            grouponId = card_data.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
        String str4 = "";
        if (card_data2 == null || (string = Integer.valueOf(card_data2.getProductType()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("product_type", string);
        LiveLocalLifeCardData card_data3 = liveGoodsShelvesCard.getCard_data();
        if (card_data3 != null && (string2 = Integer.valueOf(card_data3.getProductBizline()).toString()) != null) {
            str4 = string2;
        }
        pairArr[2] = TuplesKt.to("product_bizline", str4);
        if (card_data != null) {
            grouponId2 = card_data.getGrouponId();
        } else {
            grouponId2 = null;
        }
        pairArr[3] = TuplesKt.to("spu_id", grouponId2);
        pairArr[4] = TuplesKt.to("order", Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString());
        pairArr[5] = TuplesKt.to("is_poi_show", isPoiShow);
        pairArr[6] = TuplesKt.to("explain_show_type", str);
        pairArr[7] = TuplesKt.to("page_source", str2);
        pairArr[8] = TuplesKt.to("shelf_from_position", str3);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (card_data != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            }
            mapMutableMapOf.put("poi_id", poiId);
        }
        LJI(mapMutableMapOf, liveGoodsShelvesCard);
        LJII(mapMutableMapOf, liveGoodsShelvesCard, bool, num, isPoiShow, false);
        LIZIZ(mapMutableMapOf, liveGoodsShelvesCard, Boolean.TRUE, "icon");
        LJIIIZ(context, liveGoodsShelvesCard, mapMutableMapOf);
        Map<String, String> extraMap = liveGoodsShelvesCard.getExtraMap();
        if (extraMap != null) {
            mapMutableMapOf.putAll(extraMap);
        }
        C2340401Gcd.LIZ("live_life_project_card_explain_show", mapMutableMapOf, true);
    }

    public static final void LJIIJJI(String uniqueKey, Context context, LiveGoodsShelvesCard liveGoodsShelvesCard, String isPoiShow, String fromPosition, boolean z, String projectCardLocation, Boolean bool, Integer num, String str, String str2, String isExplainStatus) {
        String grouponId;
        String grouponId2;
        String string;
        Object obj;
        String string2;
        Map<String, String> extraMap;
        String str3;
        String str4;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        String poiId;
        LiveLocalLifeCardData card_data;
        PoiInfo poi;
        LiveLocalLifeCardData card_data2;
        String string3;
        LiveLocalLifeCardData card_data3;
        LiveLocalLifeCardData card_data4;
        LiveLocalLifeCardData card_data5;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
        Intrinsics.checkNotNullParameter(fromPosition, "fromPosition");
        Intrinsics.checkNotNullParameter(projectCardLocation, "projectCardLocation");
        Intrinsics.checkNotNullParameter(isExplainStatus, "isExplainStatus");
        Pair[] pairArr = new Pair[12];
        if (liveGoodsShelvesCard != null && (card_data5 = liveGoodsShelvesCard.getCard_data()) != null) {
            grouponId = card_data5.getGrouponId();
        } else {
            grouponId = null;
        }
        pairArr[0] = TuplesKt.to("product_id", grouponId);
        if (liveGoodsShelvesCard != null && (card_data4 = liveGoodsShelvesCard.getCard_data()) != null) {
            grouponId2 = card_data4.getGrouponId();
        } else {
            grouponId2 = null;
        }
        pairArr[1] = TuplesKt.to("spu_id", grouponId2);
        if (liveGoodsShelvesCard != null) {
            string = Integer.valueOf(liveGoodsShelvesCard.getLocalOrder()).toString();
        } else {
            string = null;
        }
        pairArr[2] = TuplesKt.to("order", string);
        pairArr[3] = TuplesKt.to("from_position", fromPosition);
        pairArr[4] = TuplesKt.to("is_poi_show", isPoiShow);
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("is_seckill_status", obj);
        pairArr[6] = TuplesKt.to("project_card_location", projectCardLocation);
        String str5 = "";
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (string2 = Integer.valueOf(card_data3.getProductType()).toString()) == null) {
            string2 = "";
        }
        pairArr[7] = TuplesKt.to("product_type", string2);
        if (liveGoodsShelvesCard != null && (card_data2 = liveGoodsShelvesCard.getCard_data()) != null && (string3 = Integer.valueOf(card_data2.getProductBizline()).toString()) != null) {
            str5 = string3;
        }
        pairArr[8] = TuplesKt.to("product_bizline", str5);
        pairArr[9] = TuplesKt.to("page_source", str);
        pairArr[10] = TuplesKt.to("shelf_from_position", str2);
        pairArr[11] = TuplesKt.to("is_explain_status", isExplainStatus);
        Map map = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
            if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (poi = card_data.getPoi()) != null) {
                poiId = poi.getPoiId();
            } else {
                poiId = null;
            }
            map.put("poi_id", poiId);
        }
        LIZJ(map, liveGoodsShelvesCard);
        LJ(uniqueKey, map);
        LJI(map, liveGoodsShelvesCard);
        LIZLLL(context, liveGoodsShelvesCard, map);
        LIZ(map, liveGoodsShelvesCard);
        LJIIIIZZ(map, liveGoodsShelvesCard);
        LJII(map, liveGoodsShelvesCard, bool, num, isPoiShow, true);
        LJIIIZ(context, liveGoodsShelvesCard, map);
        LIZIZ(map, liveGoodsShelvesCard, Boolean.FALSE, str);
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("is_selling_point_show", "0");
        LJFF(map, liveGoodsShelvesCard);
        C2343121Gh1.LJ(uniqueKey, map);
        if (!C2342311Gfi.LJI()) {
            if (Intrinsics.areEqual(fromPosition, "button")) {
                str3 = "c7378.d2786";
            } else {
                str3 = "c7378.d1113";
            }
            C1015900cQz c1015900cQz = new C1015900cQz(str3, Boolean.TRUE);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null) {
                str4 = liveGoodsShelvesViewModelDl1.z;
            } else {
                str4 = null;
            }
            c1015900cQz.LIZIZ = str4;
            c1015900cQz.LIZJ.setAddBtmChain(true);
            C1015870cQw.LIZJ(map, c1015900cQz);
        }
        if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != null) {
            map.putAll(extraMap);
        }
        C2343041Ggt.LIZJ(uniqueKey, "mp_click", liveGoodsShelvesCard, isPoiShow, fromPosition);
        C2340401Gcd.LIZ("live_life_project_click_card", map, true);
        if (Intrinsics.areEqual(fromPosition, "button")) {
            LiveLocalLifeUtil.LJ();
            C19FC.LIZ.LIZJ("live_life_project_click_card", "landing_page", null);
        }
    }
}
