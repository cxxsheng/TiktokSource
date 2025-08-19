package com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods;

import X.AbstractC1644900snV;
import X.C0AYD;
import X.C1641980sin;
import X.C1645440soN;
import X.C1645460soP;
import X.C460901k4;
import X.C671100QDx;
import X.InterfaceC1530005s7;
import X.InterfaceC1645360soF;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.log.model.WishComboDataLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class SendGiftMethod extends BaseStatefulMethod<C1645440soN, JSONObject> {
    public final InterfaceC1530005s7 a;
    public WishComboDataLog b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        WishComboDataLog wishComboDataLog = this.b;
        if (wishComboDataLog != null) {
            wishComboDataLog.clearMap();
        }
    }

    public SendGiftMethod(InterfaceC1530005s7 interfaceC1530005s7) {
        this.a = interfaceC1530005s7;
    }

    public static void LJIIIIZZ(JSONObject jSONObject) {
        C460901k4.LIZ(jSONObject, "live_recharge_no_balanace_opt", Integer.valueOf(((Number) C671100QDx.LIZJ.getValue(null, C671100QDx.LIZ[1])).intValue()));
    }

    public final void LJIIJ(C1645440soN c1645440soN, int i) {
        Map<String, InterfaceC1645360soF> mapLJFF = C1641980sin.LJFF();
        InterfaceC1645360soF interfaceC1645360soF = mapLJFF.get(c1645440soN.LJIIIZ());
        if (interfaceC1645360soF != null) {
            interfaceC1645360soF.finish();
            TypeIntrinsics.asMutableMap(mapLJFF).remove(c1645440soN.LJIIIZ());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            LJIIIIZZ(jSONObject);
            jSONObject.put("error_code", i);
            finishWithResult(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.j.met1.sen12", "fin1com15endne", "org/json/JSONException", ProfileManager.VERSION);
            if (C1645460soP.LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("b: ");
                sb.append(e.getMessage());
                LJIIIZ(new RuntimeException(StringBuilderCache.release(sb)), null);
                return;
            }
            LJIIIZ(e, null);
        }
    }

    public final void LJIIIZ(Throwable th, List<? extends AbstractC1644900snV> list) {
        String strJoinToString$default;
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC1644900snV) it.next()).LIZ(jSONObject);
            }
        }
        LJIIIIZZ(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish: ");
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        ALogger.i("GiftTransaction", StringBuilderCache.release(sb));
        try {
            if (th instanceof ApiException) {
                jSONObject.put("error_code", ((ApiException) th).getErrorCode());
                if (th instanceof ApiServerException) {
                    jSONObject.put("error_msg", ((ApiServerException) th).getPrompt());
                }
                finishWithResult(jSONObject);
                return;
            }
            if (C1645460soP.LIZLLL()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("2: ");
                sb2.append(th.getMessage());
                finishWithFailure(new RuntimeException(StringBuilderCache.release(sb2)));
                return;
            }
            finishWithFailure(th);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.j.met1.sen12", "fin1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0244, code lost:
    
        if (r1 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0246, code lost:
    
        X.C21198317qk.LIZ(com.ss.android.ugc.aweme.R.string.__res_0x7f11af12, 0);
        LJIIIZ(new com.bytedance.android.live.base.exception.ApiException(-7), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0257, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06cf  */
    /* JADX WARN: Type inference failed for: r0v160, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v52, types: [T, com.bytedance.android.live.base.model.user.IBaseUser] */
    /* JADX WARN: Type inference failed for: r0v86, types: [com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType] */
    /* JADX WARN: Type inference failed for: r0v97, types: [com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType] */
    /* JADX WARN: Type inference failed for: r1v36, types: [T, com.bytedance.android.live.base.model.user.IBaseUserBase] */
    /* JADX WARN: Type inference failed for: r1v37, types: [T, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase] */
    /* JADX WARN: Type inference failed for: r1v38, types: [T, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUserBase] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(X.C1645440soN r56, com.bytedance.ies.web.jsbridge2.CallContext r57) {
        /*
            Method dump skipped, instructions count: 1765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.SendGiftMethod.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    public final void LJIIJJI(C1645440soN c1645440soN, ISendGiftResult iSendGiftResult, List<? extends AbstractC1644900snV> list) throws JSONException {
        int type;
        WishComboDataLog wishComboDataLog;
        HashMap<String, Long> groupCountMap;
        String strLJIIIZ;
        Long l;
        Long l2;
        try {
            JSONObject jSONObject = new JSONObject();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC1644900snV) it.next()).LIZ(jSONObject);
                }
            }
            LJIIIIZZ(jSONObject);
            jSONObject.put("error_code", 0);
            JSONArray jSONArray = new JSONArray();
            for (IGiftResultData iGiftResultData : iSendGiftResult.getGifts()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("gift_id", iGiftResultData.getGiftId());
                jSONObject2.put("group_count", iGiftResultData.getGroupCount());
                ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).findLiteGiftById(iGiftResultData.getGiftId());
                if (iLiteGiftProtocolFindLiteGiftById != null) {
                    type = iLiteGiftProtocolFindLiteGiftById.getType();
                } else {
                    type = 1;
                }
                jSONObject2.put("gift_type", type);
                long comboCount = iGiftResultData.getComboCount();
                if ((c1645440soN.LJIILIIL() == 3 || c1645440soN.LJIILIIL() == 4) && (wishComboDataLog = this.b) != null && (groupCountMap = wishComboDataLog.getGroupCountMap()) != null && (strLJIIIZ = c1645440soN.LJIIIZ()) != null) {
                    groupCountMap.put(strLJIIIZ, Long.valueOf(comboCount));
                }
                jSONObject2.put("combo_count", comboCount);
                if (iGiftResultData.getGiftBanner() != null) {
                    C0AYD giftBanner = iGiftResultData.getGiftBanner();
                    if (giftBanner != null) {
                        l = giftBanner.h;
                    } else {
                        l = null;
                    }
                    jSONObject2.put("box_count", l);
                    C0AYD giftBanner2 = iGiftResultData.getGiftBanner();
                    if (giftBanner2 != null) {
                        l2 = giftBanner2.g;
                    } else {
                        l2 = null;
                    }
                    jSONObject2.put("box_id", l2);
                }
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("result_list", jSONArray);
            finishWithResult(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.j.met1.sen12", "fin1ne", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c: ");
            sb.append(e.getMessage());
            LJIIIZ(new RuntimeException(StringBuilderCache.release(sb)), null);
        }
    }
}
