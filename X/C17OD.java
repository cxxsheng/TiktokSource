package X;

import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;

/* renamed from: X.17OD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OD implements C07VH, IAutoExchangeService {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.recharge.exchange.IAutoExchangeService
    public final boolean LJJJJLL() {
        if (LJJJLIIL() && !((Boolean) C21059817Mr.LJ.getValue(null, C21059817Mr.LIZ[3])).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.recharge.exchange.IAutoExchangeService
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use IIncomeExchangeServiceForLive instead")
    public final boolean LJJJLIIL() {
        IRechargeService iRechargeService;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        ExchangeInfo exchangeInfo;
        if (!C1641000shD.LIZJ() || !((Boolean) C20470414wd.LJ.getValue(null, C20470414wd.LIZ[3])).booleanValue() || (iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class)) == null || (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) == null || (exchangeInfo = interfaceC21148917imRechargeCenter.getExchangeInfo()) == null || exchangeInfo.getDisable()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.recharge.exchange.IAutoExchangeService
    public final boolean LJJLIIIJJI(long j) {
        ExchangeInfo exchangeInfo;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            exchangeInfo = interfaceC21148917imRechargeCenter.getExchangeInfo();
        } else {
            exchangeInfo = null;
        }
        if (exchangeInfo == null) {
            return false;
        }
        if (C1641000shD.LIZIZ() && C17OA.LIZ() != 0 && !exchangeInfo.getHideCombineExchange()) {
            if (!LJJJLIIL() || (exchangeInfo.getExchangeBalance() + exchangeInfo.getGoldBalance()) / 10 < j || !LJJJJLL()) {
                return false;
            }
            return true;
        }
        if (!LJJJLIIL() || exchangeInfo.getExchangeDiamond() < j || !LJJJJLL()) {
            return false;
        }
        return true;
    }
}
