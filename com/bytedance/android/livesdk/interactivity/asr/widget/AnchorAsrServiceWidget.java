package com.bytedance.android.livesdk.interactivity.asr.widget;

import X.C1447190nec;
import X.C1950207dh;
import X.C2270851Dnk;
import X.InterfaceC1578800r4t;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS863S0100000_32;

/* loaded from: classes27.dex */
public final class AnchorAsrServiceWidget extends RoomRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public InterfaceC1578800r4t b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1950207dh.LIZJ("AnchorAsrServiceWidget onLoad");
        this.a.clear();
        InterfaceC1578800r4t interfaceC1578800r4t = this.b;
        if (interfaceC1578800r4t != null) {
            interfaceC1578800r4t.xb1().release();
            interfaceC1578800r4t.zO0().release();
            this.b = null;
        }
        C2270851Dnk.LIZJ = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1950207dh.LIZJ("AnchorAsrServiceWidget onLoad");
        C1447190nec.LIZ = 0;
        C1447190nec.LIZIZ = 0;
        C1447190nec.LIZJ = 0;
        C1447190nec.LIZLLL = 0;
        C1447190nec.LJ = 0;
        C1447190nec.LJFF = 0;
        C1447190nec.LJI = 0;
        C1447190nec.LJII = 0;
        C1447190nec.LJIIIIZZ = 0;
        C1447190nec.LJIIIZ = 0;
        C1447190nec.LJIIJ = 0;
        C1447190nec.LJIIJJI = 0;
        C1447190nec.LJIIL = 0;
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 225);
        if (C2270851Dnk.LIZIZ) {
            aLambdaS863S0100000_32.invoke();
        } else {
            C2270851Dnk.LIZJ = aLambdaS863S0100000_32;
        }
    }
}
