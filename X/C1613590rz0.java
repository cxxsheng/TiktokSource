package X;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613590rz0 extends C1613630rz4<AnchorTabLabel> {
    public final ImageView LIZJ;

    @Override // X.C1613630rz4
    public final void LIZJ() {
        ImageView imageView;
        ViewGroup viewGroup;
        super.LIZJ();
        ViewGroup container = this.LIZ.getContainer();
        if (container != null && (imageView = this.LIZJ) != null) {
            imageView.setImageBitmap(null);
            ViewParent parent = imageView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, imageView);
            }
            container.addView(imageView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613590rz0(C1612170rwi callback) {
        ImageView imageView;
        super(callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
        ViewGroup viewGroup = callback.LIZLLL.f6168m;
        if (viewGroup != null) {
            imageView = new ImageView(viewGroup.getContext());
        } else {
            imageView = null;
        }
        this.LIZJ = imageView;
    }

    @Override // X.C1613630rz4, X.AbstractC1612520rxH
    public final void LIZ(Object obj) {
        ViewGroup container;
        AnchorTabLabel tabLabel = (AnchorTabLabel) obj;
        Intrinsics.checkNotNullParameter(tabLabel, "tabLabel");
        final ImageModel imageModel = tabLabel.label;
        if (!this.LIZIZ && imageModel != null && (container = this.LIZ.getContainer()) != null) {
            this.LIZIZ = true;
            ImageView imageView = this.LIZJ;
            if (imageView != null) {
                int i = imageModel.width;
                if (i <= 0) {
                    i = 64;
                }
                int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(i);
                int i2 = imageModel.height;
                if (i2 <= 0) {
                    i2 = 12;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(iLJIIIZ, (int) UtilityKotlinExtentionsKt.LJIIIZ(i2)));
                container.setVisibility(0);
                ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(imageModel, new InterfaceC915670ZpK() { // from class: X.0rz5
                    @Override // X.InterfaceC915670ZpK
                    public final void LIZ(Bitmap bitmap) {
                        C1613590rz0 c1613590rz0;
                        ImageView imageView2;
                        this.LIZ.LIZIZ = false;
                        if (bitmap != null && !bitmap.isRecycled() && (imageView2 = (c1613590rz0 = this.LIZ).LIZJ) != null) {
                            IImageModel iImageModel = imageModel;
                            if (imageView2.getParent() != null) {
                                c1613590rz0.LIZ.LIZIZ(bitmap, imageView2, iImageModel);
                                imageView2.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                                c1613590rz0.LIZ.onShow();
                            }
                        }
                    }
                });
            }
        }
    }
}
