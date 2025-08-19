package com.bytedance.android.bcm.impl.paramcheck.checker;

import X.C2302581Exp;
import X.C2302591Exq;
import X.C2302601Exr;
import X.C720502kq;
import X.InterfaceC2302561Exn;
import X.InterfaceC2302571Exo;
import X.InterfaceC720602kr;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ExtraRuleChecker implements InterfaceC2302571Exo {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(18));

    @Override // X.InterfaceC2302571Exo
    public final List<C2302601Exr> LIZ(InterfaceC2302561Exn interfaceC2302561Exn, C2302581Exp c2302581Exp, boolean z) {
        Map<String, ? extends Object> map;
        boolean z2;
        if (!z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        BcmParams bcmParams = interfaceC2302561Exn.getBcmParams();
        if (bcmParams != null) {
            map = bcmParams.toMap();
        } else {
            map = null;
        }
        String str = c2302581Exp.LIZIZ;
        if (map != null && !map.isEmpty()) {
            if (str != null && str.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                try {
                    C720502kq c720502kqLIZ = ((InterfaceC720602kr) this.LIZ.getValue()).LIZ(str, map);
                    ALogger.INSTANCE.bcm("Params_ExtraRule", true, new ALambdaS174S1200000_50(interfaceC2302561Exn, str, c720502kqLIZ, 0));
                    if (!c720502kqLIZ.LIZ) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 3019, "", null, null, false, new ALambdaS934S0100000_50(interfaceC2302561Exn, 2), 4, null);
                    } else if (!Intrinsics.areEqual(c720502kqLIZ.LIZIZ, Boolean.TRUE)) {
                        return CollectionsKt__CollectionsJVMKt.listOf(new C2302591Exq(str));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bc.im.paramcheck.che.ExtraRuleChecker", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
