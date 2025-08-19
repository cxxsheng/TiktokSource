package com.bytedance.android.live.xplay.basic.message;

import X.C07VH;
import X.C0PNL;
import X.C1477850oS4;
import X.InterfaceC1477790oRy;
import X.InterfaceC648070PNi;
import X.InterfaceC648240PNz;
import Y.AConsumerS117S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.xplay.basic.XplayMonitorSession;
import com.bytedance.android.live.xplay.basic.api.XplayBasicMessageType;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayBasicMessageService implements C0PNL, C07VH {
    public final InterfaceC1477790oRy a;
    public final XplayMonitorSession b;
    public final C1477850oS4 c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStop() {
        C1477850oS4 c1477850oS4 = this.c;
        c1477850oS4.b.clear();
        c1477850oS4.a = null;
        this.d.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        PublishSubject publishSubjectLJJLJ = this.a.LJJLJ();
        final AFLambdaS369S0000000_15 aFLambdaS369S0000000_15 = AFLambdaS369S0000000_15.get$arr$(115);
        RxUtilKt.LIZIZ(publishSubjectLJJLJ.filter(new Predicate(aFLambdaS369S0000000_15) { // from class: X.0oS6
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS369S0000000_15, "function");
                this.a = aFLambdaS369S0000000_15;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1026), 446)), this.d);
    }

    @Override // X.C0PNL
    public final void LIZIZ(XplayBasicMessageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.c.LIZIZ(type);
    }

    @Override // X.C0PNL
    public final void sendFrequentCustomMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.c.sendFrequentCustomMessage(message);
    }

    @Override // X.C0PNL
    public final void LIZ(XplayBasicMessageType type, InterfaceC648070PNi listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.LIZ(type, listener);
    }

    public XplayBasicMessageService(InterfaceC1477790oRy coreService, XplayMonitorSession monitorSession) {
        Intrinsics.checkNotNullParameter(coreService, "coreService");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        this.a = coreService;
        this.b = monitorSession;
        this.c = new C1477850oS4();
        this.d = new CompositeDisposable();
    }

    @Override // X.C0PNL
    public final void LIZJ(final String message, final InterfaceC648240PNz interfaceC648240PNz) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        XplayMonitorSession xplayMonitorSession = this.b;
        xplayMonitorSession.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "send");
        jSONObject.put("message", GsonProtectorUtils.toJson(GsonHelper.get(), message));
        xplayMonitorSession.LIZ(jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        xplayMonitorSession.LIZLLL(0, "ttlive_xplay_send_custom_message", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.c.LIZJ(message, new InterfaceC648240PNz() { // from class: X.0oS5
            @Override // X.InterfaceC648240PNz
            public final void onSendResult(boolean z, int i, String str, String str2) throws JSONException {
                XplayMonitorSession xplayMonitorSession2 = this.LIZ.b;
                Integer numValueOf = Integer.valueOf(i);
                String str3 = message;
                xplayMonitorSession2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", numValueOf);
                jSONObject2.put("type", "receive");
                jSONObject2.put("message", str);
                jSONObject2.put("xplayMessage", GsonProtectorUtils.toJson(GsonHelper.get(), str3));
                jSONObject2.put("seq", str2);
                xplayMonitorSession2.LIZ(jSONObject2);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                xplayMonitorSession2.LIZLLL(0, "ttlive_xplay_receive_message", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                InterfaceC648240PNz interfaceC648240PNz2 = interfaceC648240PNz;
                if (interfaceC648240PNz2 != null) {
                    interfaceC648240PNz2.onSendResult(z, i, message, str2);
                }
            }
        });
    }
}
