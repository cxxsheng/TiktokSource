package X;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.anchor.AnchorTrayPostEffectService;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;

/* renamed from: X.0sXR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634940sXR {
    public final HSImageView LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final ViewGroup LJ;
    public final TextView LJFF;
    public final InterfaceC1635130sXk LJI;
    public final NormalGiftMessage LJII;
    public AnimatedDrawable2 LJIIIIZZ;
    public AnimatorSet LJIIIZ;

    public final void LIZIZ() {
        HSImageView hSImageView = this.LIZ;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        AnimatedDrawable2 animatedDrawable2 = this.LJIIIIZZ;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.LJIIIIZZ = null;
        InterfaceC1635130sXk interfaceC1635130sXk = this.LJI;
        if (interfaceC1635130sXk != null) {
            interfaceC1635130sXk.LIZIZ();
        }
    }

    public final void LIZ() {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, AnchorTrayPostEffectService.class);
        } else {
            objLJFF = null;
        }
        AnchorTrayPostEffectService anchorTrayPostEffectService = (AnchorTrayPostEffectService) objLJFF;
        if (anchorTrayPostEffectService != null && C0QCD.LIZ().LIZIZ()) {
            anchorTrayPostEffectService.b.set(false);
        }
        AnimatedDrawable2 animatedDrawable2 = this.LJIIIIZZ;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.LJIIIIZZ = null;
        InterfaceC1635130sXk interfaceC1635130sXk = this.LJI;
        if (interfaceC1635130sXk != null) {
            interfaceC1635130sXk.LIZIZ();
        }
    }

    public final void LIZJ() {
        AnimatedDrawable2 animatedDrawable2 = this.LJIIIIZZ;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.LJIIIIZZ = null;
        AnimatorSet animatorSet = this.LJIIIZ;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.LJIIIZ;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.LJIIIZ;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.LJIIIZ = null;
        }
    }

    public C1634940sXR(HSImageView hSImageView, View view, View view2, View view3, ViewGroup viewGroup, TextView textView, InterfaceC1635130sXk interfaceC1635130sXk, NormalGiftMessage normalGiftMessage) {
        this.LIZ = hSImageView;
        this.LIZIZ = view;
        this.LIZJ = view2;
        this.LIZLLL = view3;
        this.LJ = viewGroup;
        this.LJFF = textView;
        this.LJI = interfaceC1635130sXk;
        this.LJII = normalGiftMessage;
    }
}
