package com.bytedance.android.live.messagewindow.business.presenter;

import X.C06GX;
import X.C1623960sFj;
import X.InterfaceC1485640oed;
import X.InterfaceC1623900sFd;
import X.InterfaceC1626060sJ7;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public abstract class AbsCommonCardPresenter<T> extends C06GX<InterfaceC1485640oed> {
    public final DataCenter b;
    public final CompositeDisposable c = new CompositeDisposable();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 13));

    public abstract String LJJJJLI();

    public final InterfaceC1626060sJ7 LJJJJL() {
        return (InterfaceC1626060sJ7) this.d.getValue();
    }

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.c.clear();
    }

    public AbsCommonCardPresenter(DataCenter dataCenter) {
        this.b = dataCenter;
    }

    public final void LJJJJLL(HybridCard hybridCard) {
        Pair<String, BaseStatefulMethod.Provider> pairHs0;
        Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> pairO70;
        Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> pairI41;
        Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> pairOw0;
        InterfaceC1626060sJ7 interfaceC1626060sJ7LJJJJL = LJJJJL();
        if (interfaceC1626060sJ7LJJJJL != null && (pairOw0 = interfaceC1626060sJ7LJJJJL.ow0(new ALambdaS861S0100000_30((AbsCommonCardPresenter) this, 569))) != null) {
            hybridCard.registerMethod(pairOw0.getFirst(), pairOw0.getSecond());
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ7LJJJJL2 = LJJJJL();
        if (interfaceC1626060sJ7LJJJJL2 != null && (pairI41 = interfaceC1626060sJ7LJJJJL2.I41(new ALambdaS914S0100000_30((AbsCommonCardPresenter) this, 856))) != null) {
            hybridCard.registerMethod(pairI41.getFirst(), pairI41.getSecond());
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ7LJJJJL3 = LJJJJL();
        if (interfaceC1626060sJ7LJJJJL3 != null && (pairO70 = interfaceC1626060sJ7LJJJJL3.o70(new ALambdaS914S0100000_30((AbsCommonCardPresenter) this, 857))) != null) {
            hybridCard.registerMethod(pairO70.getFirst(), pairO70.getSecond());
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ7LJJJJL4 = LJJJJL();
        if (interfaceC1626060sJ7LJJJJL4 != null && (pairHs0 = interfaceC1626060sJ7LJJJJL4.Hs0()) != null) {
            hybridCard.registerMethod(pairHs0.getFirst(), pairHs0.getSecond());
        }
    }

    public final void LJJJJZ(HybridCard hybridCard, boolean z) {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LJJJJLI());
            cardAlogParamsBuilder.LIZJ("sendCardShowStateChangedEvent");
            cardAlogParamsBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "cardState");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        if (hybridCard != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cardState", z ? 1 : 0);
            hybridCard.sendJsEvent("commonCardShowStateChanged", jSONObject);
        }
    }

    public final void LJJJJZI(HybridCard hybridCard, String str, String str2) {
        String str3;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LJJJJLI());
            cardAlogParamsBuilder.LIZJ("sendUpdateJsEvent");
            String str4 = "";
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            cardAlogParamsBuilder.LIZ(str3, "containerPayload");
            if (str2 != null) {
                str4 = str2;
            }
            cardAlogParamsBuilder.LIZ(str4, MiPushMessage.KEY_EXTRA);
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        if (hybridCard != null) {
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.put("containerPayload", str);
            }
            if (str2 != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
            }
            hybridCard.sendJsEvent("updateBottomRightCard", jSONObject);
        }
    }
}
