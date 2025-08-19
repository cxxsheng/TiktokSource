package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21168217lt {
    public static void LIZIZ(JSONObject jSONObject, DetailChargeDeal detailChargeDeal) throws JSONException {
        try {
            jSONObject.put("authorid", detailChargeDeal.getOwnerUserId());
            jSONObject.put("roomid", detailChargeDeal.getIdStr());
            jSONObject.put("live_type", detailChargeDeal.getLiveType());
            jSONObject.put("function_type", detailChargeDeal.getFunctionType());
            jSONObject.put("promotion_source", detailChargeDeal.getExtra().get("promotion_source"));
            jSONObject.put("promotion_id", detailChargeDeal.getExtra().get("promotion_id"));
            jSONObject.put("create_pay_type", detailChargeDeal.getExtra().get("create_pay_type"));
            jSONObject.put("caijing_pay_params", detailChargeDeal.getExtra().get("caijing_pay_params"));
            jSONObject.put("sdk_version", detailChargeDeal.getExtra().get("sdk_version"));
            if (detailChargeDeal.getExtra().get("live_pk") != null) {
                jSONObject.put("live_pk", Integer.valueOf(detailChargeDeal.getExtra().get("live_pk")));
            }
            if (detailChargeDeal.getExtra().get("roomid") != null) {
                jSONObject.put("roomid", detailChargeDeal.getExtra().get("roomid"));
            }
            if (detailChargeDeal.getChargeOrderBusinessScene() != -1) {
                jSONObject.put("business_scene", detailChargeDeal.getChargeOrderBusinessScene());
            }
            if (detailChargeDeal.getExtra().get("accept_recharge_agreement") != null) {
                jSONObject.put("accept_recharge_agreement", Integer.valueOf(detailChargeDeal.getExtra().get("accept_recharge_agreement")));
            }
            if (detailChargeDeal.getExtra().get("cj_extra") != null) {
                jSONObject.put("cj_extra", detailChargeDeal.getExtra().get("cj_extra"));
            }
            if (detailChargeDeal.getExtraMap() != null) {
                try {
                    for (Map.Entry<String, String> entry : detailChargeDeal.getExtraMap().entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pay1.wal2", "pucompint7ex", "java/lang/Exception", ProfileManager.VERSION);
                    new StringBuilder();
                    ALogger.e("WalletPay", O.C("charge deal extra map something wrong!", e.getMessage()));
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.wal.pay1.wal2", "pucompint7ex", "org/json/JSONException", ProfileManager.VERSION);
            C20878916gK.LIZIZ("wallet_pay_alog_tag", "putCommonParamsIntoExtra", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final android.app.Activity r34, final X.InterfaceC21187917p4 r35, final com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21168217lt.LIZ(android.app.Activity, X.17p4, com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal):void");
    }
}
