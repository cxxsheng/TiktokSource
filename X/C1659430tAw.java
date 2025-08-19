package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.pinch.ui.ImageCanvasView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659430tAw extends C1670730tTA {
    public final InterfaceC1670710tT8 LJJIIZI;
    public boolean LJJIJ;

    @Override // X.C1670730tTA
    public final InterfaceC1670710tT8 LJFF() {
        return this.LJJIIZI;
    }

    @Override // X.C1670730tTA
    public final float LJI() {
        View view;
        DuxWindowAdaptManager.INSTANCE.getClass();
        Object parent = null;
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        if (this.LJJIJ && availableWindowSizeLJI.getWidth() > availableWindowSizeLJI.getHeight()) {
            View view2 = this.LIZJ;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                return ((availableWindowSizeLJI.LIZJ / 2) - view.getTranslationX()) - (view.getWidth() / 2);
            }
            return this.LJIIJ;
        }
        return this.LJIIJ;
    }

    @Override // X.C1670730tTA
    public final float LJII() {
        View view;
        ImageCanvasView imageCanvasView;
        View imageView;
        DuxWindowAdaptManager.INSTANCE.getClass();
        Object parent = null;
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        if (this.LJJIJ && availableWindowSizeLJI.getWidth() > availableWindowSizeLJI.getHeight()) {
            View view2 = this.LIZJ;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                View view3 = this.LIZJ;
                if ((view3 instanceof ImageCanvasView) && (imageCanvasView = (ImageCanvasView) view3) != null && (imageView = imageCanvasView.getImageView()) != null) {
                    return ((imageView.getHeight() / 2) - view.getTranslationY()) - (view.getHeight() / 2);
                }
                return super.LJII();
            }
            return super.LJII();
        }
        return super.LJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659430tAw(InterfaceC1670710tT8 pinchScaleListener) {
        super(pinchScaleListener);
        Intrinsics.checkNotNullParameter(pinchScaleListener, "pinchScaleListener");
        this.LJJIIZI = pinchScaleListener;
    }
}
