package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager$searchPipeline$1;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F2D, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2D implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ BSTNodeCreatorManager$searchPipeline$1 b;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.removeOnAttachStateChangeListener(this);
        View view2 = this.b.LJ.LJI;
        TransmitHandler transmitHandler = ExtKt.LIZ;
        if (ViewCompat.isAttachedToWindow(view2)) {
            BSTNodeCreatorManager$searchPipeline$1 bSTNodeCreatorManager$searchPipeline$1 = this.b;
            Pipeline pipelineLJFF = bSTNodeCreatorManager$searchPipeline$1.LIZLLL.LIZIZ.LJFF(bSTNodeCreatorManager$searchPipeline$1.LJ.LJI);
            if (pipelineLJFF != null) {
                this.b.LJFF.invoke(pipelineLJFF);
                this.b.LIZ();
            } else {
                this.b.LIZLLL.LIZIZ.LIZ(new C2304671F2w() { // from class: X.1F2F
                    @Override // X.C2304671F2w
                    public final void LIZIZ(Pipeline pipeline) {
                        if (this.LIZ.b.LJ.LJI.getWindowToken() != null && Intrinsics.areEqual(this.LIZ.b.LJ.LJI.getWindowToken(), pipeline.LIZ)) {
                            this.LIZ.b.LIZLLL.LIZIZ.LJIIIZ(this);
                            this.LIZ.b.LJFF.invoke(pipeline);
                            this.LIZ.b.LIZ();
                        }
                    }
                });
            }
        }
    }

    public C1F2D(View view, BSTNodeCreatorManager$searchPipeline$1 bSTNodeCreatorManager$searchPipeline$1) {
        this.a = view;
        this.b = bSTNodeCreatorManager$searchPipeline$1;
    }
}
