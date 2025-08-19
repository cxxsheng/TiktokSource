package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659690PnQ extends ScalingUtils.AbstractScaleType {
    public static final C659690PnQ LIZ = new C659690PnQ();

    @Override // com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType
    public final void getTransformImpl(Matrix outTransform, Rect parentRect, int i, int i2, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(outTransform, "outTransform");
        Intrinsics.checkNotNullParameter(parentRect, "parentRect");
        outTransform.setScale(f3, f3);
    }
}
