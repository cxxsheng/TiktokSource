package com.bytedance.alligator.tools.now.camera.publish;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class Tap2TextOnTouchListener implements View.OnTouchListener {
    public Function1<? super MotionEvent, Boolean> a;
    public final Lazy b;

    public Tap2TextOnTouchListener(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(context, this, 0));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        return ((GestureDetectorCompat) this.b.getValue()).onTouchEvent(motionEvent);
    }
}
