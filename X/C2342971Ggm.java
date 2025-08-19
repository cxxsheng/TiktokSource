package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseCardNearStoreInfo;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ggm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342971Ggm {
    public static String LIZJ(String str, C2341331Ge8 c2341331Ge8, Map map, String str2, Map map2) throws JSONException {
        Map<String, Object> mapLJIIJ;
        String strLJIILLIIL;
        C2343151Gh4 c2343151Gh4LIZ;
        boolean z;
        C2341011Gdc c2341011GdcFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        MutableLiveData<C1FAQ> mutableLiveData;
        C1FAQ value;
        Map linkedHashMap;
        C2343151Gh4 c2343151Gh4LIZ2;
        GroupPurchaseCardNearStoreInfo groupPurchaseCardNearStoreInfoLJJIFFI;
        C2343151Gh4 c2343151Gh4LIZ3;
        C2343151Gh4 c2343151Gh4LIZ4;
        String deliveryTime = null;
        if (c2341331Ge8 != null && (c2343151Gh4LIZ4 = c2341331Ge8.LIZ()) != null) {
            mapLJIIJ = c2343151Gh4LIZ4.LJIIJ();
        } else {
            mapLJIIJ = null;
        }
        HashMap mapLIZIZ = C2340441Gch.LIZIZ(str, mapLJIIJ);
        mapLIZIZ.putAll(map);
        if (c2341331Ge8 == null || (c2343151Gh4LIZ3 = c2341331Ge8.LIZ()) == null || (strLJIILLIIL = c2343151Gh4LIZ3.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        mapLIZIZ.put("product_id", strLJIILLIIL);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(str);
        if (C2340461Gcj.LIZJ(liveLocalLifeRoomInfoLJFF.getDeliveryStatusStart())) {
            mapLIZIZ.put("delivery_status_start", liveLocalLifeRoomInfoLJFF.getDeliveryStatusStart());
        }
        if (c2341331Ge8 != null) {
            c2343151Gh4LIZ = c2341331Ge8.LIZ();
        } else {
            c2343151Gh4LIZ = null;
        }
        C2343121Gh1.LIZLLL(str, c2343151Gh4LIZ, mapLIZIZ, map2);
        if (c2341331Ge8 != null && (c2343151Gh4LIZ2 = c2341331Ge8.LIZ()) != null && (groupPurchaseCardNearStoreInfoLJJIFFI = c2343151Gh4LIZ2.LJJIFFI()) != null) {
            deliveryTime = groupPurchaseCardNearStoreInfoLJJIFFI.getDeliveryTime();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.car.liv418", "geses", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (Intrinsics.areEqual(str2, "dsl") && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str)) != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null) {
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
        String strLIZ = C2340441Gch.LIZ(mapLIZIZ);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(str);
        if (liveLocalLifeViewModelLIZ2 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null) {
            String str3 = c2341011GdcFl1.LJFF;
            if (str3 != null) {
                C2340441Gch.LIZLLL(str3);
            }
            c2341011GdcFl1.LJFF = strLIZ;
        }
        return strLIZ;
    }

    public static void LIZIZ(String uniqueKey, C2341331Ge8 c2341331Ge8, C2341311Ge6 c2341311Ge6, String eventFrom, Map map, boolean z, String str) throws JSONException {
        C2343151Gh4 c2343151Gh4LIZ;
        String strLJIILLIIL;
        String str2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        String strLIZLLL;
        String strLJIILLIIL2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(uniqueKey);
        if (fragmentActivityLIZ != null && c2341331Ge8 != null && (c2343151Gh4LIZ = c2341331Ge8.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click card with lynxurl = ");
            String strLJIJJLI = c2343151Gh4LIZ.LJIJJLI();
            String str3 = "";
            if (strLJIJJLI == null) {
                strLJIJJLI = "";
            }
            sb.append(strLJIJJLI);
            sb.append(", with weburl = ");
            String strLJJIL = c2343151Gh4LIZ.LJJIL();
            if (strLJJIL == null) {
                strLJJIL = "";
            }
            sb.append(strLJJIL);
            ALog.i("LiveLocalLifeCard", StringBuilderCache.release(sb));
            Integer numLJIJI = c2343151Gh4LIZ.LJIJI();
            String strLJ = null;
            if (numLJIJI != null && numLJIJI.intValue() == 20) {
                if (z && (liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey)) != null) {
                    liveLocalLifeViewModelLIZ2.pl1("open_miniapp", "");
                }
                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("detail_enter_page", "livebroadcasting"), TuplesKt.to("detail_enter_method", "click_promotion_card_mini"));
                C2343151Gh4 c2343151Gh4LIZ2 = c2341331Ge8.LIZ();
                Intrinsics.checkNotNull(mapMapOf, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                C2343121Gh1.LIZLLL(uniqueKey, c2343151Gh4LIZ2, (HashMap) mapMapOf, map);
                String strLJJIL2 = c2343151Gh4LIZ.LJJIL();
                C2343151Gh4 c2343151Gh4LIZ3 = c2341331Ge8.LIZ();
                if (c2343151Gh4LIZ3 != null && (strLJIILLIIL2 = c2343151Gh4LIZ3.LJIILLIIL()) != null) {
                    str3 = strLJIILLIIL2;
                }
                if (c2341311Ge6 != null) {
                    strLJ = c2341311Ge6.LIZJ();
                    strLIZLLL = c2341311Ge6.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                C2343061Ggv.LJFF(uniqueKey, fragmentActivityLIZ, strLJJIL2, "live_popup_card", str3, "card", strLJ, strLIZLLL, mapMapOf);
                return;
            }
            if (z && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null) {
                String strLJIJJLI2 = c2343151Gh4LIZ.LJIJJLI();
                if (strLJIJJLI2 != null) {
                    str3 = strLJIJJLI2;
                }
                liveLocalLifeViewModelLIZ.pl1("open_goods_detail", str3);
            }
            JSONObject jSONObjectLIZIZ = C2343061Ggv.LIZIZ(c2343151Gh4LIZ.LJJIL(), c2343151Gh4LIZ.LJIILL(), c2343151Gh4LIZ.LJI());
            C2343151Gh4 c2343151Gh4LIZ4 = c2341331Ge8.LIZ();
            if (c2343151Gh4LIZ4 != null) {
                strLJIILLIIL = c2343151Gh4LIZ4.LJIILLIIL();
            } else {
                strLJIILLIIL = null;
            }
            C2343151Gh4 c2343151Gh4LIZ5 = c2341331Ge8.LIZ();
            if (c2343151Gh4LIZ5 != null) {
                strLJ = c2343151Gh4LIZ5.LJ();
            }
            C2340441Gch.LJ(uniqueKey, strLJIILLIIL, strLJ);
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("detail_enter_page", "livebroadcasting");
            if (z) {
                str2 = "click_promotion_card_preview";
            } else {
                str2 = "click_promotion_card";
            }
            pairArr[1] = TuplesKt.to("detail_enter_method", str2);
            C2340541Gcr.LIZ(C2340541Gcr.LIZ, uniqueKey, fragmentActivityLIZ, c2343151Gh4LIZ.LJIJJLI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ), LIZJ(uniqueKey, c2341331Ge8, MapsKt__MapsKt.mapOf(pairArr), eventFrom, map), false, null, null, str, z, 192);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023d A[PHI: r18
      0x023d: PHI (r18v2 java.lang.Integer) = (r18v1 java.lang.Integer), (r18v4 java.lang.Integer) binds: [B:156:0x0239, B:128:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0246 A[PHI: r15
      0x0246: PHI (r15v6 java.lang.String) = (r15v5 java.lang.String), (r15v8 java.lang.String) binds: [B:160:0x0242, B:115:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x027f A[PHI: r15
      0x027f: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:173:0x027c, B:169:0x025d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x028e A[PHI: r5
      0x028e: PHI (r5v2 com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale) = 
      (r5v1 com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale)
      (r5v32 com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale)
     binds: [B:179:0x028a, B:64:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r21, X.C2341331Ge8 r22, X.C2341311Ge6 r23, java.lang.String r24, java.util.Map r25, boolean r26, java.lang.String r27) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2342971Ggm.LIZ(java.lang.String, X.1Ge8, X.1Ge6, java.lang.String, java.util.Map, boolean, java.lang.String):void");
    }
}
