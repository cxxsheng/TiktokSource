package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.locallife.live.goodsshelves.bean.DisplayControl;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.bytedance.locallife.live.goodsshelves.bean.MemberInfo;
import com.bytedance.locallife.live.goodsshelves.bean.PoiInfo;
import com.bytedance.locallife.live.goodsshelves.bean.TicketInfo;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.GroupPurchaseFlashSale;
import com.bytedance.locallife.live.model.GroupPurchaseMinusSale;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343111Gh0 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LJIIJ() {
        return (C2339871Gbm.LIZIZ * 1000) + (System.currentTimeMillis() - C2339871Gbm.LIZ);
    }

    @JvmStatic
    public static final int LJIILLIIL() {
        return (int) (C1555340qT3.LIZ() * LJIILL());
    }

    @JvmStatic
    public static final int LJIILIIL() {
        return ((int) (C1555340qT3.LIZ() * LJIILL())) + DuxUnitExtensionKt.dp2px(70);
    }

    @JvmStatic
    public static final float LJIILL() {
        int iIntValue;
        C959910ayg c959910aygLJJJI;
        Integer numLIZ;
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF != null && (c959910aygLJJJI = c2343681GhvLJFF.LJJJI()) != null && (numLIZ = c959910aygLJJJI.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 75;
        }
        return iIntValue / 100;
    }

    @JvmStatic
    public static final int LJIIL() {
        int dimensionPixelSize;
        int iLIZ = C1555340qT3.LIZ();
        int i = (int) (iLIZ * 0.9d);
        int iDp2px = DuxUnitExtensionKt.dp2px(36);
        int iDp2px2 = DuxUnitExtensionKt.dp2px(34);
        Resources resources = LiveLifeSaaSUtil.LIZ().getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        int dimensionPixelSize2 = 0;
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        int i2 = iLIZ - dimensionPixelSize;
        Context contextLIZ = LiveLifeSaaSUtil.LIZ();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(contextLIZ.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0) {
            dimensionPixelSize2 = contextLIZ.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
        }
        int i3 = i2 - dimensionPixelSize2;
        if (i3 > i + iDp2px2) {
            return i + iDp2px + iDp2px2;
        }
        return (i3 + iDp2px) - DuxUnitExtensionKt.dp2px(4);
    }

    @JvmStatic
    public static final boolean LJIJJ(LiveLocalLifeCardData liveLocalLifeCardData) {
        GroupPurchaseFlashSale flashSale;
        if ((liveLocalLifeCardData != null && (flashSale = liveLocalLifeCardData.getFlashSale()) != null && flashSale.getNeedWarmUp()) || LJIJ(liveLocalLifeCardData)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIJI(GroupPurchaseFlashSale groupPurchaseFlashSale) {
        long jLongValue;
        Long lLIZIZ;
        Long lLIZIZ2;
        if (groupPurchaseFlashSale != null) {
            String startTime = groupPurchaseFlashSale.getStartTime();
            long jLongValue2 = 0;
            if (startTime != null && (lLIZIZ2 = C2238771Cd6.LIZIZ(startTime, "ShelvesUtil#startTime", 3)) != null) {
                jLongValue = lLIZIZ2.longValue();
            } else {
                jLongValue = 0;
            }
            long j = C2339871Gbm.LIZIZ;
            if (jLongValue <= j) {
                String endTime = groupPurchaseFlashSale.getEndTime();
                if (endTime != null && (lLIZIZ = C2238771Cd6.LIZIZ(endTime, "ShelvesUtil#endTime", 3)) != null) {
                    jLongValue2 = lLIZIZ.longValue();
                }
                if (j <= jLongValue2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIJJLI(LiveLocalLifeCardData liveLocalLifeCardData) {
        long jLongValue;
        long j;
        Long soldStartTime;
        long jLongValue2 = 0;
        if (liveLocalLifeCardData != null && (soldStartTime = liveLocalLifeCardData.getSoldStartTime()) != null) {
            jLongValue = soldStartTime.longValue();
        } else {
            jLongValue = 0;
            if (liveLocalLifeCardData != null) {
            }
            j = C2339871Gbm.LIZIZ;
            if (jLongValue > j && j <= jLongValue2) {
                return true;
            }
        }
        Long soldEndTime = liveLocalLifeCardData.getSoldEndTime();
        if (soldEndTime != null) {
            jLongValue2 = soldEndTime.longValue();
        }
        j = C2339871Gbm.LIZIZ;
        return jLongValue > j ? false : false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIILJJIL(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r7) {
        /*
            java.lang.String r0 = "liveGoodsShelvesResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardBanner r6 = r7.getCard_banner()
            java.util.Map r4 = r7.getLynx_topbar_data()
            r5 = 0
            if (r6 == 0) goto L72
            int r1 = r6.getUserLocateScene()
            if (r1 == 0) goto L72
            r0 = 2
            if (r1 == r0) goto L72
            r3 = 0
        L1a:
            r2 = 0
            if (r4 == 0) goto L70
            java.lang.String r0 = "poi_province"
            java.lang.Object r1 = r4.get(r0)
        L23:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L6e
            java.lang.String r1 = (java.lang.String) r1
        L29:
            if (r6 == 0) goto L6c
            java.lang.String r0 = r6.getPoiCity()
        L2f:
            boolean r0 = X.C2340471Gck.LIZJ(r0)
            if (r0 != 0) goto L6a
            boolean r0 = X.C2340471Gck.LIZJ(r1)
            if (r0 != 0) goto L6a
            r1 = 0
        L3c:
            if (r6 == 0) goto L68
            java.lang.String r0 = r6.getPoiDistrict()
        L42:
            boolean r0 = X.C2340471Gck.LIZJ(r0)
            if (r0 != 0) goto L54
            if (r6 == 0) goto L66
            java.lang.String r0 = r6.getPoiTown()
        L4e:
            boolean r0 = X.C2340471Gck.LIZJ(r0)
            if (r0 == 0) goto L55
        L54:
            r5 = 1
        L55:
            if (r4 == 0) goto L5d
            java.lang.String r0 = "poi_detail_address"
            java.lang.Object r2 = r4.get(r0)
        L5d:
            boolean r0 = r2 instanceof java.lang.String
            if (r3 == 0) goto L74
            if (r1 == 0) goto L74
            java.lang.String r0 = "1"
            return r0
        L66:
            r0 = r2
            goto L4e
        L68:
            r0 = r2
            goto L42
        L6a:
            r1 = 1
            goto L3c
        L6c:
            r0 = r2
            goto L2f
        L6e:
            r1 = r2
            goto L29
        L70:
            r1 = r2
            goto L23
        L72:
            r3 = 1
            goto L1a
        L74:
            if (r5 == 0) goto L79
            java.lang.String r0 = "2"
            return r0
        L79:
            java.lang.String r0 = "0"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343111Gh0.LJIILJJIL(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse):java.lang.String");
    }

    @JvmStatic
    public static final boolean LJIJ(LiveLocalLifeCardData liveLocalLifeCardData) {
        long jLongValue;
        String endTime;
        Long lLIZIZ;
        String startTime;
        Long lLIZIZ2;
        if (liveLocalLifeCardData != null && liveLocalLifeCardData.getFlashSale() != null) {
            GroupPurchaseFlashSale flashSale = liveLocalLifeCardData.getFlashSale();
            long jLongValue2 = 0;
            if (flashSale != null && (startTime = flashSale.getStartTime()) != null && (lLIZIZ2 = C2238771Cd6.LIZIZ(startTime, "ShelvesUtil#startTime", 3)) != null) {
                jLongValue = lLIZIZ2.longValue();
            } else {
                jLongValue = 0;
            }
            long j = C2339871Gbm.LIZIZ;
            if (jLongValue <= j) {
                GroupPurchaseFlashSale flashSale2 = liveLocalLifeCardData.getFlashSale();
                if (flashSale2 != null && (endTime = flashSale2.getEndTime()) != null && (lLIZIZ = C2238771Cd6.LIZIZ(endTime, "ShelvesUtil#endTime", 3)) != null) {
                    jLongValue2 = lLIZIZ.longValue();
                }
                if (j <= jLongValue2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final int LJIIIZ(ViewGroup layout) {
        List<View> listEmptyList;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int marginStart;
        int marginEnd;
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (layout instanceof ViewGroup) {
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, layout.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(layout.getChildAt(((IntIterator) it).nextInt()));
            }
            listEmptyList = CollectionsKt___CollectionsKt.toList(arrayList);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i2 = 0;
        for (View view : listEmptyList) {
            if (view.getVisibility() != 8) {
                int measuredWidth = view.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    if (marginLayoutParams.getMarginStart() == 0) {
                        marginStart = marginLayoutParams.leftMargin;
                    } else {
                        marginStart = marginLayoutParams.getMarginStart();
                    }
                    if (marginLayoutParams.getMarginEnd() == 0) {
                        marginEnd = marginLayoutParams.rightMargin;
                    } else {
                        marginEnd = marginLayoutParams.getMarginEnd();
                    }
                    i = marginStart + marginEnd;
                } else {
                    i = 0;
                }
                i2 += measuredWidth + i;
            }
        }
        return i2;
    }

    @JvmStatic
    public static final String LJIL(String schema) throws JSONException {
        String queryParameter;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            if (StringsKt__StringsJVMKt.startsWith$default(schema, "aweme://webview_popup", false, 2, null)) {
                String queryParameter2 = uri.getQueryParameter("url");
                if (queryParameter2 != null) {
                    UrlBuilder urlBuilder = new UrlBuilder(Uri.decode(queryParameter2));
                    urlBuilder.addParam("enter_from", "livebroadcasting");
                    urlBuilder.addParam("entrance_type", "icon");
                    urlBuilder.addParam("enter_method", "click_icon");
                    String string = C5795027q.LIZ(uri, CollectionsKt__CollectionsJVMKt.listOf("url")).buildUpon().appendQueryParameter("url", urlBuilder.build()).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "resultUri.buildUpon().ap…alUrl).build().toString()");
                    return string;
                }
            } else if (StringsKt__StringsJVMKt.startsWith$default(schema, "aweme://lynxview_popup", false, 2, null) && (queryParameter = uri.getQueryParameter("querys")) != null) {
                JSONObject jSONObject = new JSONObject(queryParameter);
                jSONObject.put("enter_from", "livebroadcasting");
                jSONObject.put("entrance_type", "icon");
                jSONObject.put("enter_method", "click_icon");
                String string2 = C5795027q.LIZ(uri, CollectionsKt__CollectionsJVMKt.listOf("querys")).buildUpon().appendQueryParameter("querys", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "resultUri.buildUpon().ap…ing()).build().toString()");
                return string2;
            }
            return schema;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv289", "splmem1sc", "java/lang/Exception", ProfileManager.VERSION);
            return schema;
        }
    }

    public static void LJ(String uniqueKey, Map map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(map, "map");
        LJI(uniqueKey, TypeIntrinsics.asMutableMap(map));
    }

    @JvmStatic
    public static final String LJIIZILJ(LiveGoodsShelvesCard liveGoodsShelvesCard, int i) {
        if (liveGoodsShelvesCard != null && liveGoodsShelvesCard.is_showing() && i == 1 && liveGoodsShelvesCard.is_showing()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LIZIZ(LiveLocalLifeRoomInfo liveLocalLifeRoomInfo, JSONObject jSONObject) throws JSONException {
        Map<String, Object> mapLIZLLL = C02MG.LIZLLL(liveLocalLifeRoomInfo.getLogInfoV2(), "life_extra_info");
        if (mapLIZLLL != null) {
            for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!jSONObject.has(key)) {
                    jSONObject.put(key, value);
                }
            }
        }
    }

    public static void LJI(String uniqueKey, Map map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(uniqueKey, jSONObject);
        jSONObjectLJIIIIZZ.put("live_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(uniqueKey);
        LIZIZ(liveLocalLifeRoomInfoLIZLLL, jSONObjectLJIIIIZZ);
        if (!TextUtils.isEmpty(liveLocalLifeRoomInfoLIZLLL.getFeedRespFrom())) {
            jSONObjectLJIIIIZZ.put("resp_from", liveLocalLifeRoomInfoLIZLLL.getFeedRespFrom());
        }
        map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ));
    }

    @JvmStatic
    public static final String LJIIJJI(String uniqueKey, Context context) {
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && liveGoodsShelvesViewModelDl1.C) {
            return "click_shelf_card_preview";
        }
        return "click_shelf_card";
    }

    public static void LJII(LiveGoodsShelvesCard liveGoodsShelvesCard, HashMap map) {
        LiveLocalLifeCardData card_data;
        PoiInfo poi;
        String poiId;
        PoiInfo poi2;
        String userDistance;
        PoiInfo poi3;
        Intrinsics.checkNotNullParameter(map, "map");
        if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (poi = card_data.getPoi()) != null && poi.getUserLocateScene() == 1) {
            LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
            String str = "";
            if (card_data2 == null || (poi3 = card_data2.getPoi()) == null || (poiId = poi3.getPoiId()) == null) {
                poiId = "";
            }
            map.put("nearest_poi", poiId);
            LiveLocalLifeCardData card_data3 = liveGoodsShelvesCard.getCard_data();
            if (card_data3 != null && (poi2 = card_data3.getPoi()) != null && (userDistance = poi2.getUserDistance()) != null) {
                str = userDistance;
            }
            map.put("nearest_distance", str);
        }
    }

    public static JSONObject LJIIIIZZ(String str, JSONObject jSONObject) throws JSONException {
        Bundle liveLocalRoomInfo;
        ILiveLocalLifeService iLiveLocalLifeService;
        boolean z;
        FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(str);
        if (fragmentActivityLIZ != null) {
            ILiveService liveService = TTLiveService.getLiveService();
            String string = null;
            if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str);
                if (liveLocalLifeViewModelLIZ != null) {
                    z = liveLocalLifeViewModelLIZ.l;
                } else {
                    z = false;
                }
                liveLocalRoomInfo = iLiveLocalLifeService.getLiveLocalRoomInfo(fragmentActivityLIZ, str, z);
            } else {
                liveLocalRoomInfo = null;
            }
            if (liveLocalRoomInfo != null) {
                string = liveLocalRoomInfo.getString("extra_params");
            }
            if (C2340471Gck.LIZJ(string)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(string);
                    String strOptString = jSONObject2.optString("show_status");
                    String strOptString2 = jSONObject2.optString("is_local_liveroom");
                    jSONObject.put("show_status", strOptString);
                    jSONObject.put("is_local_liveroom", strOptString2);
                    return new JSONObject(jSONObject2.optString("life_extra_info", "{}"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv289", "apoient1p", "java/lang/Exception", ProfileManager.VERSION);
                    LiveLifeSaaSUtil.LJ().e("add poi entry params failed", e);
                }
            }
        }
        return new JSONObject();
    }

    public static void LIZ(LiveGoodsShelvesCard liveGoodsShelvesCard, HashMap map, String str, boolean z) {
        int iIntValue;
        Integer numIsCouponProduct;
        String str2;
        String ticketMerchantId;
        String couponType;
        String launchId;
        String assignRecordId;
        List<TicketInfo> tickets;
        TicketInfo ticketInfo;
        List<TicketInfo> tickets2;
        TicketInfo ticketInfo2;
        List<TicketInfo> tickets3;
        TicketInfo ticketInfo3;
        List<TicketInfo> tickets4;
        TicketInfo ticketInfo4;
        DisplayControl displayControl;
        List<TicketInfo> tickets5;
        TicketInfo ticketInfo5;
        Integer couponStatus;
        Intrinsics.checkNotNullParameter(map, "map");
        if (liveGoodsShelvesCard != null) {
            LiveLocalLifeCardData card_data = liveGoodsShelvesCard.getCard_data();
            if (card_data != null && (tickets5 = card_data.getTickets()) != null && (ticketInfo5 = tickets5.get(0)) != null && (couponStatus = ticketInfo5.getCouponStatus()) != null) {
                iIntValue = couponStatus.intValue();
            } else {
                iIntValue = 3;
            }
            LiveLocalLifeCardData card_data2 = liveGoodsShelvesCard.getCard_data();
            if (card_data2 != null && (displayControl = card_data2.getDisplayControl()) != null) {
                numIsCouponProduct = displayControl.isCouponProduct();
            } else {
                numIsCouponProduct = null;
            }
            map.put("is_coupon_product", String.valueOf(numIsCouponProduct));
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    str2 = "no_coupon";
                } else {
                    str2 = "received";
                }
            } else {
                str2 = "pending";
            }
            map.put("coupon_status", str2);
            LiveLocalLifeCardData card_data3 = liveGoodsShelvesCard.getCard_data();
            if (card_data3 == null || (tickets4 = card_data3.getTickets()) == null || (ticketInfo4 = tickets4.get(0)) == null || (ticketMerchantId = ticketInfo4.getTicketMerchantId()) == null) {
                ticketMerchantId = "";
            }
            map.put("coupon_id", ticketMerchantId);
            LiveLocalLifeCardData card_data4 = liveGoodsShelvesCard.getCard_data();
            if (card_data4 == null || (tickets3 = card_data4.getTickets()) == null || (ticketInfo3 = tickets3.get(0)) == null || (couponType = ticketInfo3.getCouponType()) == null) {
                couponType = "null";
            }
            map.put("coupon_type", couponType);
            LiveLocalLifeCardData card_data5 = liveGoodsShelvesCard.getCard_data();
            if (card_data5 == null || (tickets2 = card_data5.getTickets()) == null || (ticketInfo2 = tickets2.get(0)) == null || (launchId = ticketInfo2.getLaunchId()) == null) {
                launchId = "";
            }
            map.put("launch_id", launchId);
            LiveLocalLifeCardData card_data6 = liveGoodsShelvesCard.getCard_data();
            if (card_data6 == null || (tickets = card_data6.getTickets()) == null || (ticketInfo = tickets.get(0)) == null || (assignRecordId = ticketInfo.getAssignRecordId()) == null) {
                assignRecordId = "";
            }
            map.put("assign_record_id", assignRecordId);
            CharSequence charSequence = (CharSequence) map.get("coupon_id");
            if (charSequence != null && charSequence.length() != 0) {
                if (z && iIntValue != 2) {
                    map.put("coupon_position", "");
                } else if (Intrinsics.areEqual(str, "icon")) {
                    map.put("coupon_position", "life_shelf");
                } else {
                    if (!Intrinsics.areEqual(str, "coupon")) {
                        return;
                    }
                    map.put("coupon_position", "entry_coupon");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r0.getLeftQuantity() != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0168, code lost:
    
        if (r11.LJJIJIIJI() == 0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r10, X.C2343141Gh3 r11, java.util.HashMap r12, java.util.Map r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2343111Gh0.LIZLLL(java.lang.String, X.1Gh3, java.util.HashMap, java.util.Map):void");
    }

    public static void LIZJ(String uniqueKey, LiveGoodsShelvesCard liveGoodsShelvesCard, HashMap map, C1GSS c1gss, int i, String isExplainStatus, Map map2) {
        LiveLocalLifeCardData card_data;
        Object obj;
        Object obj2;
        Object obj3;
        LiveLocalLifeCardData card_data2;
        Long stock;
        String str;
        String str2;
        Object obj4;
        MemberInfo memberInfo;
        Object obj5;
        Object obj6;
        GroupPurchaseMinusSale minusSale;
        LiveLocalLifeCardData card_data3;
        GroupPurchaseMinusSale minusSale2;
        String saleId;
        Long stock2;
        GroupPurchaseFlashSale flashSale;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(isExplainStatus, "isExplainStatus");
        JSONObject jSONObject = new JSONObject();
        LiveLocalLifeCardData card_data4 = null;
        if (liveGoodsShelvesCard != null) {
            card_data = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data = null;
        }
        boolean zLJIJ = LJIJ(card_data);
        String str3 = ProfileManager.VERSION;
        if (!zLJIJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_seckill_status", obj);
        if (c1gss == null || !Intrinsics.areEqual((Object) c1gss.LIZIZ, (Object) 2)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        jSONObject.put("is_coupon_product", obj2);
        if (c1gss == null || !Intrinsics.areEqual((Object) c1gss.LIZIZ, (Object) 3)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        jSONObject.put("is_member_product", obj3);
        if (liveGoodsShelvesCard != null) {
            card_data2 = liveGoodsShelvesCard.getCard_data();
        } else {
            card_data2 = null;
        }
        if (!LJIJ(card_data2) ? !(card_data2 == null || (stock = card_data2.getStock()) == null || stock.longValue() != 0) : !(card_data2 == null || (((stock2 = card_data2.getStock()) == null || stock2.longValue() != 0) && ((flashSale = card_data2.getFlashSale()) == null || flashSale.getLeftQuantity() != 0)))) {
            str = ProfileManager.VERSION;
        } else {
            if (liveGoodsShelvesCard != null) {
                card_data4 = liveGoodsShelvesCard.getCard_data();
            }
            if (LJIJJLI(card_data4)) {
                str = "0";
            } else {
                str = "2";
            }
        }
        jSONObject.put("product_stock_type", str);
        jSONObject.put("is_explain_status", isExplainStatus);
        if (i == 2) {
            str2 = "nearby";
        } else {
            str2 = "all";
        }
        jSONObject.put("tab_name", str2);
        if (liveGoodsShelvesCard == null || (card_data3 = liveGoodsShelvesCard.getCard_data()) == null || (minusSale2 = card_data3.getMinusSale()) == null || (saleId = minusSale2.getSaleId()) == null || saleId.length() == 0) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        jSONObject.put("minus_exclusive_status", obj4);
        JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(uniqueKey, jSONObject);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(uniqueKey);
        LIZIZ(liveLocalLifeRoomInfoLIZLLL, jSONObjectLJIIIIZZ);
        jSONObjectLJIIIIZZ.put("live_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (liveGoodsShelvesCard != null) {
            LiveLocalLifeCardData card_data5 = liveGoodsShelvesCard.getCard_data();
            if (card_data5 != null && (minusSale = card_data5.getMinusSale()) != null) {
                String taskId = minusSale.getTaskId();
                if (taskId != null && taskId.length() != 0) {
                    jSONObjectLJIIIIZZ.put("alliance_task_id", minusSale.getTaskId());
                }
                String minusActivityId = minusSale.getMinusActivityId();
                if (minusActivityId != null && minusActivityId.length() != 0) {
                    jSONObjectLJIIIIZZ.put("minus_activity_id", minusSale.getMinusActivityId());
                }
            }
            LiveLocalLifeCardData card_data6 = liveGoodsShelvesCard.getCard_data();
            if (card_data6 != null && (memberInfo = card_data6.getMemberInfo()) != null) {
                Boolean boolIsMember = memberInfo.isMember();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolIsMember, bool)) {
                    obj5 = "0";
                } else {
                    obj5 = ProfileManager.VERSION;
                }
                jSONObjectLJIIIIZZ.put("is_member", obj5);
                if (!Intrinsics.areEqual(memberInfo.isMemberExclusive(), bool)) {
                    obj6 = "0";
                } else {
                    obj6 = ProfileManager.VERSION;
                }
                jSONObjectLJIIIIZZ.put("is_member_exclusive", obj6);
                if (!Intrinsics.areEqual(memberInfo.getHasMemberPrice(), bool)) {
                    str3 = "0";
                }
                jSONObjectLJIIIIZZ.put("has_member_price", str3);
                jSONObjectLJIIIIZZ.put("show_price_type", memberInfo.getShowPriceType());
            }
        }
        if (!TextUtils.isEmpty(liveLocalLifeRoomInfoLIZLLL.getFeedRespFrom())) {
            jSONObjectLJIIIIZZ.put("resp_from", liveLocalLifeRoomInfoLIZLLL.getFeedRespFrom());
        }
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                jSONObjectLJIIIIZZ.put((String) entry.getKey(), entry.getValue());
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "lifeExtraInfo.toString()");
        map.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
