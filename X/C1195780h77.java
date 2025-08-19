package X;

import Y.ACListenerS15S0201000_26;
import Y.ATListenerS632S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionBgAnimLeakExp;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0h77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195780h77 extends ScrollBackgroundHolder {
    public C837530Wma LJJIJIIJIL;
    public RelativeLayout LJJIJIL;
    public Integer LJJIZ;
    public boolean LJJJ;
    public int LJJIJL = -1;
    public PointF LJJIJLIJ = new PointF(0.0f, 0.0f);
    public final PointF LJJIL = new PointF(0.0f, 0.0f);
    public final List<AnimatorSet> LJJJI = Collections.synchronizedList(new ArrayList());
    public final float LJJJIL = C850710XIs.LIZIZ(32);
    public final float LJJJJ = C850710XIs.LIZIZ(32);
    public final ATListenerS632S0100000_26 LJJJJI = new ATListenerS632S0100000_26(this, 11);

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder, X.InterfaceC1194750h5S
    public final void onDestroy() {
        LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        LJIJJ(this.LIZLLL, this.LJ, this.LJJIJIIJIL);
        LJIJJ(this.LIZLLL, this.LJ, this.LJJIJIL);
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder, X.InterfaceC1194750h5S
    public final void detach() {
        super.detach();
        RelativeLayout relativeLayout = this.LIZLLL;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relativeLayout, this.LJJIJIIJIL);
        }
        RelativeLayout relativeLayout2 = this.LIZLLL;
        if (relativeLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(relativeLayout2, this.LJJIJIL);
        }
    }

    public final void LJIJJLI() {
        List<AnimatorSet> backgroundDotsAnimators = this.LJJJI;
        Intrinsics.checkNotNullExpressionValue(backgroundDotsAnimators, "backgroundDotsAnimators");
        for (AnimatorSet animatorSet : backgroundDotsAnimators) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
        this.LJJJI.clear();
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIJI(boolean z) {
        C837530Wma c837530Wma = this.LJJIJIIJIL;
        if (c837530Wma != null) {
            c837530Wma.setNeedAnimation(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIILLIIL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C837530Wma c837530Wma = this.LJJIJIIJIL;
        if (c837530Wma != null) {
            c837530Wma.setBitmap(bitmap);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIIZILJ(int i) {
        List<RectF> listGl1;
        FragmentActivity activity;
        VisualSearchResultViewModel visualSearchResultViewModel;
        MutableLiveData<Bitmap> mutableLiveData;
        Bitmap value;
        final AnimatorSet animatorSet;
        super.LJIIZILJ(i);
        RelativeLayout relativeLayout = this.LJJIJIL;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(relativeLayout);
        }
        LJIJJLI();
        C837530Wma c837530Wma = this.LJJIJIIJIL;
        if (c837530Wma != null) {
            c837530Wma.setDetection(null);
        }
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.LJIILJJIL;
        if (visualSearchResultViewModel2 != null && (listGl1 = visualSearchResultViewModel2.gl1(this.LIZIZ)) != null) {
            int i2 = 0;
            for (Object obj : listGl1) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RectF rectF = (RectF) obj;
                if (i2 == i) {
                    C837530Wma c837530Wma2 = this.LJJIJIIJIL;
                    if (c837530Wma2 != null) {
                        c837530Wma2.setDetection(rectF);
                    }
                } else {
                    Fragment fragment = this.LIZJ;
                    if (fragment != null && (activity = fragment.getActivity()) != null && (visualSearchResultViewModel = this.LJIILJJIL) != null && (mutableLiveData = visualSearchResultViewModel.b) != null && (value = mutableLiveData.getValue()) != null) {
                        float width = value.getWidth() * this.LJFF;
                        float height = value.getHeight() * this.LJFF;
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) this.LJJJJ, (int) this.LJJJIL);
                        ImageView imageView = new ImageView(activity);
                        imageView.setImageResource(R.drawable.__res_0x7f08273c);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                        ImageView imageView2 = new ImageView(activity);
                        imageView2.setImageResource(R.drawable.__res_0x7f08273c);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams3.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams3);
                        InterpolatorC836940Wld interpolatorC836940Wld = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
                        InterpolatorC836940Wld interpolatorC836940Wld2 = new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.play(ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 1.125f)).with(ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 1.125f)).before(ObjectAnimator.ofFloat(imageView, "scaleX", 1.125f, 1.0f)).before(ObjectAnimator.ofFloat(imageView, "scaleY", 1.125f, 1.0f));
                        animatorSet2.setDuration(1000L);
                        animatorSet2.setInterpolator(interpolatorC836940Wld);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        AnimatorSet.Builder builderPlay = animatorSet3.play(ObjectAnimator.ofFloat(imageView2, "alpha", 0.65f, 0.0f));
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "scaleX", 1.0f, 2.0f);
                        objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld2);
                        AnimatorSet.Builder builderWith = builderPlay.with(objectAnimatorOfFloat);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "scaleY", 1.0f, 2.0f);
                        objectAnimatorOfFloat2.setInterpolator(interpolatorC836940Wld2);
                        builderWith.with(objectAnimatorOfFloat2);
                        animatorSet3.setDuration(2000L);
                        if (((Boolean) SearchVisionBgAnimLeakExp.LIZ.getValue()).booleanValue()) {
                            animatorSet = new AnimatorSet();
                            final WeakReference weakReference = new WeakReference(animatorSet);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03ij
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    AnimatorSet animatorSet4 = weakReference.get();
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                }
                            });
                            animatorSet.playTogether(animatorSet2, animatorSet3);
                        } else {
                            animatorSet = new AnimatorSet();
                            animatorSet.play(animatorSet2).with(animatorSet3);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03ZH
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    animatorSet.start();
                                }
                            });
                        }
                        FrameLayout frameLayout = new FrameLayout(activity);
                        frameLayout.setTranslationX((rectF.centerX() * width) - (frameLayout.getWidth() / 2));
                        frameLayout.setTranslationY((rectF.centerY() * height) - (frameLayout.getHeight() / 2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS15S0201000_26(this, rectF, i2, 3));
                        frameLayout.addView(imageView2);
                        frameLayout.addView(imageView);
                        RelativeLayout relativeLayout2 = this.LJJIJIL;
                        if (relativeLayout2 != null) {
                            relativeLayout2.addView(frameLayout, layoutParams);
                        }
                        animatorSet.start();
                        this.LJJJI.add(animatorSet);
                    }
                }
                i2 = i3;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.ScrollBackgroundHolder
    public final void LJIILL(Fragment fragment, RelativeLayout relativeLayout, ImageView imageView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (relativeLayout == null || imageView == null) {
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C837530Wma c837530Wma = new C837530Wma(activity);
            this.LJJIJIIJIL = c837530Wma;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c837530Wma, this.LJJJJI);
        }
        FragmentActivity activity2 = fragment.getActivity();
        if (activity2 != null) {
            this.LJJIJIL = new RelativeLayout(activity2);
        }
        super.LJIILL(fragment, relativeLayout, imageView);
    }

    public final void LJIJJ(RelativeLayout relativeLayout, ImageView imageView, View view) {
        if (relativeLayout == null || imageView == null || view == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(5, imageView.getId());
        layoutParams.addRule(6, imageView.getId());
        layoutParams.addRule(7, imageView.getId());
        layoutParams.addRule(8, imageView.getId());
        relativeLayout.addView(view, layoutParams);
    }
}
