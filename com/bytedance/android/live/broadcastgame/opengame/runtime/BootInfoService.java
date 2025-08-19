package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.C0I7P;
import X.C0URG;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1475170oNk;
import X.InterfaceC1466690oA4;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BootInfoService implements InterfaceC1466690oA4 {
    public final PluginContext a;
    public final Lazy b;

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    public final C1465560o8F LIZJ() {
        return (C1465560o8F) this.b.getValue();
    }

    public final String LJ() {
        C1466600o9v c1466600o9v;
        String str;
        C1465560o8F c1465560o8FLIZJ = LIZJ();
        if (c1465560o8FLIZJ == null || (c1466600o9v = c1465560o8FLIZJ.LIZIZ) == null || (str = c1466600o9v.LJFF) == null) {
            return "unknown";
        }
        return str;
    }

    public final boolean LIZ() {
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        C1465560o8F c1465560o8FLIZJ = LIZJ();
        if (c1465560o8FLIZJ != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1475170oNk) it.next()).LIZ, "switchScreen")) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public BootInfoService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 391));
    }

    public final String LIZIZ(String cipherText) {
        String str;
        Intrinsics.checkNotNullParameter(cipherText, "cipherText");
        long roomId = this.a.getRoomId();
        C1465560o8F c1465560o8FLIZJ = LIZJ();
        if (c1465560o8FLIZJ == null || (str = c1465560o8FLIZJ.LIZ) == null || cipherText.length() == 0) {
            return null;
        }
        return C0I7P.LIZIZ(roomId, cipherText, str);
    }

    public final C0URG LIZLLL(String method) {
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        Intrinsics.checkNotNullParameter(method, "method");
        C1465560o8F c1465560o8FLIZJ = LIZJ();
        if (c1465560o8FLIZJ != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
            for (C1475170oNk c1475170oNk : list) {
                if (Intrinsics.areEqual(method, c1475170oNk.LIZ)) {
                    return new C0URG(c1475170oNk.LIZIZ, c1475170oNk.LIZJ);
                }
            }
            return null;
        }
        return null;
    }
}
