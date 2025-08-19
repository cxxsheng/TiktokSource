package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658880Pm7 extends ScalingUtils.AbstractScaleType {
    public static final C658880Pm7 LIZ = new C658880Pm7();

    @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
    public final void getTransformImpl(Matrix outTransform, Rect parentRect, int i, int i2, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(outTransform, "outTransform");
        Intrinsics.checkNotNullParameter(parentRect, "parentRect");
        float f5 = parentRect.left;
        float f6 = parentRect.top;
        outTransform.setScale(f3, f4);
        outTransform.postTranslate(f5 + 0.5f, f6 + 0.5f);
    }
}
