package com.alibaba.android.vlayout.graduallyrender;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class GraduallyRenderComponentLayoutParams extends ViewGroup.MarginLayoutParams {
    public static final Companion Companion = new Companion();
    public GraduallyRenderComponent mComponent;
    public int mFlags;

    public final GraduallyRenderComponent getMComponent() {
        return this.mComponent;
    }

    public void clearTmpDetachFlag() {
        this.mFlags &= -257;
    }

    public boolean isTmpDetached() {
        if ((this.mFlags & 256) != 0) {
            return true;
        }
        return false;
    }

    public final void setMComponent(GraduallyRenderComponent graduallyRenderComponent) {
        this.mComponent = graduallyRenderComponent;
    }

    public void addFlags(int i) {
        this.mFlags = i | this.mFlags;
    }

    public GraduallyRenderComponentLayoutParams(GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams) {
        super((ViewGroup.LayoutParams) graduallyRenderComponentLayoutParams);
    }

    public GraduallyRenderComponentLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public static final class Companion {
        public final GraduallyRenderComponentLayoutParams getGraduallyRenderComponentLayoutParams(View view) {
            Intrinsics.checkNotNullParameter(view, "<this>");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof GraduallyRenderComponentLayoutParams) {
                return (GraduallyRenderComponentLayoutParams) layoutParams;
            }
            if (layoutParams == null) {
                return new GraduallyRenderComponentLayoutParams(-2, -2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new GraduallyRenderComponentLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new GraduallyRenderComponentLayoutParams(layoutParams);
        }
    }

    public GraduallyRenderComponentLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public GraduallyRenderComponentLayoutParams(int i, int i2) {
        super(i, i2);
    }

    public GraduallyRenderComponentLayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
