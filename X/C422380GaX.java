package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;

/* renamed from: X.0GaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422380GaX extends DummyImageDisplayListener {
    public final /* synthetic */ SmartImageView LIZIZ;

    public C422380GaX(SmartImageView smartImageView) {
        this.LIZIZ = smartImageView;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        C1181120gjT.LIZ("StaggerMaskPresenter", "StaggerMaskPresenter 封面加载失败");
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        if (imageInfo != null) {
            Integer numValueOf = Integer.valueOf(imageInfo.getWidth());
            Integer numValueOf2 = Integer.valueOf(imageInfo.getHeight());
            if (numValueOf2 != null && numValueOf2.intValue() != 0 && C0G0D.LJI(numValueOf) / C0G0D.LJFF(Float.valueOf(numValueOf2.intValue())) >= 0.625f) {
                SmartImageView smartImageView = this.LIZIZ;
                if (smartImageView != null) {
                    smartImageView.setActualImageScaleType(ScaleType.FIT_CENTER);
                    return;
                }
                return;
            }
        }
        SmartImageView smartImageView2 = this.LIZIZ;
        if (smartImageView2 == null) {
            return;
        }
        smartImageView2.setActualImageScaleType(ScaleType.CENTER_CROP);
    }
}
