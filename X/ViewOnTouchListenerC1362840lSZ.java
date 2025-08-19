package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS213S0100000_29;
import Y.AUListenerS224S0200000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class ViewOnTouchListenerC1362840lSZ extends PopupWindow implements InterfaceC1381950lxO, View.OnTouchListener {
    public boolean A;
    public boolean B;
    public float C;
    public float D;
    public final float E;
    public final FragmentActivity a;
    public final ICommentInputManager b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final View j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3265m;
    public final List<View> n;
    public final List<View> o;
    public final List<BaseEmoji> p;
    public View q;
    public ImageView r;
    public DuxImageView s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f3266t;
    public AnimatorSet u;
    public AnimatorSet v;
    public AnimatorSet w;
    public View x;
    public View y;
    public boolean z;

    public final void LIZ() {
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(1.0f, 0.0f, 1.0f, 1.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.k.getMeasuredWidth(), this.g);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(interpolatorC699100RNp);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 71));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.k.getAlpha(), 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 78));
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lQ9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.LJ();
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lQ5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat);
        animatorSet.start();
    }

    public final void LJ() {
        DuxImageView duxImageView = this.s;
        if (duxImageView != null) {
            duxImageView.setAlpha(0.0f);
        }
        ImageView imageView = this.r;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
            imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        }
        View view = this.q;
        if (view != null) {
            view.setAlpha(1.0f);
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        this.B = true;
        this.A = false;
        LJ();
        AnimatorSet animatorSet = this.u;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.v;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = this.w;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = this.u;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.v;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        AnimatorSet animatorSet6 = this.w;
        if (animatorSet6 != null) {
            animatorSet6.cancel();
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    public final int LIZIZ(View view) {
        int i = 0;
        for (View view2 : this.n) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(view2, view)) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    @Override // X.InterfaceC1381950lxO
    public void onCoverTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.y = LIZJ(motionEvent);
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2 && !Intrinsics.areEqual(this.x, this.y)) {
                LJII(this.y);
            }
        } else {
            LIZLLL(this.y);
        }
        this.x = this.y;
    }

    public final View LIZJ(MotionEvent motionEvent) {
        int rawX;
        int rawY;
        for (View view : this.n) {
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            if (motionEvent != null) {
                rawX = (int) motionEvent.getRawX();
                rawY = (int) motionEvent.getRawY();
            } else {
                rawX = 0;
                rawY = 0;
            }
            int i = iArr[0];
            int i2 = this.c;
            if (rawX > i - i2 && rawX < i + i2 + view.getWidth()) {
                int i3 = iArr[1];
                int i4 = this.d;
                if (rawY > i3 - i4 && rawY < i3 + i4 + view.getHeight()) {
                    return view;
                }
            }
        }
        return null;
    }

    public final void LJII(View view) {
        LJFF(this.l, this.h);
        LJFF(this.k, this.h);
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            LJFF(view2, this.e);
            int i = this.e;
            Intrinsics.checkNotNullParameter(view2, "<this>");
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        if (view != null) {
            LJFF(view, this.f);
            int i2 = this.f;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            LJFF(this.l, this.i);
            LJFF(this.k, this.i);
        }
        View view3 = this.j;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setInterpolator((TimeInterpolator) new SpringInterpolator(0.862f));
        autoTransition.setDuration(664L);
        TransitionManager.beginDelayedTransition((ViewGroup) view3, autoTransition);
    }

    public final void LIZLLL(View view) {
        List listEmptyList;
        int width;
        int height;
        float width2;
        ViewGroup viewGroup;
        if (view == null) {
            return;
        }
        int i = 2;
        if (view instanceof RemoteImageView) {
            BaseEmoji baseEmoji = (BaseEmoji) ((ArrayList) this.p).get(LIZIZ(view));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ConstraintSet constraintSet = new ConstraintSet();
            View view2 = this.j;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintSet.clone((ConstraintLayout) view2);
            ((ArrayList) this.o).add(view);
            int i2 = 0;
            do {
                RemoteImageView remoteImageView = new RemoteImageView(this.a);
                remoteImageView.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(remoteImageView, "com.ss.android.ugc.aweme.feed.ui.FeedCommentLongPressPopupWindow.addParabolaViews()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                EmojiViewHelper.LIZ(remoteImageView, baseEmoji);
                constraintSet.connect(remoteImageView.getId(), 6, view.getId(), 6);
                constraintSet.connect(remoteImageView.getId(), 7, view.getId(), 7);
                constraintSet.connect(remoteImageView.getId(), 3, view.getId(), 3);
                constraintSet.connect(remoteImageView.getId(), 4, view.getId(), 4);
                ((ArrayList) this.o).add(remoteImageView);
                View view3 = this.j;
                if ((view3 instanceof ConstraintLayout) && (viewGroup = (ViewGroup) view3) != null) {
                    viewGroup.addView(remoteImageView);
                }
                i2++;
            } while (i2 < 2);
        }
        final View view4 = this.y;
        if (view4 != null) {
            InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(1.0f, 0.0f, 1.0f, 1.0f);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.k.getMeasuredWidth(), this.g);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.setInterpolator(interpolatorC699100RNp);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 72));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.k.getAlpha(), 0.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS224S0200000_29(view4, this, 1));
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.o).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view5 = (View) next;
                Rect rect = this.f3266t;
                View view6 = this.y;
                if (view5 != null && rect != null && view6 != null) {
                    long jLIZIZ = 700 - (LIZIZ(view6) * 50);
                    int width3 = view6.getWidth();
                    ImageView imageView = this.r;
                    if (imageView != null) {
                        width = imageView.getWidth();
                    } else {
                        width = 0;
                    }
                    int i5 = (width3 - width) / i;
                    int height2 = view6.getHeight();
                    ImageView imageView2 = this.r;
                    if (imageView2 != null) {
                        height = imageView2.getHeight();
                    } else {
                        height = 0;
                    }
                    int i6 = (height2 - height) / i;
                    Point point = new Point();
                    int i7 = rect.left;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view6, new int[2]);
                    Point point2 = new Point((i7 - ((int) (r0[0] - (((1 - 1.0f) * view6.getWidth()) / 2)))) - i5, (rect.top - LJIIIIZZ(1.0f, view6)) - i6);
                    float f = (point2.x - point.x) / jLIZIZ;
                    if (f == 0.0f) {
                        width2 = jLIZIZ / 10;
                    } else {
                        width2 = (view6.getWidth() / 2) / f;
                    }
                    long size = (long) (((((ArrayList) this.o).size() - i3) - 1) * width2);
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<Point>() { // from class: X.0Dtm
                        @Override // android.animation.TypeEvaluator
                        public final Point evaluate(float f2, Point point3, Point point4) {
                            Point startValue = point3;
                            Point endValue = point4;
                            Intrinsics.checkNotNullParameter(startValue, "startValue");
                            Intrinsics.checkNotNullParameter(endValue, "endValue");
                            return new Point((int) ((endValue.x - startValue.x) * f2), (int) ((0.25d - Math.pow(f2 - 0.5d, 2.0d)) * (-800)));
                        }
                    }, point, point2);
                    valueAnimatorOfObject.setDuration(jLIZIZ);
                    valueAnimatorOfObject.setStartDelay(size);
                    valueAnimatorOfObject.addUpdateListener(new AUListenerS193S0100000_6(view5, 8));
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    long j = 6;
                    valueAnimatorOfFloat2.setDuration(jLIZIZ / j);
                    valueAnimatorOfFloat2.setStartDelay(((5 * jLIZIZ) / j) + size);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view5, 158));
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    long j2 = jLIZIZ / 2;
                    valueAnimatorOfFloat3.setDuration(j2);
                    valueAnimatorOfFloat3.setStartDelay(size + j2);
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(view5, 159));
                    listEmptyList = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfObject, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
                i3 = i4;
                i = 2;
            }
            float[] fArr = new float[i];
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat4.setDuration(664L);
            valueAnimatorOfFloat4.setInterpolator(new SpringInterpolator(0.862f));
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS213S0100000_29(this, 75));
            float[] fArr2 = new float[i];
            // fill-array-data instruction
            fArr2[0] = 1.0f;
            fArr2[1] = 0.0f;
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(fArr2);
            valueAnimatorOfFloat5.setDuration(200L);
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS213S0100000_29(this, 74));
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, this.e / view4.getWidth());
            valueAnimatorOfFloat6.setDuration(664L);
            valueAnimatorOfFloat6.setInterpolator(new SpringInterpolator(0.862f));
            valueAnimatorOfFloat6.addUpdateListener(new AUListenerS189S0100000_1(view4, 157));
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(this.e / view4.getWidth(), 0.0f);
            valueAnimatorOfFloat7.setDuration(200L);
            valueAnimatorOfFloat7.addUpdateListener(new AUListenerS189S0100000_1(view4, 156));
            ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat8.setDuration(200L);
            valueAnimatorOfFloat8.addUpdateListener(new AUListenerS189S0100000_1(view4, BalanceExecutionNormalLow.ID));
            ValueAnimator valueAnimatorOfFloat9 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat9.setDuration(200L);
            valueAnimatorOfFloat9.addUpdateListener(new AUListenerS213S0100000_29(this, 73));
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lIX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    ImageView imageView3 = this.a.r;
                    if (imageView3 != null) {
                        imageView3.setAlpha(1.0f);
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lQ7
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = this.a;
                    viewOnTouchListenerC1362840lSZ.A = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewOnTouchListenerC1362840lSZ);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat4, valueAnimatorOfFloat7, valueAnimatorOfFloat8);
            this.w = animatorSet;
            AnimatorSet animatorSet2 = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0lLb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    view4.setAlpha(1.0f);
                    view4.setPivotX(r1.getWidth() / 2);
                    view4.setPivotY(r1.getHeight());
                    ImageView imageView3 = this.r;
                    if (imageView3 != null) {
                        imageView3.setPivotX(imageView3.getWidth() / 2);
                    }
                    ImageView imageView4 = this.r;
                    if (imageView4 != null) {
                        imageView4.setPivotY(imageView4.getHeight());
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0lIY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    View view7 = view4;
                    final ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = this;
                    TimonTransmit.android_view_View_postDelayed(view7, new Runnable() { // from class: X.0lIZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnimatorSet animatorSet3;
                            ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ2 = viewOnTouchListenerC1362840lSZ;
                            if (!viewOnTouchListenerC1362840lSZ2.B && (animatorSet3 = viewOnTouchListenerC1362840lSZ2.w) != null) {
                                animatorSet3.start();
                            }
                        }
                    }, 600L);
                }
            });
            animatorSet2.playTogether(valueAnimatorOfFloat5, valueAnimatorOfFloat6, valueAnimatorOfFloat9);
            this.v = animatorSet2;
            AnimatorSet animatorSet3 = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0lQ8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = this.a;
                    viewOnTouchListenerC1362840lSZ.A = true;
                    viewOnTouchListenerC1362840lSZ.LJ();
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0lIa
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    AnimatorSet animatorSet4;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = this.a;
                    if (!viewOnTouchListenerC1362840lSZ.B && (animatorSet4 = viewOnTouchListenerC1362840lSZ.v) != null) {
                        animatorSet4.start();
                    }
                }
            });
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfInt, valueAnimatorOfFloat);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                listMutableListOf.add(it3.next());
            }
            animatorSet3.playTogether(listMutableListOf);
            animatorSet3.start();
            this.u = animatorSet3;
        }
        BaseEmoji baseEmoji2 = (BaseEmoji) ((ArrayList) this.p).get(LIZIZ(view));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(baseEmoji2.getText());
        sb.append(baseEmoji2.getText());
        sb.append(baseEmoji2.getText());
        this.b.X9(StringBuilderCache.release(sb), null, null, null);
    }

    public final void LJI(View anchorView) {
        int i;
        int iLIZ;
        Drawable drawableMutate;
        float scaleX;
        float scaleY;
        Drawable drawable;
        float scaleY2;
        float scaleX2;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.q = anchorView;
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(anchorView, R.id.d_j_res_0x7f0a2055);
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        float fLJ = c2265751DfW.LJ();
        ImageView imageView = this.r;
        if (imageView != null) {
            View view = this.q;
            if (view != null) {
                scaleY2 = view.getScaleY() * fLJ;
            } else {
                scaleY2 = 1.0f;
            }
            int iLJIIIIZZ = LJIIIIZZ(scaleY2, imageView);
            View view2 = this.q;
            if (view2 != null) {
                scaleX2 = view2.getScaleX() * fLJ;
            } else {
                scaleX2 = 1.0f;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(imageView, new int[2]);
            this.f3266t = new Rect((int) (r0[0] - (((1 - scaleX2) * imageView.getWidth()) / 2)), iLJIIIIZZ, 0, 0);
        }
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Rect rect = this.f3266t;
        if (rect != null) {
            i = rect.top;
        } else {
            i = 0;
        }
        layoutParams2.topMargin = (i - this.j.getMeasuredHeight()) + ((this.k.getMeasuredHeight() + this.e) / 2);
        C1068910doU c1068910doU = C1068910doU.LIZIZ;
        if (c1068910doU.LIZIZ(this.a) && IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(this.a)) {
            iLIZ = c1068910doU.LIZ(this.a);
        } else {
            iLIZ = 0;
        }
        layoutParams2.rightMargin = iLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchorView, 0, 0, 0);
        ImageView imageView2 = this.r;
        if (imageView2 != null && (drawable = imageView2.getDrawable()) != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        DuxImageView duxImageView = new DuxImageView(this.a, null, 6, 0);
        duxImageView.setAlpha(0.85f);
        View view3 = this.q;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        float fLJ2 = c2265751DfW.LJ();
        View view4 = this.q;
        if (view4 != null) {
            scaleX = view4.getScaleX() * fLJ2;
        } else {
            scaleX = 1.0f;
        }
        duxImageView.setScaleX(scaleX);
        View view5 = this.q;
        if (view5 != null) {
            scaleY = view5.getScaleY() * fLJ2;
        } else {
            scaleY = 1.0f;
        }
        duxImageView.setScaleY(scaleY);
        duxImageView.setImageDrawable(drawableMutate);
        this.s = duxImageView;
        ImageView imageView3 = this.r;
        if (imageView3 != null) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(imageView3.getWidth(), imageView3.getHeight());
            Rect rect2 = this.f3266t;
            if (rect2 != null) {
                layoutParams3.setMarginStart(rect2.left);
                layoutParams3.topMargin = rect2.top;
                View contentView = getContentView();
                Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.widget.FrameLayout");
                ((ViewGroup) contentView).addView(this.s, 1, layoutParams3);
            }
        }
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(0.4f, 0.0f, 0.2f, 1.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.g, this.k.getMeasuredWidth());
        long j = 200;
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(interpolatorC699100RNp);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 76));
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.k, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
        arrayList.add(objectAnimatorOfFloat);
        Iterator it = ((ArrayList) this.n).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(next, "alpha", 0.0f, 1.0f);
            int size = ((ArrayList) this.n).size();
            objectAnimatorOfFloat2.setDuration(j);
            objectAnimatorOfFloat2.setStartDelay(((size - 1) - i2) * 20);
            objectAnimatorOfFloat2.setInterpolator(interpolatorC699100RNp);
            arrayList.add(objectAnimatorOfFloat2);
            i2 = i3;
            j = 200;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f3265m, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(100L);
        objectAnimatorOfFloat3.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 0.2f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfInt, objectAnimatorOfFloat3);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            listMutableListOf.add(it2.next());
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lJQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                Iterator<View> it3 = this.a.n.iterator();
                while (it3.hasNext()) {
                    it3.next().setAlpha(0.0f);
                }
                this.a.k.setAlpha(0.0f);
                this.a.f3265m.setAlpha(0.0f);
                ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = this.a;
                viewOnTouchListenerC1362840lSZ.LJFF(viewOnTouchListenerC1362840lSZ.k, viewOnTouchListenerC1362840lSZ.g);
            }
        });
        animatorSet.playTogether(listMutableListOf);
        animatorSet.start();
    }

    public final void LJFF(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final int LJIIIIZZ(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        int height = (int) (r0[1] - (((1 - f) * view.getHeight()) / 2));
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return height - iPadCommonServiceDelegate.LJIJI(context);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (view == null || motionEvent == null || this.A) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.y = LIZJ(motionEvent);
        Runnable runnable = new Runnable() { // from class: X.0lSa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1381940lxN.LIZ(this.a.a);
                ViewOnTouchListenerC1362840lSZ viewOnTouchListenerC1362840lSZ = this.a;
                viewOnTouchListenerC1362840lSZ.LJII(viewOnTouchListenerC1362840lSZ.y);
                this.a.z = true;
            }
        };
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        Handler handler = view.getHandler();
                        if (handler != null) {
                            QmiHandler.removeCallbacksAndMessages2(handler, null);
                        }
                        this.z = false;
                    }
                } else if (Math.abs(x - this.C) > this.E || Math.abs(y - this.D) > this.E) {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        QmiHandler.removeCallbacksAndMessages2(handler2, null);
                    }
                    if (this.z && !Intrinsics.areEqual(this.x, this.y)) {
                        LJII(this.y);
                    }
                }
            } else {
                if (!this.z && this.y == null) {
                    LIZ();
                }
                Handler handler3 = view.getHandler();
                if (handler3 != null) {
                    QmiHandler.removeCallbacksAndMessages2(handler3, null);
                }
                LIZLLL(this.y);
                this.z = false;
            }
        } else {
            Handler handler4 = view.getHandler();
            if (handler4 != null) {
                handler4.postDelayed(runnable, 300L);
            }
            this.z = false;
        }
        this.C = x;
        this.D = y;
        this.x = this.y;
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1362840lSZ(FragmentActivity activity, Fragment fragment, ICommentInputManager commentInputManager) {
        RemoteImageView remoteImageView;
        super(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0823, (ViewGroup) null), -1, -1);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(commentInputManager, "commentInputManager");
        this.a = activity;
        this.b = commentInputManager;
        this.c = DuxUnitExtensionKt.dp2px(4);
        this.d = DuxUnitExtensionKt.dp2px(8);
        this.e = DuxUnitExtensionKt.dp2px(36);
        this.f = DuxUnitExtensionKt.dp2px(52);
        this.g = DuxUnitExtensionKt.dp2px(56);
        this.h = DuxUnitExtensionKt.dp2px(CameraPositionSearchWaitTime.DEFAULT);
        this.i = DuxUnitExtensionKt.dp2px(216);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.azq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.yoo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.p5w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f3265m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ArrayList arrayList = new ArrayList();
        this.n = arrayList;
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.E = 1.0f;
        setOutsideTouchable(true);
        setFocusable(true);
        int i = 0;
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.lfs), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.lft), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.lfu), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.lfv)}));
        CommentService.LIZ.getClass();
        List<BaseEmoji> listLIZIZ = EmojiServiceProxy.get().getSmallService().LIZIZ(activity, CommentServiceImpl.LLLL().LJJIJL().subList(0, 4), null);
        Iterator<T> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            ((ArrayList) this.p).add(it.next());
        }
        for (View view : this.n) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view2 = view;
            if (view2 instanceof RemoteImageView) {
                remoteImageView = (RemoteImageView) view2;
            } else {
                remoteImageView = null;
            }
            EmojiViewHelper.LIZ(remoteImageView, listLIZIZ.get(i));
            i = i2;
        }
        this.k.setBackgroundResource(R.drawable.__res_0x7f08159b);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f3265m, new ACListenerS40S0100000_2(this, 2155));
    }
}
