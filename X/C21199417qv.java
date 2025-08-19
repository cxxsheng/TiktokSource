package X;

import android.view.View;
import com.bytedance.android.live.recharge.platform.core.config.RechargeConfigKey;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.17qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21199417qv implements InterfaceC21199717qy {
    @Override // X.InterfaceC21199717qy
    public C21199517qw create() {
        C21199517qw c21199517qw = new C21199517qw();
        RechargeConfigKey rechargeConfigKey = RechargeConfigKey.KEY_CASH_EXCHANGE_REBATE;
        Boolean bool = Boolean.FALSE;
        c21199517qw.LIZ(rechargeConfigKey, bool);
        c21199517qw.LIZ(RechargeConfigKey.KEY_CASH_EXCHANGE_RATE_10F, Float.valueOf(10.0f));
        c21199517qw.LIZ(RechargeConfigKey.KEY_RECHARGE_EMPTY_TEXT, C1621630sBy.LJJIIJ(R.string.__res_0x7f11962d, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        c21199517qw.LIZ(RechargeConfigKey.KEY_RECHARGE_SUPPORT_COMBINED_PAY, bool);
        c21199517qw.LIZIZ.putIfAbsent(InterfaceC21190017pP.class, new InterfaceC21190017pP() { // from class: X.17qz
            @Override // X.InterfaceC21190017pP
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC21190017pP
            public final boolean LJIILJJIL() {
                return true;
            }
        });
        c21199517qw.LIZIZ.putIfAbsent(InterfaceC18544077z.class, new InterfaceC18544077z() { // from class: X.17qx
            @Override // X.InterfaceC18544077z
            public final View.OnClickListener getBehavior() {
                return null;
            }
        });
        return c21199517qw;
    }
}
