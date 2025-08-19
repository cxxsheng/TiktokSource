package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C17AR;
import X.C20974716vm;
import X.C20978116wK;
import X.C967820bBR;
import X.InterfaceC20978916wS;
import X.InterfaceC20979516wY;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MinFramesSnapShot implements InterfaceC20978916wS<C967820bBR> {
    public final C20974716vm a;
    public final InterfaceC20979516wY b;
    public final C967820bBR c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC20978916wS
    public final void detach() {
        this.d.clear();
    }

    @Override // X.InterfaceC20978916wS
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.Yx0(), new MinFramesSnapShot$attach$1(this)), this.d);
    }

    public MinFramesSnapShot(C20974716vm context, C20978116wK snapShotContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snapShotContext, "snapShotContext");
        this.a = context;
        this.b = snapShotContext;
        this.c = new C967820bBR(1, null);
        this.d = new CompositeDisposable();
    }

    public static boolean LIZ(C967820bBR c967820bBR, C967820bBR c967820bBR2) {
        Map<String, Integer> map;
        if (c967820bBR == null && c967820bBR2 == null) {
            return true;
        }
        if (c967820bBR == null || c967820bBR2 == null || c967820bBR.LIZ != c967820bBR2.LIZ || (map = c967820bBR.LIZIZ) == null || c967820bBR2.LIZIZ == null) {
            return false;
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            Integer num = c967820bBR2.LIZIZ.get(key);
            if (num == null || num.intValue() != iIntValue) {
                return false;
            }
        }
        return true;
    }
}
