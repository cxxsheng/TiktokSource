package com.bytedance.android.live.broadcast.preview.v2.corepath.abi;

import X.InterfaceC1162204Zt;
import X.InterfaceC1437980nPl;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class UserVerifyEventHandle implements InterfaceC1437980nPl {
    public final Function0<LiveMode> a;
    public final Lazy b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserVerifyEventHandle(Function0<? extends LiveMode> liveModeGet) {
        Intrinsics.checkNotNullParameter(liveModeGet, "liveModeGet");
        this.a = liveModeGet;
        this.b = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(156));
    }

    @Override // X.InterfaceC1437980nPl
    public final void LJJLJ(HashMap<String, String> map) {
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162204Zt<HashMap<String, String>> interfaceC1162204ZtFm1;
        InterfaceC1162204Zt<HashMap<String, String>> interfaceC1162204ZtFm12;
        InterfaceC1162204Zt<HashMap<String, String>> interfaceC1162204ZtFm13;
        HashMap<String, String> value;
        StartLiveViewModel startLiveViewModel2;
        if (Intrinsics.areEqual(map.get("current_type"), "2")) {
            StartLiveViewModel startLiveViewModel3 = (StartLiveViewModel) this.b.getValue();
            if (startLiveViewModel3 != null && (interfaceC1162204ZtFm13 = startLiveViewModel3.fm1()) != null && (value = interfaceC1162204ZtFm13.getValue()) != null && !value.isEmpty() && !Intrinsics.areEqual(value.get("live_agreement"), "0")) {
                if (this.a.invoke() != LiveMode.THIRD_PARTY && (startLiveViewModel2 = (StartLiveViewModel) this.b.getValue()) != null) {
                    startLiveViewModel2.mc1();
                    return;
                }
                return;
            }
            StartLiveViewModel startLiveViewModel4 = (StartLiveViewModel) this.b.getValue();
            if (startLiveViewModel4 != null && (interfaceC1162204ZtFm12 = startLiveViewModel4.fm1()) != null) {
                interfaceC1162204ZtFm12.setValue(map);
                return;
            }
            return;
        }
        StartLiveViewModel startLiveViewModel5 = (StartLiveViewModel) this.b.getValue();
        if (startLiveViewModel5 != null && (interfaceC1162204ZtFm1 = startLiveViewModel5.fm1()) != null) {
            interfaceC1162204ZtFm1.setValue(map);
        }
        if (this.a.invoke() == LiveMode.THIRD_PARTY || (startLiveViewModel = (StartLiveViewModel) this.b.getValue()) == null) {
            return;
        }
        startLiveViewModel.mc1();
    }
}
