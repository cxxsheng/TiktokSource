package com.bytedance.android.ec.hybrid.xelement.ecomimage;

import X.C837800Wn1;
import android.content.Context;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECAlphaGradientView extends UIImage<C837800Wn1> {
    public ECAlphaGradientView(LynxContext lynxContext) {
        super(lynxContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int i) {
        if (getView() != 0) {
            ((FrescoImageView) getView()).setFadeDuration(i);
        }
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C837800Wn1 createView(Context context) {
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        Intrinsics.checkNotNull(context);
        C837800Wn1 c837800Wn1 = new C837800Wn1(context, this.mDraweeControllerBuilder, getLynxContext().getFrescoCallerContext());
        c837800Wn1.setFadeDuration(300);
        return c837800Wn1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "alpha_gradient_percent")
    public final void setAlphaGradient(float f) {
        if (getView() != 0 && !Float.valueOf(f).equals(0)) {
            if (f > 0.0f) {
                C837800Wn1 c837800Wn1 = (C837800Wn1) getView();
                c837800Wn1.a = 0.0f;
                c837800Wn1.b = f;
            } else {
                C837800Wn1 c837800Wn12 = (C837800Wn1) getView();
                c837800Wn12.a = Math.abs(f);
                c837800Wn12.b = 0.0f;
            }
        }
    }
}
