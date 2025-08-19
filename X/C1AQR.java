package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageCodecType;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.TrackAnchorType;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.1AQR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AQR extends FrameLayout {
    public DuxTextView a;
    public LinearLayout b;
    public ImageView c;
    public AsyncImageView d;
    public DuxImageView e;
    public final AnimatorSet f;
    public WeakReference<ViewTreeObserver.OnPreDrawListener> g;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LIZIZ();
        super.onDetachedFromWindow();
        this.f.cancel();
    }

    public final void LIZIZ() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        Object objCreateFailure;
        ViewTreeObserver viewTreeObserver;
        WeakReference<ViewTreeObserver.OnPreDrawListener> weakReference = this.g;
        if (weakReference != null && (onPreDrawListener = weakReference.get()) != null) {
            try {
                DuxTextView duxTextView = this.a;
                if (duxTextView != null && (viewTreeObserver = duxTextView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, onPreDrawListener);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.vie3.cov.TrackAnchorView", "removePreDrawListener", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final void LIZLLL() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            return;
        }
        ImageView imageView = this.c;
        if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
            layoutParams.width = linearLayout.getMeasuredWidth();
            layoutParams.height = linearLayout.getMeasuredHeight();
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.requestLayout();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, onClickListener);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.cov.TrackAnchorView", "com_ss_android_ugc_aweme_minilunaplayer_views_cover_TrackAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1AQS anchorViewData) {
        Intrinsics.checkNotNullParameter(anchorViewData, "anchorViewData");
        if (StringExtKt.isNotNullOrEmpty(anchorViewData.LIZ)) {
            return;
        }
        LIZIZ();
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            List<String> list = anchorViewData.LJIIIZ;
            int iIntValue = 0;
            if (list != null && !list.isEmpty()) {
                Integer num = anchorViewData.LJIIJ;
                if ((num == null || (iIntValue = num.intValue()) >= 0) && iIntValue < list.size() - 1) {
                    ViewTreeObserverOnPreDrawListenerC1077080e1f viewTreeObserverOnPreDrawListenerC1077080e1f = new ViewTreeObserverOnPreDrawListenerC1077080e1f(duxTextView, list, iIntValue);
                    this.g = new WeakReference<>(viewTreeObserverOnPreDrawListenerC1077080e1f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(duxTextView.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC1077080e1f);
                    duxTextView.setText(CollectionsKt___CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null));
                    return;
                }
                duxTextView.setText(CollectionsKt___CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null));
                return;
            }
            duxTextView.setText(anchorViewData.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AQR(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        AnimatorSet animatorSet = new AnimatorSet();
        this.f = animatorSet;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2824, this, true);
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmz);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmy);
        this.b = linearLayout;
        if (linearLayout != null) {
            linearLayout.setBackground(C1900440zRf.LJ(R.drawable.__res_0x7f084be9));
        }
        this.d = (AsyncImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmq);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmp);
        AsyncImageView asyncImageView = this.d;
        if (asyncImageView != null) {
            InterfaceC1885610z3k interfaceC1885610z3k = new InterfaceC1885610z3k() { // from class: X.1AQM
                @Override // X.InterfaceC1885610z3k
                public final void onSubmit(String str, Object obj) {
                }

                @Override // X.InterfaceC1885610z3k
                public final void LJ() {
                    final C1AQR c1aqr = this.LIZ;
                    AsyncImageView asyncImageView2 = c1aqr.d;
                    if (asyncImageView2 != null) {
                        TimonTransmit.android_view_View_post(asyncImageView2, new Runnable() { // from class: X.1AQN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1aqr.LIZLLL();
                            }
                        });
                    }
                }

                @Override // X.InterfaceC1885610z3k
                public final void LIZLLL(ImageInfo imageInfo) {
                    int height;
                    ViewGroup.LayoutParams layoutParams;
                    int width = 1;
                    if (imageInfo != null) {
                        height = imageInfo.getHeight();
                        width = imageInfo.getWidth();
                    } else {
                        height = 1;
                    }
                    AsyncImageView asyncImageView2 = this.LIZ.d;
                    if (asyncImageView2 != null) {
                        layoutParams = asyncImageView2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    int iLIZIZ = (int) ((width * C1098904Bk.LIZIZ(20)) / height);
                    if (layoutParams != null) {
                        layoutParams.height = C1098904Bk.LIZIZ(20);
                        layoutParams.width = RangesKt___RangesKt.coerceIn(iLIZIZ, C1098904Bk.LIZIZ(12), C1098904Bk.LIZIZ(64));
                    }
                    AsyncImageView asyncImageView3 = this.LIZ.d;
                    if (asyncImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(asyncImageView3, layoutParams);
                    }
                    final C1AQR c1aqr = this.LIZ;
                    AsyncImageView asyncImageView4 = c1aqr.d;
                    if (asyncImageView4 != null) {
                        TimonTransmit.android_view_View_post(asyncImageView4, new Runnable() { // from class: X.1AQO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1aqr.LIZLLL();
                            }
                        });
                    }
                }
            };
            if (!asyncImageView.c.contains(interfaceC1885610z3k)) {
                asyncImageView.c.add(interfaceC1885610z3k);
            }
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmx);
        this.c = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(C1900440zRf.LJ(R.drawable.__res_0x7f084be5));
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "scaleX", 1.0f, 1.066f);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1AQP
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
                    this.a.LIZLLL();
                }
            });
            objectAnimatorOfFloat.setDuration(2000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "scaleY", 1.0f, 1.375f);
            objectAnimatorOfFloat2.setDuration(2000L);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat3.setDuration(2000L);
            objectAnimatorOfFloat3.setRepeatCount(-1);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.setStartDelay(200L);
        }
        setClipChildren(false);
    }

    public final void LIZJ(C1AQS anchorViewData) {
        String formatUri;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(anchorViewData, "anchorViewData");
        if (!Intrinsics.areEqual(anchorViewData.LIZJ, TrackAnchorType.BI_RELATION_FOLLOW_LIKE.getType()) && !Intrinsics.areEqual(anchorViewData.LIZJ, TrackAnchorType.HIGHVALUE_FOLLOW_LIKE.getType())) {
            AsyncImageView asyncImageView = this.d;
            if (asyncImageView != null) {
                asyncImageView.setCornersRadius(0.0f);
            }
            Drawable drawableLJ = C1900440zRf.LJ(R.drawable.__res_0x7f08455a);
            if (drawableLJ != null) {
                AsyncImageView asyncImageView2 = this.d;
                if (asyncImageView2 != null) {
                    asyncImageView2.setPlaceHolderImage(drawableLJ);
                }
                AsyncImageView asyncImageView3 = this.d;
                if (asyncImageView3 != null) {
                    asyncImageView3.setFailureImage(drawableLJ);
                }
            }
        } else {
            AsyncImageView asyncImageView4 = this.d;
            if (asyncImageView4 != null) {
                asyncImageView4.setCornersRadius(100.0f);
            }
            Drawable drawableLJ2 = C1900440zRf.LJ(R.drawable.__res_0x7f08455e);
            if (drawableLJ2 != null) {
                AsyncImageView asyncImageView5 = this.d;
                if (asyncImageView5 != null) {
                    asyncImageView5.setPlaceHolderImage(drawableLJ2);
                }
                AsyncImageView asyncImageView6 = this.d;
                if (asyncImageView6 != null) {
                    asyncImageView6.setFailureImage(drawableLJ2);
                }
            }
        }
        String str = anchorViewData.LIZ;
        if (str != null) {
            LIZIZ();
            DuxTextView duxTextView = this.a;
            if (duxTextView != null) {
                duxTextView.setText(str);
            }
        } else {
            LIZ(anchorViewData);
        }
        DuxTextView duxTextView2 = this.a;
        if (duxTextView2 != null) {
            duxTextView2.requestLayout();
        }
        DuxTextView duxTextView3 = this.a;
        if (duxTextView3 != null) {
            TimonTransmit.android_view_View_post(duxTextView3, new Runnable() { // from class: X.1AQQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL();
                }
            });
        }
        UrlInfo urlInfo = anchorViewData.LIZLLL;
        if (urlInfo != null) {
            formatUri = urlInfo.getFormatUri(new AbstractC1770460w41() { // from class: X.1HjO
                @Override // X.AbstractC1770460w41
                public final String LIZIZ(String hostUrl, String uri) {
                    Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    ImageCodecType.Companion.getClass();
                    String staticSuffix = ImageCodecType.WEBP.getStaticSuffix();
                    String value = ImageTemplateType.IMG_ORIGIN.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(value);
                    sb.append('.');
                    sb.append(staticSuffix);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(hostUrl);
                    sb2.append(uri);
                    sb2.append(strRelease);
                    return StringBuilderCache.release(sb2);
                }
            });
        } else {
            formatUri = null;
        }
        AsyncImageView asyncImageView7 = this.d;
        if (asyncImageView7 != null) {
            C1900440zRf.LJIIIIZZ(asyncImageView7, StringExtKt.isNotNullOrEmpty(anchorViewData.LIZJ));
        }
        if (formatUri != null && formatUri.length() != 0) {
            AsyncImageView asyncImageView8 = this.d;
            if (asyncImageView8 != null) {
                asyncImageView8.setImageURI(formatUri);
            }
        } else {
            AsyncImageView asyncImageView9 = this.d;
            if (asyncImageView9 != null) {
                asyncImageView9.setActualImageResource(R.drawable.__res_0x7f08455a);
            }
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView != null) {
            C1900440zRf.LJIIIIZZ(duxImageView, Intrinsics.areEqual(anchorViewData.LJ, Boolean.TRUE));
        }
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            Integer num = anchorViewData.LIZIZ;
            if (num != null) {
                iLIZIZ = num.intValue();
            } else {
                iLIZIZ = C1900440zRf.LIZIZ("#4D4D4D4D", C1900440zRf.LIZ(R.color.transparent, null));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iLIZIZ);
            gradientDrawable.setCornerRadius(C1098904Bk.LIZIZ(16));
            gradientDrawable.setStroke(C1098904Bk.LIZ(0.8f), C1900440zRf.LIZ(R.color.__res_0x7f0608b5, null));
            linearLayout.setBackground(gradientDrawable);
        }
        if (Intrinsics.areEqual(anchorViewData.LJI, Boolean.TRUE)) {
            DuxTextView duxTextView4 = this.a;
            if (duxTextView4 != null) {
                TimonTransmit.android_view_View_post(duxTextView4, new Runnable() { // from class: X.1AQT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.a.f.isStarted()) {
                            ImageView imageView = this.a.c;
                            if (imageView != null) {
                                C1900440zRf.LJII(imageView);
                            }
                            this.a.f.start();
                        }
                    }
                });
                return;
            }
            return;
        }
        this.f.cancel();
        ImageView imageView = this.c;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
