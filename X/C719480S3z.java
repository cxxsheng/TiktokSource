package X;

import Y.AObserverS247S0100000_17;
import Y.AUListenerS0S0114001_17;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.gesture.EditGestureViewModel;
import com.ss.android.vesdk.VESize;
import t.TimonTransmit;

/* renamed from: X.0S3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C719480S3z extends Fragment implements SceneInterface {
    public static final /* synthetic */ int o = 0;
    public LiveData<C719460S3x> c;
    public C0S1E d;
    public C0S42 e;
    public SurfaceView f;
    public ImageView g;
    public int h;
    public boolean j;
    public C0S41 k;
    public EditGestureViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public int f2134m = UserPublishActiveness.INVALID_VALUE;
    public float n;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/story/shootvideo/IMEditFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMEditFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.d.LJ();
        super.onDestroy();
    }

    public C719480S3z() {
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        videoPublishEditModel.setVideoEditorType(0);
        this.d = new C0S1E(videoPublishEditModel);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        C0S1H c0s1h;
        super.onStart();
        if (this.j) {
            C0S1E c0s1e = this.d;
            if (c0s1e == null) {
                c0s1h = null;
            } else {
                c0s1h = c0s1e.LJIJJ;
            }
            c0s1h.prepare();
            this.j = false;
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "VEVideoPublishEditFragment prepare");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        C0S41 c0s41 = this.k;
        if (c0s41 != null && c0s41.LIZ()) {
            C0S1E c0s1e = this.d;
            C0S1H c0s1h = null;
            if (c0s1e != null && c0s1e.LJIJJ != null) {
                if (c0s1e != null) {
                    c0s1h = c0s1e.LJIJJ;
                }
                c0s1h.LJLLLL();
                this.j = true;
                C1G59.LJIILIIL(C1776250wDM.LIZIZ, "VEVideoPublishEditFragment releaseEngine");
            }
        }
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof C0S41) {
            this.k = (C0S41) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C0S1E c0s1e = this.d;
        Context context = getContext();
        SurfaceView surfaceView = this.f;
        String str = C1390140mAb.LIZ;
        c0s1e.LIZLLL(context, this, surfaceView, C0SD0.LIZJ(), false, null);
        this.l = (EditGestureViewModel) C1AO0.LIZ(requireActivity()).LIZ(EditGestureViewModel.class);
        this.c.observe(this, new AObserverS247S0100000_17(this, 25));
        this.c.observe(this, new C718700S0z());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = new SurfaceView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.f);
        this.g = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.g);
        this.g.setScaleType(ImageView.ScaleType.FIT_XY);
        return frameLayout;
    }

    public final void vV(final int i, int i2, int i3, boolean z) {
        float f = i2;
        float f2 = i3;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f, f2);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        if (z) {
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0S40
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.b.d.LJIJJ.setBackgroundColor(i);
                    this.b.d.LJIJI.LIZJ(false, false);
                }
            });
        }
        getView().startAnimation(translateAnimation);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 7));
        valueAnimatorOfFloat.start();
    }

    public final void uV(final int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        float f;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        if (!z) {
            this.d.LJIJI.LIZJ(z2, false);
            this.d.LJIJJ.setBackgroundColor(i);
            if (C2268221DjV.LIZ().LJIIZILJ().LJJIJ(getActivity())) {
                C2268221DjV.LIZ().LJIIZILJ().LJIILIIL(i, getActivity());
            }
        } else if (C2268221DjV.LIZ().LJIIZILJ().LJJIJ(getActivity())) {
            C2268221DjV.LIZ().LJIIZILJ().LJIILIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0603d9), getActivity());
        }
        int width = getView().getWidth();
        VESize vESizeLJJ = this.d.LJIJJ.LJJ();
        int i9 = vESizeLJJ.height;
        int i10 = vESizeLJJ.width;
        float f2 = i9;
        float f3 = i10 / f2;
        if (i4 > i9) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getView().getLayoutParams();
            if (z) {
                i8 = (-(((((C706770RhA.LIZJ(getContext()) - i2) - i3) - i9) / 2) + i2)) - marginLayoutParams.topMargin;
                i7 = 0;
            } else {
                i7 = (-(((((C706770RhA.LIZJ(getContext()) - i2) - i3) - i9) / 2) + i2)) - marginLayoutParams.topMargin;
                i8 = 0;
            }
            vV(i, i8, i7, z);
            this.l.Yk1(i7);
        } else {
            if (z) {
                f = i4;
            } else {
                f = f2;
                f2 = i4;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0114001_17(this, z, i9, i10, f3, width, i2, 2));
            if (z) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0S3w
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        this.b.d.LJIJJ.setBackgroundColor(i);
                        this.b.d.LJIJI.LIZJ(false, false);
                    }
                });
            }
            valueAnimatorOfFloat.start();
            if (!C542540L9l.LIZIZ(i10, i9)) {
                if (!z) {
                    this.h = ((ViewGroup.MarginLayoutParams) getView().getLayoutParams()).topMargin - i2;
                    i6 = -this.h;
                    i5 = 0;
                } else {
                    i5 = -this.h;
                    i6 = 0;
                }
                vV(i, i5, i6, z);
            }
        }
        C0S1H c0s1h = this.d.LJIJJ;
        if (!z && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        c0s1h.LJIIL(z4);
    }
}
