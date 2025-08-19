package com.bytedance.android.ec.window.base.common.uiext;

import X.C0O6C;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class WindowAnimationProvider$generators$1 extends FunctionReferenceImpl implements Function1<Boolean, Animation> {
    public static final WindowAnimationProvider$generators$1 INSTANCE = new WindowAnimationProvider$generators$1();

    public WindowAnimationProvider$generators$1() {
        super(1, C0O6C.class, "generateFadeAnimation", "generateFadeAnimation(Z)Landroid/view/animation/Animation;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Animation invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }

    public final Animation invoke(boolean z) {
        if (z) {
            return new AlphaAnimation(0.0f, 1.0f);
        }
        return new AlphaAnimation(1.0f, 0.0f);
    }
}
