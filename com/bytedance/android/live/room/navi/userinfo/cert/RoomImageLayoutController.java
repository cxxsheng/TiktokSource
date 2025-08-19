package com.bytedance.android.live.room.navi.userinfo.cert;

import X.AbstractC1612520rxH;
import X.InterfaceC1604770rkm;
import X.InterfaceC1612830rxm;
import X.InterfaceC915670ZpK;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.navi.userinfo.cert.RoomImageLayoutController;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomImageLayoutController extends AbstractC1612520rxH<IImageModel> {
    public final InterfaceC1612830rxm LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;

    public final ImageView LIZJ() {
        return (ImageView) this.LIZJ.getValue();
    }

    @Override // X.AbstractC1612520rxH
    public final void LIZIZ() {
        this.LIZIZ = false;
        ViewGroup container = this.LIZ.getContainer();
        if (container != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            container.setVisibility(8);
        }
        this.LIZ.onUnload();
    }

    public final void LIZLLL() {
        ViewGroup viewGroup;
        ViewGroup container = this.LIZ.getContainer();
        if (container != null) {
            this.LIZ.LIZ();
            container.setVisibility(8);
            LIZJ().setImageBitmap(null);
            ViewParent parent = LIZJ().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LIZJ());
            }
            container.addView(LIZJ());
            this.LIZIZ = false;
        }
    }

    public RoomImageLayoutController(InterfaceC1612830rxm callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 43));
    }

    @Override // X.AbstractC1612520rxH
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(final IImageModel data) {
        ViewGroup container;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.LIZIZ && (container = this.LIZ.getContainer()) != null) {
            this.LIZIZ = true;
            ImageView imageViewLIZJ = LIZJ();
            int width = data.getWidth();
            if (width <= 0) {
                width = 64;
            }
            int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(width);
            int height = data.getHeight();
            if (height <= 0) {
                height = 12;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZJ, new FrameLayout.LayoutParams(iLJIIIZ, (int) UtilityKotlinExtentionsKt.LJIIIZ(height)));
            container.setVisibility(0);
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(data, new InterfaceC915670ZpK() { // from class: X.0rxl
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    this.LIZ.LIZIZ = false;
                    if (!bitmap.isRecycled() && this.LIZ.LIZJ().getParent() != null) {
                        RoomImageLayoutController roomImageLayoutController = this.LIZ;
                        roomImageLayoutController.LIZ.LIZIZ(bitmap, roomImageLayoutController.LIZJ(), data);
                        this.LIZ.LIZJ().setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        this.LIZ.LIZ.onShow();
                    }
                }
            });
        }
    }
}
