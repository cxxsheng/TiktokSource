package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.model.GroupPurchaseCardNearStoreInfo;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ggl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342961Ggl {
    public static String LIZJ(String str, C2341321Ge7 c2341321Ge7, Map map, String str2, Map map2) throws JSONException {
        Map<String, Object> mapLJIIJ;
        String strLJIILLIIL;
        C2343141Gh3 c2343141Gh3LIZ;
        String deliveryTime;
        boolean z;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        MutableLiveData<C1FAP> mutableLiveData;
        C1FAP value;
        Map linkedHashMap;
        C2343141Gh3 c2343141Gh3LIZ2;
        GroupPurchaseCardNearStoreInfo groupPurchaseCardNearStoreInfoLJJIFFI;
        C2343141Gh3 c2343141Gh3LIZ3;
        C2343141Gh3 c2343141Gh3LIZ4;
        C2341021Gdd c2341021GddFl1 = null;
        if (c2341321Ge7 != null && (c2343141Gh3LIZ4 = c2341321Ge7.LIZ()) != null) {
            mapLJIIJ = c2343141Gh3LIZ4.LJIIJ();
        } else {
            mapLJIIJ = null;
        }
        HashMap mapLIZIZ = C2340451Gci.LIZIZ(str, mapLJIIJ);
        mapLIZIZ.putAll(map);
        if (c2341321Ge7 == null || (c2343141Gh3LIZ3 = c2341321Ge7.LIZ()) == null || (strLJIILLIIL = c2343141Gh3LIZ3.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        mapLIZIZ.put("product_id", strLJIILLIIL);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(str);
        if (C2340471Gck.LIZJ(liveLocalLifeRoomInfoLIZLLL.getDeliveryStatusStart())) {
            mapLIZIZ.put("delivery_status_start", liveLocalLifeRoomInfoLIZLLL.getDeliveryStatusStart());
        }
        if (c2341321Ge7 != null) {
            c2343141Gh3LIZ = c2341321Ge7.LIZ();
        } else {
            c2343141Gh3LIZ = null;
        }
        C2343111Gh0.LIZLLL(str, c2343141Gh3LIZ, mapLIZIZ, map2);
        if (c2341321Ge7 != null && (c2343141Gh3LIZ2 = c2341321Ge7.LIZ()) != null && (groupPurchaseCardNearStoreInfoLJJIFFI = c2343141Gh3LIZ2.LJJIFFI()) != null) {
            deliveryTime = groupPurchaseCardNearStoreInfoLJJIFFI.getDeliveryTime();
        } else {
            deliveryTime = null;
        }
        boolean z2 = false;
        if (deliveryTime != null && deliveryTime.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                mapLIZIZ.put("live_delivery_time", String.valueOf(Integer.parseInt(deliveryTime) * 60 * 1000));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.car.liv418", "geses", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (Intrinsics.areEqual(str2, "dsl") && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str)) != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.LIZLLL != null) {
                z2 = true;
            }
            if (z2) {
                linkedHashMap = value.LJ;
            } else {
                linkedHashMap = new LinkedHashMap();
            }
            if (linkedHashMap != null) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    mapLIZIZ.put(entry.getKey(), entry.getValue());
                }
            }
        }
        String strLIZ = C2340451Gci.LIZ(mapLIZIZ);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(str);
        if (liveLocalLifeViewModelLIZ2 != null) {
            c2341021GddFl1 = liveLocalLifeViewModelLIZ2.fl1();
        }
        if (c2341021GddFl1 != null) {
            String str3 = c2341021GddFl1.LJFF;
            if (str3 != null) {
                C2340451Gci.LIZLLL(str3);
            }
            c2341021GddFl1.LJFF = strLIZ;
        }
        return strLIZ;
    }

    public static void LIZIZ(String uniqueKey, C2341321Ge7 c2341321Ge7, C2341301Ge5 c2341301Ge5, String eventFrom, Map map, boolean z, String str) throws JSONException {
        C2343141Gh3 c2343141Gh3LIZ;
        String strLJIILLIIL;
        String str2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        String strLIZLLL;
        String strLJIILLIIL2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(uniqueKey);
        if (fragmentActivityLIZ != null && c2341321Ge7 != null && (c2343141Gh3LIZ = c2341321Ge7.LIZ()) != null) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click card with lynxurl = ");
            String strLJIJJLI = c2343141Gh3LIZ.LJIJJLI();
            String str3 = "";
            if (strLJIJJLI == null) {
                strLJIJJLI = "";
            }
            sb.append(strLJIJJLI);
            sb.append(", with weburl = ");
            String strLJJIL = c2343141Gh3LIZ.LJJIL();
            if (strLJJIL == null) {
                strLJJIL = "";
            }
            sb.append(strLJJIL);
            interfaceC1912620zlJLJ.i("LiveLocalLifeCard", StringBuilderCache.release(sb));
            Integer numLJIJI = c2343141Gh3LIZ.LJIJI();
            String strLJ = null;
            if (numLJIJI != null && numLJIJI.intValue() == 20) {
                if (z && (liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(uniqueKey)) != null) {
                    liveLocalLifeViewModelLIZ2.pl1("open_miniapp", "");
                }
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("detail_enter_page", "livebroadcasting"), TuplesKt.to("detail_enter_method", "click_promotion_card_mini"));
                C2343141Gh3 c2343141Gh3LIZ2 = c2341321Ge7.LIZ();
                Intrinsics.checkNotNull(mapMapOf, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.String> }");
                C2343111Gh0.LIZLLL(uniqueKey, c2343141Gh3LIZ2, (HashMap) mapMapOf, map);
                String strLJJIL2 = c2343141Gh3LIZ.LJJIL();
                C2343141Gh3 c2343141Gh3LIZ3 = c2341321Ge7.LIZ();
                if (c2343141Gh3LIZ3 != null && (strLJIILLIIL2 = c2343141Gh3LIZ3.LJIILLIIL()) != null) {
                    str3 = strLJIILLIIL2;
                }
                if (c2341301Ge5 != null) {
                    strLJ = c2341301Ge5.LIZJ();
                    strLIZLLL = c2341301Ge5.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                C2343051Ggu.LJFF(uniqueKey, fragmentActivityLIZ, strLJJIL2, "live_popup_card", str3, "card", strLJ, strLIZLLL, mapMapOf);
                return;
            }
            if (z && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey)) != null) {
                String strLJIJJLI2 = c2343141Gh3LIZ.LJIJJLI();
                if (strLJIJJLI2 != null) {
                    str3 = strLJIJJLI2;
                }
                liveLocalLifeViewModelLIZ.pl1("open_goods_detail", str3);
            }
            JSONObject jSONObjectLIZIZ = C2343051Ggu.LIZIZ(c2343141Gh3LIZ.LJJIL(), c2343141Gh3LIZ.LJIILL(), c2343141Gh3LIZ.LJI());
            C2343141Gh3 c2343141Gh3LIZ4 = c2341321Ge7.LIZ();
            if (c2343141Gh3LIZ4 != null) {
                strLJIILLIIL = c2343141Gh3LIZ4.LJIILLIIL();
            } else {
                strLJIILLIIL = null;
            }
            C2343141Gh3 c2343141Gh3LIZ5 = c2341321Ge7.LIZ();
            if (c2343141Gh3LIZ5 != null) {
                strLJ = c2343141Gh3LIZ5.LJ();
            }
            C2340451Gci.LJ(uniqueKey, strLJIILLIIL, strLJ);
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("detail_enter_page", "livebroadcasting");
            if (z) {
                str2 = "click_promotion_card_preview";
            } else {
                str2 = "click_promotion_card";
            }
            pairArr[1] = TuplesKt.to("detail_enter_method", str2);
            C2340531Gcq.LIZ(C2340531Gcq.LIZ, uniqueKey, fragmentActivityLIZ, c2343141Gh3LIZ.LJIJJLI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ), LIZJ(uniqueKey, c2341321Ge7, MapsKt__MapsKt.mapOf(pairArr), eventFrom, map), false, null, null, str, z, 192);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x024e A[PHI: r18
      0x024e: PHI (r18v2 java.lang.Integer) = (r18v1 java.lang.Integer), (r18v4 java.lang.Integer) binds: [B:159:0x024a, B:128:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0257 A[PHI: r15
      0x0257: PHI (r15v6 java.lang.String) = (r15v5 java.lang.String), (r15v8 java.lang.String) binds: [B:163:0x0253, B:115:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0290 A[PHI: r15
      0x0290: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:176:0x028d, B:172:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x029f A[PHI: r5
      0x029f: PHI (r5v2 com.bytedance.locallife.live.model.GroupPurchaseFlashSale) = 
      (r5v1 com.bytedance.locallife.live.model.GroupPurchaseFlashSale)
      (r5v36 com.bytedance.locallife.live.model.GroupPurchaseFlashSale)
     binds: [B:182:0x029b, B:64:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r21, X.C2341321Ge7 r22, X.C2341301Ge5 r23, java.lang.String r24, java.util.Map r25, boolean r26, java.lang.String r27) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2342961Ggl.LIZ(java.lang.String, X.1Ge7, X.1Ge5, java.lang.String, java.util.Map, boolean, java.lang.String):void");
    }
}
