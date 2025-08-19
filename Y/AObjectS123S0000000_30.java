package Y;

import X.AbstractC1443570nYm;
import X.C1450730nkK;
import X.C1486800ogV;
import X.C1621630sBy;
import X.InterfaceC1487800oi7;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.MinorExtra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AObjectS123S0000000_30 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public AObjectS123S0000000_30(int i) {
        this.$t = i;
    }

    public static final Object invoke$9(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        ((Integer) obj).intValue();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZ());
    }

    public static final Object invoke$0(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        int i = C1450730nkK.x1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveInstance BgBroascastFragment forcePause");
        sb.append(obj);
        ALogger.i("BgBroascastFragment", StringBuilderCache.release(sb));
        return null;
    }

    public static final Object invoke$2(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().sync("user_change");
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        login.setEnterFrom("live_detail");
        login.setActionType("recharge_panel");
        login.setSource("live");
        login.LIZ(-1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        login.setEnterFrom("live_detail");
        login.setActionType("recharge_panel");
        login.setSource("live");
        login.LIZ(-1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        InterfaceC1487800oi7 login = (InterfaceC1487800oi7) obj;
        Intrinsics.checkNotNullParameter(login, "$this$login");
        login.setEnterFrom("live_detail");
        login.setActionType("recharge_panel");
        login.setSource("live");
        login.LIZ(-1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) {
        InterfaceC1487800oi7 interfaceC1487800oi7 = (InterfaceC1487800oi7) obj;
        interfaceC1487800oi7.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
        interfaceC1487800oi7.setSource("live");
        interfaceC1487800oi7.LIZ(0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS123S0000000_30 aObjectS123S0000000_30, Object obj) throws ApiServerException {
        ExtraResponse resp = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (TextUtils.isEmpty(((MinorExtra) resp.LIZLLL).getTwoFactorAuthInfo())) {
            return resp.LIZJ;
        }
        ApiServerException apiServerException = new ApiServerException(-666666);
        apiServerException.setExtra(((MinorExtra) resp.LIZLLL).getTwoFactorAuthInfo());
        throw apiServerException;
    }
}
