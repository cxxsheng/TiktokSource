package Y;

import X.C21151017j7;
import X.C21166817lf;
import X.C21223317um;
import X.InterfaceC21185817oj;
import X.InterfaceC21191617pf;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.recharge.exchange.dialog.AbsCashExchangeDialog;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS0S0610100_43 implements Function1 {
    public final int $t;
    public long j7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public boolean z6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S0610100_43 aObjectS0S0610100_43, Object obj) {
        AbsCashExchangeDialog absCashExchangeDialog;
        C21166817lf c21166817lf = (C21166817lf) aObjectS0S0610100_43.l0;
        Context context = (Context) aObjectS0S0610100_43.l1;
        ExchangeType exchangeType = (ExchangeType) aObjectS0S0610100_43.l2;
        IImageModel iImageModel = (IImageModel) aObjectS0S0610100_43.l3;
        long j = aObjectS0S0610100_43.j7;
        boolean z = aObjectS0S0610100_43.z6;
        Map<String, String> map = (Map) aObjectS0S0610100_43.l4;
        InterfaceC21185817oj interfaceC21185817oj = (InterfaceC21185817oj) aObjectS0S0610100_43.l5;
        String str = (String) obj;
        InterfaceC21191617pf interfaceC21191617pf = c21166817lf.d;
        if (interfaceC21191617pf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExchangeDialogFactory");
            interfaceC21191617pf = null;
        }
        C21151017j7 c21151017j7 = new C21151017j7(interfaceC21191617pf.LIZ(context));
        c21166817lf.e = c21151017j7;
        c21151017j7.LIZ(exchangeType, iImageModel, j, str, z, map, interfaceC21185817oj);
        C21151017j7 c21151017j72 = c21166817lf.e;
        if (c21151017j72 != null && (absCashExchangeDialog = c21151017j72.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absCashExchangeDialog);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S0610100_43 aObjectS0S0610100_43, Object obj) {
        AbsCashExchangeDialog absCashExchangeDialog;
        C21166817lf c21166817lf = (C21166817lf) aObjectS0S0610100_43.l0;
        Context context = (Context) aObjectS0S0610100_43.l1;
        ExchangeType exchangeType = (ExchangeType) aObjectS0S0610100_43.l2;
        IImageModel iImageModel = (IImageModel) aObjectS0S0610100_43.l3;
        long j = aObjectS0S0610100_43.j7;
        boolean z = aObjectS0S0610100_43.z6;
        Map<String, String> map = (Map) aObjectS0S0610100_43.l4;
        InterfaceC21185817oj interfaceC21185817oj = (InterfaceC21185817oj) aObjectS0S0610100_43.l5;
        Throwable th = (Throwable) obj;
        InterfaceC21191617pf interfaceC21191617pf = c21166817lf.d;
        if (interfaceC21191617pf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExchangeDialogFactory");
            interfaceC21191617pf = null;
        }
        C21151017j7 c21151017j7 = new C21151017j7(interfaceC21191617pf.LIZ(context));
        c21166817lf.e = c21151017j7;
        c21151017j7.LIZ(exchangeType, iImageModel, j, "", z, map, interfaceC21185817oj);
        C21151017j7 c21151017j72 = c21166817lf.e;
        if (c21151017j72 != null && (absCashExchangeDialog = c21151017j72.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absCashExchangeDialog);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to get gold reward: ");
        sb.append(th.getMessage());
        C21223317um.LIZJ(4, "ExchangeInternalService", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public AObjectS0S0610100_43(C21166817lf c21166817lf, Context context, ExchangeType exchangeType, IImageModel iImageModel, long j, boolean z, Map map, InterfaceC21185817oj interfaceC21185817oj, int i) {
        this.$t = i;
        this.l0 = c21166817lf;
        this.l1 = context;
        this.l2 = exchangeType;
        this.l3 = iImageModel;
        this.j7 = j;
        this.z6 = z;
        this.l4 = map;
        this.l5 = interfaceC21185817oj;
    }
}
