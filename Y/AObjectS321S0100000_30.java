package Y;

import X.C1418360mu7;
import X.C1427550n8w;
import X.C1450730nkK;
import X.C1451990nmM;
import X.C1485860oez;
import X.C1486070ofK;
import X.C1486800ogV;
import X.C1637570sbg;
import X.C17PT;
import X.C21175017mz;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC1627390sLG;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.paas.HostInfoPresenterKt;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AObjectS321S0100000_30 implements Function1 {
    public final int $t;
    public Object l0;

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

    public AObjectS321S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        Function0 function0 = (Function0) aObjectS321S0100000_30.l0;
        C21198317qk.LIZIZ("授权失败", 0);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        ShortTermIndicatorConfig shortTermIndicatorConfig = (ShortTermIndicatorConfig) aObjectS321S0100000_30.l0;
        int i = C1450730nkK.x1;
        ((InterfaceC1627390sLG) obj).OL0(shortTermIndicatorConfig);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        ((InterfaceC1627390sLG) obj).OL0((ShortTermIndicatorConfig) aObjectS321S0100000_30.l0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        C1486070ofK c1486070ofK = (C1486070ofK) aObjectS321S0100000_30.l0;
        CallScope callScope = (CallScope) obj;
        c1486070ofK.getClass();
        HostInfoPresenterKt.onSaaS(callScope, new AObjectS509S0100000_30(c1486070ofK, 6));
        return callScope.onDefault(new ARunnableS366S0100000_30(c1486070ofK, 7));
    }

    public static final Object invoke$8(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        C21175017mz c21175017mz = (C21175017mz) aObjectS321S0100000_30.l0;
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        c21175017mz.finishWithResult(new C1418360mu7(3, null));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        DataCenter dataCenter;
        C1450730nkK c1450730nkK = (C1450730nkK) aObjectS321S0100000_30.l0;
        int i = C1450730nkK.x1;
        c1450730nkK.getClass();
        if (((Boolean) obj).booleanValue() && (dataCenter = c1450730nkK.f3348O) != null) {
            dataCenter.lambda$put$1("key_live_broadcast_hot_restart_state", 2);
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS321S0100000_30 aObjectS321S0100000_30, Object it) {
        boolean z;
        C1427550n8w c1427550n8w = (C1427550n8w) aObjectS321S0100000_30.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        c1427550n8w.getClass();
        if (((C17PT) C658270Pl8.LIZ(C17PT.class)).isLogin() && !Intrinsics.areEqual(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId(), c1427550n8w.d)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$6(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        C1427550n8w c1427550n8w = (C1427550n8w) aObjectS321S0100000_30.l0;
        c1427550n8w.getClass();
        c1427550n8w.d = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().sync("user_change");
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) throws JSONException {
        C1485860oez c1485860oez = (C1485860oez) aObjectS321S0100000_30.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        jSONObject.put("current_diamond", ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds());
        IESJsBridge iESJsBridge = c1485860oez.b;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent("h5_live_recharge", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS321S0100000_30 aObjectS321S0100000_30, Object obj) {
        C1451990nmM c1451990nmM = (C1451990nmM) aObjectS321S0100000_30.l0;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        IRoomEventHub eventHub = c1451990nmM.j.getClient().getEventHub();
        eventHub.getPlaying().observe(lifecycleOwner, new AObserverS260S0100000_30(c1451990nmM, 11));
        eventHub.getPlayComplete().observe(lifecycleOwner, new AObserverS260S0100000_30(c1451990nmM, 12));
        eventHub.getPlayResume().observe(lifecycleOwner, new AObserverS260S0100000_30(c1451990nmM, 13));
        eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS143S0100000_3(c1451990nmM, 146));
        return Unit.INSTANCE;
    }
}
