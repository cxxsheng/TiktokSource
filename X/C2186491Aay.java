package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Aay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186491Aay {
    public static final /* synthetic */ int LJI = 0;
    public final View LIZ;
    public final int LIZIZ;
    public View LIZJ;
    public String LIZLLL;
    public ImageView LJ;
    public String LJFF;

    public final void LIZ() {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (this.LIZLLL != null) {
            i = 1;
        } else if (Intrinsics.areEqual(this.LJFF, "type_empty")) {
            i = 100;
        } else {
            i = LivePhotoEditExperiments.DEFAULT;
        }
        long j = i;
        View view = this.LIZJ;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoj)) != null && (viewPropertyAnimatorAnimate = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(j)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.1Ab1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.LIZJ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        })) != null) {
            listener.start();
        }
    }

    public final void LIZIZ(String str) {
        SmartImageView smartImageView;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    View view = this.LIZJ;
                    if (view != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoj)) != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smartImageView, new View.OnTouchListener() { // from class: X.1Ab6
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                return true;
                            }
                        });
                        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(str));
                        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLIZJ.into(smartImageView);
                        lightenImageRequestBuilderLIZJ.display();
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.pla110", "lopic", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        ImageView imageView = this.LJ;
        if (imageView == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new View.OnTouchListener() { // from class: X.1Ab5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f085122);
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
        lightenImageRequestBuilderLoad.intoImageView(this.LJ);
        lightenImageRequestBuilderLoad.callerId(String.valueOf(this.LIZIZ));
        lightenImageRequestBuilderLoad.display();
    }

    public C2186491Aay(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = i;
    }

    public final void LIZJ(String str, String type) {
        final ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        View view;
        Intrinsics.checkNotNullParameter(type, "type");
        String str2 = this.LJFF;
        if (str2 != null && Intrinsics.areEqual(str2, type) && (view = this.LIZJ) != null && view.getVisibility() == 0) {
            return;
        }
        this.LJFF = type;
        this.LIZLLL = str;
        if (this.LIZJ == null) {
            this.LIZJ = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, this.LIZIZ)).inflate();
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        String str3 = this.LIZLLL;
        final SmartImageView smartImageView = null;
        if (str3 == null) {
            boolean zAreEqual = Intrinsics.areEqual(this.LJFF, "type_empty");
            int i = R.id.hol;
            if (zAreEqual) {
                View view3 = this.LIZJ;
                if (view3 != null && (imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hol)) != null) {
                    imageView3.setVisibility(8);
                }
                View view4 = this.LIZJ;
                if (view4 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.hok)) != null) {
                    imageView2.setVisibility(8);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(this.LJFF, "type_small_logo")) {
                i = R.id.hok;
            }
            View view5 = this.LIZJ;
            if (view5 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, i)) != null) {
                imageView.setVisibility(0);
                TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.05Yi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.width = imageView.getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
                    }
                });
            } else {
                imageView = null;
            }
            this.LJ = imageView;
            LIZIZ(null);
        } else {
            LIZIZ(str3);
        }
        if (!Intrinsics.areEqual(this.LJFF, "type_empty")) {
            View view6 = this.LIZJ;
            if (view6 != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.hoj)) != null) {
                smartImageView.setVisibility(8);
                smartImageView.setAlpha(0.0f);
            }
            View view7 = this.LIZJ;
            if (view7 != null) {
                TimonTransmit.android_view_View_post(view7, new Runnable() { // from class: X.03fQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final SmartImageView smartImageView2 = smartImageView;
                        if (smartImageView2 != null) {
                            smartImageView2.animate().alpha(1.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.03fP
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    smartImageView2.setVisibility(0);
                                }
                            }).start();
                        }
                    }
                });
            }
        }
    }
}
