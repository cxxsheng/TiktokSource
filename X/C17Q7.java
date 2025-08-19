package X;

import android.content.Context;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Q7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Q7 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        C17Q8 c17q8 = C17Q8.LIZ;
        c17q8.getClass();
        return ((Boolean) C17Q8.LIZJ.getValue(c17q8, C17Q8.LIZIZ[0])).booleanValue();
    }

    public static void LIZJ(boolean z) {
        C17Q8 c17q8 = C17Q8.LIZ;
        c17q8.getClass();
        C17Q8.LIZJ.setValue(c17q8, C17Q8.LIZIZ[0], Boolean.valueOf(z));
    }

    public static boolean LIZLLL(ExchangeInfo exchangeInfo) {
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        if (exchangeInfo == null) {
            IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
                exchangeInfo = interfaceC21148917imRechargeCenter.getExchangeInfo();
            } else {
                exchangeInfo = null;
            }
        }
        if (exchangeInfo == null || !exchangeInfo.isFirstExchange()) {
            return false;
        }
        return C21161517ko.LIZIZ();
    }

    public static boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1641000shD.LIZIZ() || !C21161517ko.LIZ()) {
            return false;
        }
        int giftPanelType = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getGiftPanelType();
        if (PadConfigUtils.LIZ() || context.getResources().getConfiguration().orientation == 2 || giftPanelType != 1) {
            return false;
        }
        return C21161517ko.LIZIZ();
    }
}
