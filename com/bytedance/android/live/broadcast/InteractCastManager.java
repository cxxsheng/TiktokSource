package com.bytedance.android.live.broadcast;

import X.C639220OvV;
import X.InterfaceC1477200oR1;
import X.InterfaceC1641440shv;
import X.InterfaceC639290Ovc;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes25.dex */
public final class InteractCastManager implements InterfaceC1641440shv {
    public static final Lazy<InteractCastManager> c;
    public C639220OvV a;
    public final Map<String, C639220OvV> b = new LinkedHashMap();

    @Override // X.InterfaceC1641440shv
    public final void onEnterRoom() {
    }

    static {
        new LinkedHashSet();
        c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS328S0000000_30.get$arr$(20));
    }

    public final void LIZ() {
        InterfaceC639290Ovc interfaceC639290Ovc;
        InterfaceC1477200oR1 interfaceC1477200oR1;
        C639220OvV c639220OvV = this.a;
        if (c639220OvV != null && (interfaceC1477200oR1 = c639220OvV.LJ) != null) {
            interfaceC1477200oR1.LIZJ(true);
        }
        C639220OvV c639220OvV2 = this.a;
        if (c639220OvV2 != null && (interfaceC639290Ovc = c639220OvV2.LJIIIZ) != null) {
            interfaceC639290Ovc.LJ();
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStop("interact_plugin");
        }
        C639220OvV c639220OvV3 = this.a;
        if (c639220OvV3 != null) {
            TypeIntrinsics.asMutableMap(this.b).remove(c639220OvV3.LIZJ);
        }
    }

    @Override // X.InterfaceC1641440shv
    public final void onExitRoom() {
        LIZ();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            InterfaceC1477200oR1 interfaceC1477200oR1 = ((C639220OvV) entry.getValue()).LJ;
            if (interfaceC1477200oR1 != null) {
                interfaceC1477200oR1.LIZJ(true);
            }
            InterfaceC639290Ovc interfaceC639290Ovc = ((C639220OvV) entry.getValue()).LJIIIZ;
            if (interfaceC639290Ovc != null) {
                interfaceC639290Ovc.LJ();
            }
        }
        ((LinkedHashMap) this.b).clear();
    }
}
