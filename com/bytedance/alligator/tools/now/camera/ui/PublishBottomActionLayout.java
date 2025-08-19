package com.bytedance.alligator.tools.now.camera.ui;

import X.C1772870w7u;
import X.InterfaceC1772850w7s;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PublishBottomActionLayout implements InterfaceC1772850w7s {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC1772850w7s
    public final View LIZ() {
        return (View) this.LJ.getValue();
    }

    public final ImageView LIZIZ() {
        return (ImageView) this.LIZJ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublishBottomActionLayout(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 68));
        this.LIZIZ = lazy;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 70));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 69));
        this.LIZLLL = lazy2;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 71));
        for (View view2 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{lazy.getValue(), lazy2.getValue()})) {
            if (view2 != null) {
                C1772870w7u.LIZ(view2);
            }
        }
        final ImageView imageViewLIZIZ = LIZIZ();
        if (imageViewLIZIZ != null) {
            final float f = 0.75f;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageViewLIZIZ, new View.OnTouchListener(imageViewLIZIZ, f) { // from class: X.0LxL
                public float a;
                public final /* synthetic */ View b;
                public final /* synthetic */ float c;

                {
                    this.b = imageViewLIZIZ;
                    this.c = f;
                    this.a = imageViewLIZIZ.getAlpha();
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View v, MotionEvent event) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!v.isClickable()) {
                        return false;
                    }
                    int action = event.getAction();
                    if (action != 0) {
                        if (action != 1 && action != 3) {
                            return false;
                        }
                        this.b.setAlpha(this.a);
                        return false;
                    }
                    this.a = this.b.getAlpha();
                    this.b.setAlpha(this.c);
                    return false;
                }
            });
        }
    }
}
