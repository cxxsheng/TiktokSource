package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationViewV2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7Y, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E7Y implements InterfaceC21610819b5 {
    public static final HashMap<String, C1E7Y> LIZLLL = new HashMap<>();
    public final String LIZ;
    public final C776870USs LIZIZ;
    public final TransmitHandler LIZJ;

    @Override // X.InterfaceC21610819b5
    public final Drawable LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final void LIZLLL(DiggAnimationViewV2 diggView) {
        int i;
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        if (diggView.isAnimating()) {
            return;
        }
        diggView.setMinAndMaxFrame(0, this.LIZIZ.LIZIZ);
        if (diggView.isSelected()) {
            i = this.LIZIZ.LIZ;
        } else {
            i = this.LIZIZ.LIZIZ;
        }
        diggView.setFrame(i);
    }

    public C1E7Y(String diggBtnType, C776870USs diggStyleConfig) {
        Intrinsics.checkNotNullParameter(diggBtnType, "diggBtnType");
        Intrinsics.checkNotNullParameter(diggStyleConfig, "diggStyleConfig");
        this.LIZ = diggBtnType;
        this.LIZIZ = diggStyleConfig;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LottieDiggController_<init>_mHandler");
        this.LIZJ = transmitHandler;
    }

    @Override // X.InterfaceC21610819b5
    public final void LIZJ(View v, final DiggAnimationViewV2 diggView) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        if (diggView.isAnimating()) {
            diggView.cancelAnimation();
            diggView.removeAllAnimatorListeners();
        }
        C776870USs c776870USs = this.LIZIZ;
        diggView.setMinAndMaxFrame(c776870USs.LIZ, c776870USs.LIZIZ);
        diggView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1E7Z
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL(diggView);
                diggView.removeAllAnimatorListeners();
            }
        });
        diggView.playAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21610819b5
    public final void LIZ(View v, final DiggAnimationViewV2 diggView) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        int i = 0;
        DiggAnimationViewV2 diggAnimationViewV2 = diggView;
        do {
            if (diggAnimationViewV2 != null) {
                parent = diggAnimationViewV2.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                diggAnimationViewV2 = viewGroup;
                if (viewGroup != 0) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                    diggAnimationViewV2 = viewGroup;
                }
            } else {
                diggAnimationViewV2 = null;
            }
            i++;
        } while (i < 4);
        if (diggView.isAnimating()) {
            diggView.cancelAnimation();
            diggView.removeAllAnimatorListeners();
        }
        diggView.setMinAndMaxFrame(0, this.LIZIZ.LIZ);
        diggView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1E7a
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL(diggView);
                diggView.removeAllAnimatorListeners();
            }
        });
        diggView.playAnimation();
    }
}
