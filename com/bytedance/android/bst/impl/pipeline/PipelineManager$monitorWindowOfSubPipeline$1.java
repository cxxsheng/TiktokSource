package com.bytedance.android.bst.impl.pipeline;

import X.C1F2X;
import X.ViewTreeObserverOnWindowFocusChangeListenerC2304661F2v;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.android.bst.impl.exception.PipelineException;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class PipelineManager$monitorWindowOfSubPipeline$1 extends C1F2X {
    public ViewTreeObserver.OnWindowAttachListener LIZ;
    public ViewTreeObserverOnWindowFocusChangeListenerC2304661F2v LIZIZ;
    public final /* synthetic */ PipelineManager LIZJ;
    public final /* synthetic */ Pipeline LIZLLL;

    @Override // X.C1F2X
    public final void LIZIZ() {
        ViewTreeObserver viewTreeObserver;
        View view = this.LIZLLL.LIZIZ;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, viewTreeObserver, 11);
            TransmitHandler transmitHandler = ExtKt.LIZ;
            aLambdaS575S0200000_50.invoke();
        }
    }

    @Override // X.C1F2X
    public final void LJFF() {
        ViewTreeObserver viewTreeObserver;
        View view = this.LIZLLL.LIZIZ;
        if (view != null) {
            viewTreeObserver = view.getViewTreeObserver();
        } else {
            viewTreeObserver = null;
        }
        com.bytedance.android.bst.api.ext.ExtKt.LIZ("monitorWindowOfPipeline viewTreeObserver must not be null", new ALambdaS860S0100000_29(viewTreeObserver, 28));
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.LIZ = ExtKt.LIZLLL(viewTreeObserver, new ALambdaS881S0100000_50(this, 35));
                new ALambdaS575S0200000_50(this, viewTreeObserver, 12).invoke();
                return;
            } else {
                com.bytedance.android.bst.api.ext.ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(59));
                return;
            }
        }
        throw new PipelineException("viewTreeObserver must not be null");
    }

    public PipelineManager$monitorWindowOfSubPipeline$1(PipelineManager pipelineManager, Pipeline pipeline) {
        this.LIZJ = pipelineManager;
        this.LIZLLL = pipeline;
    }
}
