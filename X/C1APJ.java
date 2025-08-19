package X;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView;

/* renamed from: X.1APJ, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1APJ extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final /* synthetic */ PreviewPinchView b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PreviewPinchView previewPinchView = this.b;
        float[] fArr = this.a;
        boolean zLJIJ = previewPinchView.LJIJ(fArr[0], fArr[1]);
        float[] fArr2 = this.a;
        float f = fArr2[0] * 0.9f;
        fArr2[0] = f;
        float f2 = fArr2[1] * 0.9f;
        fArr2[1] = f2;
        if (zLJIJ) {
            float f3 = 0.0f - f;
            float f4 = 0.0f - f2;
            if (((float) Math.sqrt((f3 * f3) + (f4 * f4))) >= 1.0f) {
                return;
            }
        }
        PreviewPinchView previewPinchView2 = this.b;
        if (previewPinchView2.h) {
            previewPinchView2.LJIIZILJ();
        }
        valueAnimator.cancel();
    }

    public C1APJ(PreviewPinchView previewPinchView, float f, float f2) {
        this.b = previewPinchView;
        setFloatValues(0.0f, 1.0f);
        setDuration(1000000L);
        addUpdateListener(this);
        this.a = new float[]{f, f2};
    }
}
