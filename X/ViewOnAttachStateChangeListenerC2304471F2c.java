package X;

import android.view.View;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class ViewOnAttachStateChangeListenerC2304471F2c implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ PipelineManager b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Function1 d;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.removeOnAttachStateChangeListener(this);
        Pipeline pipelineLJFF = this.b.LJFF(this.c);
        if (pipelineLJFF != null) {
            this.d.invoke(pipelineLJFF);
        } else {
            this.b.LIZ(new C2304671F2w() { // from class: X.1F2b
                @Override // X.C2304671F2w
                public final void LIZIZ(Pipeline pipeline) {
                    if (this.LIZ.c.getWindowToken() != null && Intrinsics.areEqual(this.LIZ.c.getWindowToken(), pipeline.LIZ)) {
                        this.LIZ.b.LJIIIZ(this);
                        this.LIZ.d.invoke(pipeline);
                    }
                }
            });
        }
    }

    public ViewOnAttachStateChangeListenerC2304471F2c(View view, PipelineManager pipelineManager, View view2, Function1 function1) {
        this.a = view;
        this.b = pipelineManager;
        this.c = view2;
        this.d = function1;
    }
}
