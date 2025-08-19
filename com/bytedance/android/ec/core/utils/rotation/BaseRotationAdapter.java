package com.bytedance.android.ec.core.utils.rotation;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class BaseRotationAdapter<T> extends RotationHandler<T> {
    public final ViewGroup LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    public abstract void onBindView(View view, T t2);

    public abstract ViewGroup.LayoutParams onCreateLayoutParams();

    public abstract View onCreateView(Context context);

    public final ViewGroup getRootLayout() {
        return this.LJIIIZ;
    }

    public BaseRotationAdapter(ViewGroup rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LJIIIZ = rootLayout;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 5));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS845S0100000_14(this, 6));
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public View getRotationLayout(int i) {
        View view;
        ViewGroup viewGroup;
        if (i == 0) {
            view = (View) this.LJIIJ.getValue();
        } else {
            view = (View) this.LJIIJJI.getValue();
        }
        if (!Intrinsics.areEqual(view.getParent(), this.LJIIIZ)) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            this.LJIIIZ.addView(view, onCreateLayoutParams());
        }
        return view;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public void rotate(int i, T t2) {
        View view;
        if (i == 0) {
            view = (View) this.LJIIJ.getValue();
        } else {
            view = (View) this.LJIIJJI.getValue();
        }
        onBindView(view, t2);
    }
}
