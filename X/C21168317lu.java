package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.live.wallet.model.PayChannel;
import com.bytedance.android.live.wallet.monitor.WalletMonitorEvent;
import com.bytedance.android.live.wallet.monitor.WalletMonitorService;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import com.bytedance.common.profilesdk.ProfileManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.17lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21168317lu {
    public final InterfaceC21187917p4 LIZ;
    public String LIZIZ;
    public final DetailChargeDeal LIZJ;
    public final WeakReference<Activity> LIZLLL;
    public PayChannel LJ = PayChannel.UNKNOWN;
    public final boolean LJFF;

    public final HashMap<String, String> LIZLLL() {
        boolean z;
        String str;
        String str2;
        HashMap<String, String> map = new HashMap<>();
        map.put("money", String.valueOf(this.LIZJ.getTotalDiamond()));
        map.put("charge_scene", this.LIZJ.getChargeScene());
        map.put("request_page", this.LIZJ.getRequestPage());
        map.put("charge_reason", this.LIZJ.getChargeReason());
        map.put("charge_style", this.LIZJ.getChargeStyle());
        map.put("diamond_id", String.valueOf(this.LIZJ.getDiamondId()));
        String str3 = "0";
        map.put("open_fast_pay_opt", "0");
        DetailChargeDeal detailChargeDeal = this.LIZJ;
        if (detailChargeDeal.getShowFastPay() && detailChargeDeal.getRechargeDialogHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_fast_pay", str);
        if (this.LIZJ.getOpenCombinePay()) {
            if (!this.LIZJ.getSelectCombinePay()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map.put("if_deduction", str2);
            map.put("deduction_amt", String.valueOf(this.LIZJ.getCombineAmount() / 10));
        }
        if (this.LIZJ.isFirstCharge()) {
            str3 = ProfileManager.VERSION;
        }
        map.put("is_first_recharge", str3);
        HashMap<String, String> extra = this.LIZJ.getExtra();
        if (extra != null) {
            for (String str4 : extra.keySet()) {
                if (str4 != null) {
                    String string = str4.toString();
                    if (!TextUtils.isEmpty(extra.get(string))) {
                        map.put(string, extra.get(string));
                    }
                }
            }
        }
        if (TextUtils.isEmpty(map.get("event_module"))) {
            if (this.LIZJ.getCustomPrice() != 0) {
                map.put("event_module", "customized");
            } else {
                map.put("event_module", "official");
            }
        }
        if (this.LIZJ.getCustomPrice() != 0) {
            map.put("money_paid", String.valueOf(this.LIZJ.getCustomPrice()));
            return map;
        }
        map.put("money_paid", String.valueOf(this.LIZJ.getPrice()));
        return map;
    }

    public final void LIZIZ(HashMap<String, String> map) {
        String str;
        Activity activity = this.LIZLLL.get();
        if (activity != null && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if (activity.getResources().getConfiguration().orientation == 1) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
        }
    }

    public final HashMap<String, Object> LIZJ(String str) {
        HashMap<String, Object> map = new HashMap<>();
        for (Map.Entry<String, String> entry : LIZLLL().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        map.put("recharge_style", "use_walletpay");
        map.put("status_msg", str);
        return map;
    }

    public void onCallEvent(String str, Map<String, String> map) {
        HashMap<String, String> mapLIZLLL = LIZLLL();
        HashMap<String, Object> mapLIZJ = LIZJ("cj_on_callevent");
        mapLIZJ.put("action", str);
        C20878916gK.LJFF("wallet_pay_alog_tag", mapLIZJ);
        mapLIZLLL.put("action", str);
        C21063217Nz.LIZ("livesdk_ttlive_rd_cj_call_event", mapLIZLLL);
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.equals(str, "wallet_cashier_confirm_click")) {
            mapLIZLLL.put("pay_method", C21169117m2.LJ(map.get("method")));
            LIZIZ(mapLIZLLL);
            C21168817lz.LIZLLL(true, WalletMonitorEvent.WALLET_PAY_CLICK, mapLIZJ, null);
            C21063217Nz.LIZ("livesdk_recharge_pay", mapLIZLLL);
        } else if (TextUtils.equals(str, "wallet_cashier_imp")) {
            C21063217Nz.LIZ("livesdk_check_out_show", mapLIZLLL);
            C21168817lz.LIZLLL(true, WalletMonitorEvent.WALLET_PAY_CASH_SHOW, mapLIZJ, null);
        } else {
            C21168817lz.LIZJ(WalletMonitorService.WALLET_CJ_ON_CALLEVENT, mapLIZJ, null);
        }
        C21063217Nz.LIZIZ(str, map);
    }

    public C21168317lu(Activity activity, C21171117mM c21171117mM, DetailChargeDeal detailChargeDeal) {
        if (detailChargeDeal.getExtra() != null && ProfileManager.VERSION.equals(detailChargeDeal.getExtra().get("is_vs"))) {
            this.LJFF = true;
        }
        this.LIZ = c21171117mM;
        this.LIZLLL = new WeakReference<>(activity);
        this.LIZJ = detailChargeDeal;
    }
}
