package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container;

import X.AbstractC1941107cE;
import X.C078W;
import X.C1888507Lc;
import X.InterfaceC1621920sCR;
import X.InterfaceC1808906w0;
import X.InterfaceC1953307eC;
import X.InterfaceC1953407eD;
import X.InterfaceC1953607eF;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ComponentConfigManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ContainerContextEnv implements InterfaceC1808906w0, InterfaceC1953307eC, InterfaceC1953407eD {
    public ComponentConfigManager a;
    public InterfaceC1953307eC b;
    public InterfaceC1621920sCR c;
    public InterfaceC1953407eD d;
    public InterfaceC1953607eF<C1888507Lc> e;
    public DataCenter f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 283));

    @Override // X.InterfaceC1808906w0
    public final AbstractC1941107cE D3(int i) {
        ComponentConfigManager componentConfigManager = this.a;
        if (componentConfigManager != null) {
            return componentConfigManager.D3(i);
        }
        return null;
    }

    @Override // X.InterfaceC1953307eC
    public final View LIZ(int i) {
        InterfaceC1953307eC interfaceC1953307eC = this.b;
        if (interfaceC1953307eC != null) {
            return interfaceC1953307eC.LIZ(i);
        }
        return null;
    }

    @Override // X.InterfaceC1953307eC
    public final int LIZLLL(int i) {
        InterfaceC1953307eC interfaceC1953307eC = this.b;
        if (interfaceC1953307eC != null) {
            return interfaceC1953307eC.LIZLLL(i);
        }
        return -1;
    }

    @Override // X.InterfaceC1953307eC
    public final void LJ(C1888507Lc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1953307eC interfaceC1953307eC = this.b;
        if (interfaceC1953307eC != null) {
            interfaceC1953307eC.LJ(model);
        }
    }

    @Override // X.InterfaceC1953307eC
    public final View LJFF(C1888507Lc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1953307eC interfaceC1953307eC = this.b;
        if (interfaceC1953307eC != null) {
            return interfaceC1953307eC.LJFF(model);
        }
        return null;
    }

    @Override // X.InterfaceC1953307eC
    public final boolean LJI(int i) {
        InterfaceC1953307eC interfaceC1953307eC = this.b;
        if (interfaceC1953307eC == null || !interfaceC1953307eC.LJI(i)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1953407eD
    public final C078W LJIIIZ(int i) {
        InterfaceC1953407eD interfaceC1953407eD = this.d;
        if (interfaceC1953407eD != null) {
            return interfaceC1953407eD.LJIIIZ(i);
        }
        return null;
    }

    @Override // X.InterfaceC1808906w0
    public final void gh(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ComponentConfigManager componentConfigManager = this.a;
        if (componentConfigManager != null) {
            componentConfigManager.LIZLLL(config);
        }
    }

    @Override // X.InterfaceC1953507eE
    public final void LJJL(String str) {
        InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF = this.e;
        if (interfaceC1953607eF != null) {
            interfaceC1953607eF.LJJL("onRoomExit");
        }
        InterfaceC1953307eC interfaceC1953307eC = this.b;
        if (interfaceC1953307eC != null) {
            interfaceC1953307eC.LJJL("onRoomExit");
        }
        InterfaceC1953407eD interfaceC1953407eD = this.d;
        if (interfaceC1953407eD != null) {
            interfaceC1953407eD.LJJL("onRoomExit");
        }
    }
}
