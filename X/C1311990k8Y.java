package X;

import Y.AUListenerS0S0107002_4;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS3S0100001_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.DraweeView;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeLockServiceImpl;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0k8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311990k8Y extends TeenAmeBaseFragment implements InterfaceC2129208Fr {
    public C2128708Fm h;
    public MediaPlayer j;
    public MediaPlayer k;
    public MediaPlayer l;
    public boolean p;
    public Map<Integer, View> g = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final String f3152m = C1532060prV.LIZJ("teen_eye_remind_globle_bgm/teen_eye_remind_globle_bgm.wav", "teen_mode_audio_asset");
    public final String n = C1532060prV.LIZJ("teen_eye_remind_remind_tts/teen_eye_remind_remind_tts.mp3", "teen_mode_audio_asset");
    public final String o = C1532060prV.LIZJ("teen_eye_remind_complete_tts/teen_eye_remind_complete_tts.mp3", "teen_mode_audio_asset");

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/commonfeed/TeenEyeRemindFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenEyeRemindFragment";
    }

    @Override // X.InterfaceC2129208Fr
    public final void ga() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.l;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
        }
        MediaPlayer mediaPlayer2 = this.j;
        if (mediaPlayer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer2);
        }
        MediaPlayer mediaPlayer3 = this.j;
        if (mediaPlayer3 != null) {
            mediaPlayer3.release();
        }
        this.j = null;
    }

    @Override // X.InterfaceC2129208Fr
    public final void nt() {
        String aid;
        Aweme aweme = C1311970k8W.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new TeenEyeRemindEvent(false, aid));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws IllegalStateException {
        super.onPause();
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
        }
        MediaPlayer mediaPlayer2 = this.k;
        if (mediaPlayer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer2);
        }
        MediaPlayer mediaPlayer3 = this.l;
        if (mediaPlayer3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer3);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws IllegalStateException {
        super.onResume();
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
        }
        if (!this.p) {
            MediaPlayer mediaPlayer2 = this.k;
            if (mediaPlayer2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer2);
            }
            this.p = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws IllegalStateException {
        super.onDestroyView();
        C2128708Fm c2128708Fm = this.h;
        if (c2128708Fm != null) {
            AnimatorSet animatorSet = c2128708Fm.i;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            CountDownTimer countDownTimer = c2128708Fm.j;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            TeenTimeLockServiceImpl.LJII().LIZLLL(c2128708Fm);
        }
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
        }
        MediaPlayer mediaPlayer2 = this.j;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.j = null;
        MediaPlayer mediaPlayer3 = this.k;
        if (mediaPlayer3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer3);
        }
        MediaPlayer mediaPlayer4 = this.k;
        if (mediaPlayer4 != null) {
            mediaPlayer4.release();
        }
        this.k = null;
        MediaPlayer mediaPlayer5 = this.l;
        if (mediaPlayer5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer5);
        }
        MediaPlayer mediaPlayer6 = this.l;
        if (mediaPlayer6 != null) {
            mediaPlayer6.release();
        }
        this.l = null;
        ((LinkedHashMap) this.g).clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String str;
        String str2;
        View viewFindViewById;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (C1311970k8W.i != null) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.bw8);
            if (view_$_findCachedViewById != null && (layoutParams3 = view_$_findCachedViewById.getLayoutParams()) != null) {
                C637230OsI c637230OsI = C1311970k8W.i;
                Intrinsics.checkNotNull(c637230OsI);
                layoutParams3.width = c637230OsI.LIZIZ;
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.bw8);
            if (view_$_findCachedViewById2 != null && (layoutParams2 = view_$_findCachedViewById2.getLayoutParams()) != null) {
                C637230OsI c637230OsI2 = C1311970k8W.i;
                Intrinsics.checkNotNull(c637230OsI2);
                layoutParams2.height = c637230OsI2.LIZJ + UnitUtils.dp2px(58.0d);
            }
            DraweeView draweeView = (DraweeView) _$_findCachedViewById(R.id.bw8);
            if (draweeView != null) {
                C637230OsI c637230OsI3 = C1311970k8W.i;
                Intrinsics.checkNotNull(c637230OsI3);
                Bitmap bitmap = c637230OsI3.LIZ;
                if (bitmap != null) {
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    RenderScript renderScriptCreate = RenderScript.create(AppContextManager.INSTANCE.getApplicationContext());
                    Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCopy);
                    ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, allocationCreateFromBitmap.getElement());
                    scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                    scriptIntrinsicBlurCreate.setRadius(25);
                    scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    allocationCreateFromBitmap.copyTo(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    renderScriptCreate.destroy();
                }
                draweeView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
        }
        C1311970k8W c1311970k8W = C1311970k8W.a;
        if (C1311970k8W.h) {
            ImmersionBar immersionBarWith = ImmersionBar.with(requireActivity());
            immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith.init();
            FragmentActivity activity = getActivity();
            if (activity != null && (viewFindViewById = activity.findViewById(R.id.z_p_res_0x7f0aaade)) != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
                layoutParams.height = 0;
            }
            UIUtils.updateLayout(_$_findCachedViewById(R.id.wuo), UnitUtils.dp2px(200.0d), UnitUtils.dp2px(110.0d));
            UIUtils.updateLayoutMargin(_$_findCachedViewById(R.id.wuo), 0, UnitUtils.dp2px(52.0d), 0, 0);
            UIUtils.updateLayoutMargin(_$_findCachedViewById(R.id.ljo), 0, 0, 0, 0);
            UIUtils.updateLayoutMargin(_$_findCachedViewById(R.id._0ap_res_0x7f0aab7f), 0, UnitUtils.dp2px(16.0d), 0, 0);
            UIUtils.updateLayoutMargin(_$_findCachedViewById(R.id.cet), 0, UnitUtils.dp2px(100.0d), 0, 0);
        }
        UiExtKt.LJIL(_$_findCachedViewById(R.id.de_), new ALambdaS888S0100000_4(this, 717));
        UiExtKt.LJIL(_$_findCachedViewById(R.id.k93), new ALambdaS888S0100000_4(this, 718));
        UiExtKt.LJIL(_$_findCachedViewById(R.id.wun), new ALambdaS888S0100000_4(this, 719));
        final C2128708Fm c2128708Fm = new C2128708Fm(this, this);
        C637230OsI c637230OsI4 = C1311970k8W.i;
        if (c637230OsI4 != null) {
            Intrinsics.checkNotNull(c637230OsI4);
            c2128708Fm.c = c637230OsI4.LIZIZ;
            C637230OsI c637230OsI5 = C1311970k8W.i;
            Intrinsics.checkNotNull(c637230OsI5);
            c2128708Fm.d = c637230OsI5.LIZJ;
            c2128708Fm.o.getLayoutParams().width = c2128708Fm.c;
            c2128708Fm.o.getLayoutParams().height = c2128708Fm.d;
            SmartImageView smartImageView = c2128708Fm.o;
            C637230OsI c637230OsI6 = C1311970k8W.i;
            Intrinsics.checkNotNull(c637230OsI6);
            smartImageView.setImageBitmap(c637230OsI6.LIZ);
            c2128708Fm.n.setBackground(c2128708Fm.f1279m);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c2128708Fm.o.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08Fu
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c2128708Fm.o.getViewTreeObserver(), this);
                    View view2 = c2128708Fm.a.getView();
                    if (view2 != null) {
                        final C2128708Fm c2128708Fm2 = c2128708Fm;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.08Fn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iDip2Px;
                                int iDip2Px2;
                                int screenWidth;
                                int screenHeight;
                                int iDip2Px3;
                                C2128708Fm c2128708Fm3 = c2128708Fm2;
                                AnimatorSet animatorSet = new AnimatorSet();
                                final C2128708Fm c2128708Fm4 = c2128708Fm2;
                                Animator[] animatorArr = new Animator[3];
                                c2128708Fm4.getClass();
                                ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setStartDelay(183L);
                                valueAnimatorOfFloat.setDuration(300L);
                                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(c2128708Fm4, 174));
                                animatorArr[0] = valueAnimatorOfFloat;
                                c2128708Fm4.f = c2128708Fm4.o.getHeight();
                                c2128708Fm4.e = c2128708Fm4.o.getWidth();
                                ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setDuration(1420L);
                                valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
                                FrameLayout frameLayout = c2128708Fm4.p;
                                if (frameLayout != null) {
                                    iDip2Px = frameLayout.getHeight();
                                } else {
                                    iDip2Px = (int) UIUtils.dip2Px(c2128708Fm4.a.getContext(), 270.0f);
                                }
                                FrameLayout frameLayout2 = c2128708Fm4.p;
                                if (frameLayout2 != null) {
                                    iDip2Px2 = frameLayout2.getWidth();
                                } else {
                                    iDip2Px2 = (int) UIUtils.dip2Px(c2128708Fm4.a.getContext(), 200.0f);
                                }
                                FrameLayout frameLayout3 = c2128708Fm4.n;
                                if (frameLayout3 != null) {
                                    screenWidth = frameLayout3.getWidth();
                                } else {
                                    screenWidth = UIUtils.getScreenWidth(c2128708Fm4.a.getContext());
                                }
                                FrameLayout frameLayout4 = c2128708Fm4.n;
                                if (frameLayout4 != null) {
                                    screenHeight = frameLayout4.getHeight();
                                } else {
                                    screenHeight = UIUtils.getScreenHeight(c2128708Fm4.a.getContext());
                                }
                                int i = iDip2Px2 - screenWidth;
                                int i2 = iDip2Px - screenHeight;
                                int i3 = (screenHeight / 2) - (iDip2Px / 2);
                                FrameLayout frameLayout5 = c2128708Fm4.p;
                                if (frameLayout5 != null) {
                                    iDip2Px3 = frameLayout5.getTop();
                                } else {
                                    iDip2Px3 = (int) UIUtils.dip2Px(c2128708Fm4.a.getContext(), 80.0f);
                                }
                                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS0S0107002_4(c2128708Fm4, screenHeight, screenWidth, i, i2, iDip2Px3 - i3, UIUtils.dip2Px(c2128708Fm4.a.getContext(), 6.0f), UIUtils.dip2Px(c2128708Fm4.a.getContext(), 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"), 2));
                                animatorArr[1] = valueAnimatorOfFloat2;
                                ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat3.setStartDelay(970L);
                                valueAnimatorOfFloat3.setDuration(500L);
                                valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
                                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS3S0100001_4(UIUtils.dip2Px(c2128708Fm4.a.getContext(), 20.0f), c2128708Fm4, 5));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.08Fp
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        final C2128708Fm c2128708Fm5 = c2128708Fm4;
                                        c2128708Fm5.k = 20;
                                        CountDownTimer countDownTimer = new CountDownTimer(20000L, 5L, new CountDownTimer.CountDownTimerListener() { // from class: X.08Fo
                                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                            public final void onStart() {
                                            }

                                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                            public final void onFinish() {
                                                c2128708Fm5.A.setVisibility(8);
                                                final C2128708Fm c2128708Fm6 = c2128708Fm5;
                                                c2128708Fm6.u.setVisibility(0);
                                                c2128708Fm6.s.setVisibility(8);
                                                c2128708Fm6.f1280t.setVisibility(8);
                                                ValueAnimator valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                                valueAnimatorOfFloat4.setDuration(250L);
                                                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS192S0100000_4(c2128708Fm6, 175));
                                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new Animator.AnimatorListener() { // from class: X.07sd
                                                    public DelegateAnimatorListener _d_p;

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationCancel(Animator animation2) {
                                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                                    }

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationRepeat(Animator animation2) {
                                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                                    }

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationStart(Animator animation2) {
                                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                                    }

                                                    @Override // android.animation.Animator.AnimatorListener
                                                    public final void onAnimationEnd(Animator animation2) {
                                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                                        C2128708Fm c2128708Fm7 = c2128708Fm6;
                                                        c2128708Fm7.getClass();
                                                        ValueAnimator valueAnimatorOfFloat5 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                                        valueAnimatorOfFloat5.setDuration(317L);
                                                        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS192S0100000_4(c2128708Fm7, 181));
                                                        valueAnimatorOfFloat5.start();
                                                        final C2128708Fm c2128708Fm8 = c2128708Fm6;
                                                        c2128708Fm8.getClass();
                                                        ValueAnimator valueAnimatorOfFloat6 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                                        valueAnimatorOfFloat6.setStartDelay(50L);
                                                        valueAnimatorOfFloat6.setDuration(500L);
                                                        valueAnimatorOfFloat6.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
                                                        valueAnimatorOfFloat6.addUpdateListener(new AUListenerS3S0100001_4(UIUtils.dip2Px(c2128708Fm8.a.getContext(), 20.0f), c2128708Fm8, 6));
                                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat6, new Animator.AnimatorListener() { // from class: X.07se
                                                            public DelegateAnimatorListener _d_p;

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationCancel(Animator animation3) {
                                                                Intrinsics.checkNotNullParameter(animation3, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationEnd(Animator animation3) {
                                                                Intrinsics.checkNotNullParameter(animation3, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationRepeat(Animator animation3) {
                                                                Intrinsics.checkNotNullParameter(animation3, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationStart(Animator animation3) {
                                                                Intrinsics.checkNotNullParameter(animation3, "animation");
                                                                c2128708Fm8.w.setVisibility(0);
                                                                c2128708Fm8.x.setVisibility(0);
                                                                UiExtKt.LIZJ(20.0f, c2128708Fm8.x);
                                                            }
                                                        });
                                                        valueAnimatorOfFloat6.start();
                                                    }
                                                });
                                                valueAnimatorOfFloat4.start();
                                                c2128708Fm5.b.ga();
                                                C1311970k8W c1311970k8W2 = C1311970k8W.a;
                                                C1311970k8W.LJ(20 - c2128708Fm5.l, "time_out");
                                            }

                                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                            public final void onTick(long j) {
                                                long j2 = j / 1000;
                                                int i4 = (int) j2;
                                                C2128708Fm c2128708Fm6 = c2128708Fm5;
                                                if (i4 != c2128708Fm6.k) {
                                                    DmtTextView dmtTextView = c2128708Fm6.f1280t;
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(j2);
                                                    sb.append('s');
                                                    dmtTextView.setText(StringBuilderCache.release(sb));
                                                }
                                                C2128708Fm c2128708Fm7 = c2128708Fm5;
                                                c2128708Fm7.k = i4;
                                                c2128708Fm7.s.setProgress((int) (((20000 - j) / 20000.0f) * 100));
                                            }
                                        });
                                        c2128708Fm5.j = countDownTimer;
                                        countDownTimer.start();
                                    }
                                });
                                animatorArr[2] = valueAnimatorOfFloat3;
                                animatorSet.playTogether(animatorArr);
                                animatorSet.start();
                                c2128708Fm3.i = animatorSet;
                            }
                        });
                    }
                }
            });
            TeenTimeLockServiceImpl.LJII().LIZJ(c2128708Fm);
        }
        this.h = c2128708Fm;
        String str3 = this.f3152m;
        if (str3 != null && str3.length() != 0 && (str = this.n) != null && str.length() != 0 && (str2 = this.o) != null && str2.length() != 0 && new File(this.f3152m).exists() && new File(this.n).exists() && new File(this.o).exists()) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(this.f3152m);
            mediaPlayer.setLooping(true);
            mediaPlayer.prepare();
            this.j = mediaPlayer;
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setDataSource(this.n);
            mediaPlayer2.setLooping(false);
            mediaPlayer2.prepare();
            this.k = mediaPlayer2;
            MediaPlayer mediaPlayer3 = new MediaPlayer();
            mediaPlayer3.setDataSource(this.o);
            mediaPlayer3.setLooping(false);
            mediaPlayer3.prepare();
            this.l = mediaPlayer3;
        }
        C1311970k8W.LJFF("time_out");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3641, viewGroup, false);
    }
}
