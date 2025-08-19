package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0syx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652000syx {
    public final ViewStub LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public LiveSendGiftAnimationView LJ;
    public String LJFF;
    public String LJI;
    public Spannable LJII;
    public IImageModel LJIIIIZZ;
    public IImageModel LJIIIZ;
    public String LJIIJ = "";
    public int LJIIJJI = C1652420szd.LIZ();
    public String LJIIL = C1652420szd.LIZJ();
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public Drawable LJIILL;
    public Drawable LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public IImageModel LJIJI;
    public Bitmap LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public DraweeController LJJ;
    public boolean LJJI;
    public IImageModel LJJIFFI;
    public boolean LJJII;

    public final HSImageView LIZIZ() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.LIZLLL || (liveSendGiftAnimationView = this.LJ) == null) {
            return null;
        }
        return liveSendGiftAnimationView.getGiftImage();
    }

    public final int LIZJ() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (!this.LIZLLL || (liveSendGiftAnimationView = this.LJ) == null) {
            return 8;
        }
        return liveSendGiftAnimationView.getVisibility();
    }

    public final void LIZLLL() {
        ViewGroup.LayoutParams layoutParams;
        HSImageView giftImage;
        LiveSendGiftAnimationView liveSendGiftAnimationView = this.LJ;
        if (liveSendGiftAnimationView != null) {
            layoutParams = liveSendGiftAnimationView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bf4);
                layoutParams.width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bf5);
            }
        } else {
            layoutParams = null;
        }
        LiveSendGiftAnimationView liveSendGiftAnimationView2 = this.LJ;
        if (liveSendGiftAnimationView2 != null && (giftImage = liveSendGiftAnimationView2.getGiftImage()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(giftImage, layoutParams);
        }
    }

    public final void LJIIIIZZ() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (this.LIZLLL && (liveSendGiftAnimationView = this.LJ) != null) {
            AnimatorSet animatorSet = liveSendGiftAnimationView.n;
            if (animatorSet != null && animatorSet.isStarted()) {
                C21201417rF.LIZ.getClass();
                if (((Boolean) C21201417rF.LJJI.getValue()).booleanValue()) {
                    return;
                }
            }
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(liveSendGiftAnimationView.d, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.9f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.9f));
            objectAnimatorOfPropertyValuesHolder.setDuration(100L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(liveSendGiftAnimationView.d, PropertyValuesHolder.ofFloat("scaleX", 0.9f, 1.07f), PropertyValuesHolder.ofFloat("scaleY", 0.9f, 1.07f));
            objectAnimatorOfPropertyValuesHolder2.setDuration(150L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(liveSendGiftAnimationView.d, PropertyValuesHolder.ofFloat("scaleX", 1.07f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.07f, 1.0f));
            objectAnimatorOfPropertyValuesHolder3.setDuration(150L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            liveSendGiftAnimationView.n = animatorSet2;
            animatorSet2.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder3);
            liveSendGiftAnimationView.n.setStartDelay(300L);
            liveSendGiftAnimationView.n.start();
        }
    }

    public final void LJIIIZ() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (this.LIZLLL && (liveSendGiftAnimationView = this.LJ) != null) {
            float fLIZJ = C1621630sBy.LIZJ(10.0f);
            float fLIZJ2 = C1621630sBy.LIZJ(5.0f);
            float f = -fLIZJ;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(liveSendGiftAnimationView.d, "translationY", 0.0f, f);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(liveSendGiftAnimationView.d, "translationY", f, 0.0f);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat.setDuration(150L);
            float f2 = -fLIZJ2;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(liveSendGiftAnimationView.d, "translationY", 0.0f, f2);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat3.setDuration(150L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(liveSendGiftAnimationView.d, "translationY", f2, 0.0f);
            objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat3.setDuration(150L);
            AnimatorSet animatorSet = new AnimatorSet();
            liveSendGiftAnimationView.n = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            liveSendGiftAnimationView.n.start();
        }
    }

    public final void LJIIJ() {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        Object obj;
        if (this.LIZLLL && (liveSendGiftAnimationView = this.LJ) != null) {
            Pair<Float, Animator> pair = liveSendGiftAnimationView.b;
            if (pair == null || pair.second == null || (obj = pair.first) == null || ((Float) obj).floatValue() != 1.06f) {
                Pair<Float, Animator> pair2 = new Pair<>(Float.valueOf(1.06f), ObjectAnimator.ofPropertyValuesHolder(liveSendGiftAnimationView, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.06f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.06f, 1.0f)));
                liveSendGiftAnimationView.b = pair2;
                ((Animator) pair2.second).setDuration(200L);
                ((Animator) liveSendGiftAnimationView.b.second).setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
            }
            ((Animator) liveSendGiftAnimationView.b.second).start();
        }
    }

    public final void LJI(String str) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (this.LIZLLL && (liveSendGiftAnimationView = this.LJ) != null) {
            liveSendGiftAnimationView.setSendText(str);
        }
        this.LJFF = str;
    }

    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.LIZLLL) {
            LiveSendGiftAnimationView liveSendGiftAnimationView = this.LJ;
            if (liveSendGiftAnimationView != null) {
                liveSendGiftAnimationView.setDiamondText(text);
            }
            this.LJIIJ = text;
            return;
        }
        this.LJIIJ = text;
    }

    public final void LJII(int i) {
        View viewInflate;
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        HSImageView hSImageView;
        if (this.LIZLLL) {
            LiveSendGiftAnimationView liveSendGiftAnimationView2 = this.LJ;
            if (liveSendGiftAnimationView2 != null) {
                liveSendGiftAnimationView2.setVisibility(i);
            }
            if (i == 8 && (liveSendGiftAnimationView = this.LJ) != null && liveSendGiftAnimationView.H && (hSImageView = liveSendGiftAnimationView.e) != null) {
                hSImageView.setController(null);
                liveSendGiftAnimationView.setGiftImageVisible(true);
                AnimatedDrawable2 animatedDrawable2 = liveSendGiftAnimationView.q;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.stop();
                    liveSendGiftAnimationView.q = null;
                    return;
                }
                return;
            }
            return;
        }
        if (i != 0) {
            return;
        }
        ViewStub viewStub = this.LIZ;
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        if (viewInflate instanceof LiveSendGiftAnimationView) {
            LiveSendGiftAnimationView liveSendGiftAnimationView3 = (LiveSendGiftAnimationView) viewInflate;
            this.LJ = liveSendGiftAnimationView3;
            if (liveSendGiftAnimationView3 != null) {
                int i2 = this.LIZIZ;
                int i3 = this.LIZJ;
                liveSendGiftAnimationView3.L = i2;
                liveSendGiftAnimationView3.M = i3;
            }
        }
        this.LIZLLL = true;
        LiveSendGiftAnimationView liveSendGiftAnimationView4 = this.LJ;
        if (liveSendGiftAnimationView4 == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(liveSendGiftAnimationView4, null);
        liveSendGiftAnimationView4.setSendText(this.LJFF);
        liveSendGiftAnimationView4.setLockText(this.LJI);
        liveSendGiftAnimationView4.setSendText(this.LJII);
        liveSendGiftAnimationView4.setRightTopSelectedLabelView(this.LJJIFFI);
        boolean z = liveSendGiftAnimationView4.f6465m;
        boolean z2 = this.LJIILIIL;
        liveSendGiftAnimationView4.f6465m = z;
        liveSendGiftAnimationView4.f6464J = z2;
        liveSendGiftAnimationView4.LJIIIZ();
        liveSendGiftAnimationView4.LIZ(this.LJIIJJI, this.LJIILJJIL, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIL, this.LJIILIIL);
        liveSendGiftAnimationView4.setUseCustomTextStyleWhenLocked(this.LJJII);
        Drawable drawable = this.LJIILL;
        if (drawable != null) {
            liveSendGiftAnimationView4.setPanelBackground(drawable);
        }
        Drawable drawable2 = this.LJIILLIIL;
        if (drawable2 != null) {
            liveSendGiftAnimationView4.setPanelTopBackground(drawable2);
        }
        if (this.LJIJ) {
            liveSendGiftAnimationView4.LIZJ(this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJIIJ);
        }
        if (!this.LJJI) {
            return;
        }
        LIZLLL();
    }

    public final void LJIIJJI(Animator.AnimatorListener listener) {
        Object obj;
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        HSImageView giftImage;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZLLL) {
            if (this.LJJ != null && (liveSendGiftAnimationView = this.LJ) != null && (giftImage = liveSendGiftAnimationView.getGiftImage()) != null) {
                giftImage.setController(this.LJJ);
            }
            LiveSendGiftAnimationView liveSendGiftAnimationView2 = this.LJ;
            if (liveSendGiftAnimationView2 != null) {
                Pair<Float, Animator> pair = liveSendGiftAnimationView2.b;
                if (pair == null || pair.second == null || (obj = pair.first) == null || ((Float) obj).floatValue() != 1.06f) {
                    PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.06f, 1.0f);
                    PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.06f, 1.0f);
                    Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
                    Pair<Float, Animator> pair2 = new Pair<>(Float.valueOf(1.06f), ObjectAnimator.ofPropertyValuesHolder(liveSendGiftAnimationView2, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2));
                    liveSendGiftAnimationView2.b = pair2;
                    ((Animator) pair2.second).setInterpolator(interpolatorCreate);
                    ((Animator) liveSendGiftAnimationView2.b.second).setDuration(200L);
                }
                TimonTransmit.android_animation_Animator_addListener((Animator) liveSendGiftAnimationView2.b.second, listener);
                ((Animator) liveSendGiftAnimationView2.b.second).start();
            }
        }
    }

    public final void LJFF(boolean z, boolean z2) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        if (this.LIZLLL && (liveSendGiftAnimationView = this.LJ) != null) {
            liveSendGiftAnimationView.f6465m = z;
            liveSendGiftAnimationView.f6464J = z2;
            liveSendGiftAnimationView.LJIIIZ();
        }
        this.LJIILIIL = z2;
    }

    public C1652000syx(ViewStub viewStub, int i, int i2) {
        this.LIZ = viewStub;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }

    public final void LIZ(int i, int i2, IImageModel iImageModel, IImageModel iImageModel2, String diamond, String send, boolean z) {
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        Intrinsics.checkNotNullParameter(diamond, "diamond");
        Intrinsics.checkNotNullParameter(send, "send");
        if (this.LIZLLL && (liveSendGiftAnimationView = this.LJ) != null) {
            liveSendGiftAnimationView.LIZ(i, i2, iImageModel, iImageModel2, diamond, send, z);
        }
        this.LJIIIIZZ = iImageModel;
        this.LJIIIZ = iImageModel2;
        this.LJIIJ = diamond;
        this.LJIIJJI = i;
        this.LJIIL = send;
        this.LJIILIIL = z;
        this.LJIILJJIL = i2;
    }
}
