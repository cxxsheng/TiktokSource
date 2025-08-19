package com.bytedance.android.livesdk.gift.framework.base;

import X.AbstractC21106817bz;
import X.C21201317rE;
import X.InterfaceC21110517ca;
import X.InterfaceC289520BGh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.anya.MVIState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class BaseGiftMVIViewChildNode<SUPER_STATE extends MVIState<SUPER_STATE>, STATE extends MVIState<STATE>, ACTION extends InterfaceC289520BGh> extends AbstractC21106817bz<SUPER_STATE, STATE, ACTION> {
    public final Context LJII;
    public final ViewGroup LJIIIIZZ;
    public boolean LJIIIZ;
    public final InterfaceC21110517ca LJIIJ;
    public final Lazy LJIIJJI;

    public void LJIILLIIL() {
    }

    public abstract int LJIJ();

    public final View LJIIZILJ() {
        return (View) this.LJIIJJI.getValue();
    }

    public void LJIILL(int i) {
        LJIIZILJ().setVisibility(i);
        if (!this.LJIIIZ) {
            this.LJIIIZ = true;
            LJIILLIIL();
        }
    }

    public BaseGiftMVIViewChildNode(Context context, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = context;
        this.LJIIIIZZ = containerView;
        this.LJIIJ = C21201317rE.LIZJ();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43((BaseGiftMVIViewChildNode) this, 54));
    }
}
