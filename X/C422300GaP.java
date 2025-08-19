package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;

/* renamed from: X.0GaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422300GaP extends DummyImageLoadListener {
    public final /* synthetic */ SmartImageView a;

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onFailed(Throwable th) {
    }

    public C422300GaP(SmartImageView smartImageView) {
        this.a = smartImageView;
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onCompleted(Bitmap bitmap) {
        if (bitmap != null) {
            Integer numValueOf = Integer.valueOf(bitmap.getWidth());
            Integer numValueOf2 = Integer.valueOf(bitmap.getHeight());
            if (numValueOf2 != null && numValueOf2.intValue() != 0 && C0G0D.LJI(numValueOf) / C0G0D.LJFF(Float.valueOf(numValueOf2.intValue())) >= 0.625f) {
                SmartImageView smartImageView = this.a;
                if (smartImageView != null) {
                    smartImageView.setActualImageScaleType(ScaleType.FIT_CENTER);
                    return;
                }
                return;
            }
        }
        SmartImageView smartImageView2 = this.a;
        if (smartImageView2 == null) {
            return;
        }
        smartImageView2.setActualImageScaleType(ScaleType.CENTER_CROP);
    }
}
