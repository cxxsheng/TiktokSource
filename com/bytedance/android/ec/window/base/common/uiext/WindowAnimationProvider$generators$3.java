package com.bytedance.android.ec.window.base.common.uiext;

import X.C0O6C;
import android.view.animation.Animation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class WindowAnimationProvider$generators$3 extends FunctionReferenceImpl implements Function1<Boolean, Animation> {
    public static final WindowAnimationProvider$generators$3 INSTANCE = new WindowAnimationProvider$generators$3();

    public WindowAnimationProvider$generators$3() {
        super(1, C0O6C.class, "generateZoomOutAnimation", "generateZoomOutAnimation(Z)Landroid/view/animation/Animation;", 1);
    }

    public final Animation invoke(boolean z) {
        return C0O6C.LIZIZ(z, false);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Animation invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
