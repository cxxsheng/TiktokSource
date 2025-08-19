package com.bytedance.android.bst.impl.event;

import X.AbstractC2304601F2p;
import X.C1F30;
import X.C1F34;
import android.view.ViewTreeObserver;
import com.bytedance.android.bst.impl.event.OnWindowFocus;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS575S0200000_50;

/* loaded from: classes47.dex */
public final class OnWindowFocusEventEmitter extends AbstractC2304601F2p {
    public ViewTreeObserver LIZ;
    public C1F34 LIZIZ;

    @Override // X.AbstractC2304601F2p
    public final void LIZJ() {
        C1F34 c1f34;
        ViewTreeObserver viewTreeObserver = this.LIZ;
        if (viewTreeObserver != null && viewTreeObserver.isAlive() && (c1f34 = this.LIZIZ) != null) {
            ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(c1f34, viewTreeObserver, 8);
            TransmitHandler transmitHandler = ExtKt.LIZ;
            aLambdaS575S0200000_50.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1F34] */
    @Override // X.AbstractC2304601F2p
    public final void LIZIZ(ViewTreeObserver viewTreeObserver, final C1F30 c1f30) {
        if (viewTreeObserver.isAlive()) {
            this.LIZ = viewTreeObserver;
            this.LIZIZ = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.1F34
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    c1f30.LIZ(new OnWindowFocus(z));
                }
            };
            ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, viewTreeObserver, 9);
            TransmitHandler transmitHandler = ExtKt.LIZ;
            aLambdaS575S0200000_50.invoke();
        }
    }
}
