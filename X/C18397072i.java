package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18397072i {
    public static final /* synthetic */ int LJ = 0;
    public IImageModel LIZ;
    public FrameLayout LIZIZ;
    public InterfaceC18398072j LIZJ;
    public AnimatorSet LIZLLL;

    public final void LIZIZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.LIZLLL;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LIZLLL) != null) {
            animatorSet.cancel();
        }
    }

    public final void LIZ(IImageModel iImageModel, FrameLayout frameLayout, int i, ImageView.ScaleType scaleType) {
        C18496076d view;
        ViewParent parent;
        C18496076d view2;
        C18496076d view3;
        ViewGroup viewGroup;
        C18496076d view4;
        C18496076d view5;
        C18496076d view6;
        Context context;
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.LIZ = iImageModel;
        this.LIZIZ = frameLayout;
        if (frameLayout == null) {
            return;
        }
        C18496076d view7 = null;
        if (this.LIZJ == null) {
            InterfaceC18357070u interfaceC18357070uLIZLLL = AnonymousClass0701.LIZLLL();
            FrameLayout frameLayout2 = this.LIZIZ;
            if (frameLayout2 != null) {
                context = frameLayout2.getContext();
            } else {
                context = null;
            }
            Intrinsics.checkNotNull(context);
            this.LIZJ = interfaceC18357070uLIZLLL.LJJIIJZLJL(context);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        InterfaceC18398072j interfaceC18398072j = this.LIZJ;
        if (interfaceC18398072j != null && (view6 = interfaceC18398072j.getView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
            view6.setVisibility(0);
        }
        InterfaceC18398072j interfaceC18398072j2 = this.LIZJ;
        if (interfaceC18398072j2 != null && this.LIZIZ != null) {
            C18496076d view8 = interfaceC18398072j2.getView();
            if (view8 != null) {
                view8.setVisibility(8);
            }
            InterfaceC18398072j interfaceC18398072j3 = this.LIZJ;
            if (interfaceC18398072j3 != null && (view5 = interfaceC18398072j3.getView()) != null) {
                parent = view5.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                InterfaceC18398072j interfaceC18398072j4 = this.LIZJ;
                if (interfaceC18398072j4 != null) {
                    view4 = interfaceC18398072j4.getView();
                } else {
                    view4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view4);
            }
            FrameLayout frameLayout3 = this.LIZIZ;
            if (frameLayout3 != null) {
                InterfaceC18398072j interfaceC18398072j5 = this.LIZJ;
                if (interfaceC18398072j5 != null) {
                    view2 = interfaceC18398072j5.getView();
                } else {
                    view2 = null;
                }
                if (frameLayout3.indexOfChild(view2) < 0) {
                    InterfaceC18398072j interfaceC18398072j6 = this.LIZJ;
                    if (interfaceC18398072j6 != null && (view3 = interfaceC18398072j6.getView()) != null) {
                        view3.setVisibility(0);
                    }
                    FrameLayout frameLayout4 = this.LIZIZ;
                    if (frameLayout4 != null) {
                        InterfaceC18398072j interfaceC18398072j7 = this.LIZJ;
                        if (interfaceC18398072j7 != null) {
                            view7 = interfaceC18398072j7.getView();
                        }
                        frameLayout4.addView(view7);
                    }
                }
            }
        }
        InterfaceC18398072j interfaceC18398072j8 = this.LIZJ;
        if (interfaceC18398072j8 != null) {
            interfaceC18398072j8.LIZ(this.LIZ, i, scaleType);
        }
        if (this.LIZ != null) {
            LIZIZ();
            InterfaceC18398072j interfaceC18398072j9 = this.LIZJ;
            if (interfaceC18398072j9 != null && (view = interfaceC18398072j9.getView()) != null) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
            }
        }
    }
}
