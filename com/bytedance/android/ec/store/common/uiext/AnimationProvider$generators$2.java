package com.bytedance.android.ec.store.common.uiext;

import X.C0O6A;
import android.view.animation.Animation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class AnimationProvider$generators$2 extends FunctionReferenceImpl implements Function1<Boolean, Animation> {
    public static final AnimationProvider$generators$2 INSTANCE = new AnimationProvider$generators$2();

    public AnimationProvider$generators$2() {
        super(1, C0O6A.class, "generateZoomInAnimation", "generateZoomInAnimation(Z)Landroid/view/animation/Animation;", 1);
    }

    public final Animation invoke(boolean z) {
        return C0O6A.LIZ(z, true);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Animation invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
