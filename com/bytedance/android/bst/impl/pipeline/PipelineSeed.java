package com.bytedance.android.bst.impl.pipeline;

import android.os.IBinder;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bst.api.ext.ExtKt;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PipelineSeed {
    public boolean LIZ;
    public final WeakReference<View> LIZIZ;
    public final Function1<IBinder, Unit> LIZJ;

    public final void LIZ() {
        if (this.LIZ) {
            ExtKt.LIZJ("PipelineSeed", AFLambdaS348S0000000_50.get$arr$(61));
            return;
        }
        ExtKt.LIZJ("PipelineSeed", AFLambdaS348S0000000_50.get$arr$(62));
        final View view = this.LIZIZ.get();
        if (view != null) {
            if (ViewCompat.isAttachedToWindow(view)) {
                Function1<IBinder, Unit> function1 = this.LIZJ;
                IBinder windowToken = view.getWindowToken();
                Intrinsics.checkExpressionValueIsNotNull(windowToken, "it.windowToken");
                function1.invoke(windowToken);
                return;
            }
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1F2d
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    view.removeOnAttachStateChangeListener(this);
                    Function1<IBinder, Unit> function12 = this.LIZJ;
                    IBinder windowToken2 = view2.getWindowToken();
                    Intrinsics.checkExpressionValueIsNotNull(windowToken2, "it.windowToken");
                    function12.invoke(windowToken2);
                }
            });
        }
    }

    public PipelineSeed(WeakReference weakReference, Function1 function1) {
        this.LIZIZ = weakReference;
        this.LIZJ = function1;
    }
}
