package com.bytedance.android.ec.hybrid.xelement.ecomtextarea;

import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ECLynxTextArea extends LynxTextAreaView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxTextArea(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "line-spacing-extra-android")
    public final void lineSpacingExtra(float f) {
        getView().setLineSpacing(f, 1.0f);
    }

    @LynxProp(name = "line-spacing-mult-android")
    public final void lineSpacingMult(float f) {
        getView().setLineSpacing(0.0f, f);
    }
}
