package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047V {
    public static void LIZ(View view, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final float dpFloat = DimensUtilKt.getDpFloat(Float.valueOf(f));
        final float dpFloat2 = DimensUtilKt.getDpFloat(Float.valueOf(f2));
        final float dpFloat3 = DimensUtilKt.getDpFloat(Float.valueOf(f3));
        final float dpFloat4 = DimensUtilKt.getDpFloat(Float.valueOf(f4));
        Float fMaxOrNull = ArraysKt___ArraysKt.maxOrNull(new float[]{dpFloat, dpFloat2, dpFloat3, dpFloat4});
        if (fMaxOrNull != null) {
            final float fFloatValue = fMaxOrNull.floatValue();
            if (fFloatValue > 0.0f) {
                view.setClipToOutline(true);
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0467
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        int i;
                        int i2;
                        int width;
                        int height;
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        float fMin = Math.min(Math.min(view2.getWidth(), view2.getHeight()) / 2, fFloatValue);
                        float f5 = dpFloat;
                        if (f5 <= 0.0f && dpFloat4 <= 0.0f) {
                            i = -((int) fMin);
                        } else {
                            i = 0;
                        }
                        if (f5 <= 0.0f && dpFloat2 <= 0.0f) {
                            i2 = -((int) fMin);
                        } else {
                            i2 = 0;
                        }
                        if (dpFloat2 <= 0.0f && dpFloat3 <= 0.0f) {
                            width = view2.getWidth() + ((int) fMin);
                        } else {
                            width = view2.getWidth();
                        }
                        if (dpFloat4 <= 0.0f && dpFloat3 <= 0.0f) {
                            height = view2.getHeight() + ((int) fMin);
                        } else {
                            height = view2.getHeight();
                        }
                        outline.setRoundRect(i, i2, width, height, fMin);
                    }
                });
                return;
            }
        }
        view.setClipToOutline(false);
        view.setOutlineProvider(null);
    }
}
