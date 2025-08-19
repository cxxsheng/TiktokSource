package com.bytedance.android.livesdk.chatroom.vs_base.base.service.impl;

import X.AbstractC1711206gF;
import X.C07VH;
import X.InterfaceC1711406gH;
import X.InterfaceC1711506gI;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayTetrisDescriptor;
import com.bytedance.android.livesdk.chatroom.vs_base.widget.ReplayWidgetDescriptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS54S0010000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes34.dex */
public final class ReplayUIStateService implements C07VH, InterfaceC1711406gH {
    public int a = 1;
    public final Function0<Integer> b = AFLambdaS299S0000000_3.get$arr$(237);
    public Lambda c = AFLambdaS299S0000000_3.get$arr$(236);
    public int d;
    public Lambda e;
    public final HashMap<Class<? extends AbstractC1711206gF>, AbstractC1711206gF> f;
    public final ArrayList<InterfaceC1711506gI> g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.g.clear();
    }

    public final void LJIILJJIL() {
        Iterator<InterfaceC1711506gI> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onChange();
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public ReplayUIStateService() {
        int i;
        if ((LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJ()) || ((Number) this.c.invoke()).intValue() != 8) {
            i = 0;
        } else {
            i = 4;
        }
        this.d = i;
        this.e = AFLambdaS298S0000000_2.get$arr$(68);
        this.f = new HashMap<>();
        this.g = new ArrayList<>();
    }

    @Override // X.InterfaceC1711406gH
    public final void LIZ(InterfaceC1711506gI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.remove(listener);
    }

    @Override // X.InterfaceC1711406gH
    public final void LIZLLL(InterfaceC1711506gI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.add(listener);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // X.InterfaceC1711406gH
    public final void LIZJ(boolean z) {
        boolean z2;
        int iIntValue = ((Number) this.c.invoke()).intValue();
        this.c = new ALambdaS54S0010000_3(z, 1);
        if (iIntValue == 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            LJIILJJIL();
        }
    }

    @Override // X.InterfaceC1711406gH
    public final void LJII(boolean z) {
        boolean z2 = false;
        if (!z && this.b.invoke().intValue() != 2) {
            LJIIIIZZ(false);
        }
        int i = this.a;
        this.a = z ? 1 : 0;
        if (i == 1) {
            z2 = true;
        }
        if (z != z2) {
            LJIILJJIL();
        }
    }

    @Override // X.InterfaceC1711406gH
    public final void LJIIIIZZ(boolean z) {
        int i;
        boolean z2 = false;
        if (this.a == 0 && this.b.invoke().intValue() == 0) {
            z = false;
        }
        int i2 = this.d;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        this.d = i;
        if (i2 == 4) {
            z2 = true;
        }
        if (z != z2) {
            LJIILJJIL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // X.InterfaceC1711406gH
    public final void LJIIJJI(boolean z) {
        AFLambdaS299S0000000_3 aFLambdaS299S0000000_3;
        boolean z2;
        if (!FoldScreenUtils.LJFF()) {
            this.e = AFLambdaS299S0000000_3.get$arr$(233);
            return;
        }
        int iIntValue = ((Number) this.e.invoke()).intValue();
        if (z) {
            aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(234);
        } else {
            aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(235);
        }
        this.e = aFLambdaS299S0000000_3;
        if (iIntValue == 16) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            LJIILJJIL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v9, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final boolean LJIILIIL(int i) {
        if ((i ^ (((((this.a | this.b.invoke().intValue()) | this.d) | ((Number) this.c.invoke()).intValue()) | ((Number) this.e.invoke()).intValue()) & i)) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1711406gH
    public final <T extends AbstractC1711206gF> T LJFF(Class<? extends AbstractC1711206gF> ui) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(ui, "ui");
        if (!this.f.containsKey(ui) || this.f.get(ui) == null) {
            AbstractC1711206gF abstractC1711206gFNewInstance = ui.newInstance();
            abstractC1711206gFNewInstance.getClass();
            abstractC1711206gFNewInstance.LIZ = this;
            if (abstractC1711206gFNewInstance instanceof ReplayOrientationControlUIState) {
                abstractC1711206gFNewInstance.LIZ().LIZLLL(abstractC1711206gFNewInstance.LIZIZ);
            }
            this.f.put(ui, abstractC1711206gFNewInstance);
        }
        T t2 = (T) this.f.get(ui);
        if (t2 != null) {
            return t2;
        }
        throw new RuntimeException("是不是传错东西进来了？");
    }

    @Override // X.InterfaceC1711406gH
    public final boolean LIZIZ(int i, AbstractC1711206gF uiState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        return LJIILIIL(i);
    }

    @Override // X.InterfaceC1711406gH
    public final boolean LJIIIZ(int i, ReplayTetrisDescriptor<?> vsTetrisDescriptor) {
        Intrinsics.checkNotNullParameter(vsTetrisDescriptor, "vsTetrisDescriptor");
        return LJIILIIL(i);
    }

    @Override // X.InterfaceC1711406gH
    public final boolean LJIIJ(int i, ReplayWidgetDescriptor<?> replayWidgetDescriptor) {
        Intrinsics.checkNotNullParameter(replayWidgetDescriptor, "replayWidgetDescriptor");
        return LJIILIIL(i);
    }
}
