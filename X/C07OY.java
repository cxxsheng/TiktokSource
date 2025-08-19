package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07OY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OY extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int q = 0;
    public final C07OS a;
    public final HSImageView b;
    public final TextView c;
    public final ViewGroup d;
    public final LottieAnimationView e;
    public final TextView f;
    public final TextView g;
    public final HSImageView h;
    public final View i;
    public final TextView j;
    public final View k;
    public final DataCenter l;

    /* renamed from: m, reason: collision with root package name */
    public final ITabView.Scene f1250m;
    public boolean n;
    public VSCameraInfo o;
    public boolean p;

    public final void h2(boolean z) {
        String str;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction;
        View view = this.itemView;
        VSCameraInfo vSCameraInfo = this.o;
        if (vSCameraInfo != null) {
            str = vSCameraInfo.title;
        } else {
            str = null;
        }
        LiveAccessibilityHelper.LIZJ(view, str, true, true);
        if (z) {
            this.c.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: X.07Oc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.a.c;
                    Intrinsics.checkNotNullExpressionValue(textView, "access$getMTitle$p(...)");
                    C07OR.LIZIZ(textView, true);
                }
            }).start();
            TextView textView = this.f;
            if (textView != null && (viewPropertyAnimatorAnimate2 = textView.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(200L)) != null && (viewPropertyAnimatorWithStartAction = duration2.withStartAction(new Runnable() { // from class: X.07Of
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C07OR.LIZIZ(this.a.f, true);
                }
            })) != null) {
                viewPropertyAnimatorWithStartAction.start();
            }
            this.d.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: X.07Oh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.playAnimation();
                }
            }).withEndAction(new Runnable() { // from class: X.07OZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2;
                    ViewGroup viewGroup = this.a.d;
                    Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getMPlayingContainer$p(...)");
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                    LottieAnimationView lottieAnimationView = this.a.e;
                    Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "access$getMLivingView$p(...)");
                    UtilityKotlinExtentionsKt.LJIL(lottieAnimationView);
                    if (LiveAccessibilityHelper.LJIIIZ(this.a.itemView.getContext())) {
                        Context context = this.a.itemView.getContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("已选中，");
                        VSCameraInfo vSCameraInfo2 = this.a.o;
                        if (vSCameraInfo2 == null || (str2 = vSCameraInfo2.title) == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        LiveAccessibilityHelper.LJIILL(context, StringBuilderCache.release(sb));
                    }
                }
            });
            View view2 = this.i;
            if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
                duration.withStartAction(new Runnable() { // from class: X.07Oi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3 = this.a.i;
                        if (view3 != null) {
                            UtilityKotlinExtentionsKt.LJIL(view3);
                        }
                    }
                });
            }
        } else {
            this.c.setAlpha(1.0f);
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setAlpha(1.0f);
            }
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.setAlpha(1.0f);
            }
            TextView mTitle = this.c;
            Intrinsics.checkNotNullExpressionValue(mTitle, "mTitle");
            C07OR.LIZIZ(mTitle, true);
            TextView textView3 = this.f;
            if (textView3 != null) {
                C07OR.LIZIZ(textView3, true);
            }
            this.e.playAnimation();
            ViewGroup mPlayingContainer = this.d;
            Intrinsics.checkNotNullExpressionValue(mPlayingContainer, "mPlayingContainer");
            UtilityKotlinExtentionsKt.LJIL(mPlayingContainer);
            LottieAnimationView mLivingView = this.e;
            Intrinsics.checkNotNullExpressionValue(mLivingView, "mLivingView");
            UtilityKotlinExtentionsKt.LJIL(mLivingView);
            View view3 = this.i;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIL(view3);
            }
            View view4 = this.i;
            if (view4 != null) {
                view4.setAlpha(1.0f);
            }
            View view5 = this.itemView;
            if (view5 != null) {
                TimonTransmit.android_view_View_postDelayed(view5, new Runnable() { // from class: X.07Oe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view6 = this.a.itemView;
                        if (view6 != null) {
                            view6.requestFocus();
                        }
                        View view7 = this.a.itemView;
                        if (view7 != null) {
                            view7.setImportantForAccessibility(1);
                        }
                        View view8 = this.a.itemView;
                        if (view8 != null) {
                            view8.performAccessibilityAction(64, null);
                        }
                        View view9 = this.a.itemView;
                        if (view9 != null) {
                            view9.sendAccessibilityEvent(32768);
                        }
                    }
                }, 300L);
            }
        }
        this.n = true;
    }

    public final void i2(boolean z) {
        String str;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction;
        View view = this.itemView;
        VSCameraInfo vSCameraInfo = this.o;
        if (vSCameraInfo == null || (str = vSCameraInfo.title) == null) {
            str = "";
        }
        LiveAccessibilityHelper.LIZJ(view, str, false, true);
        float f = 0.75f;
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = this.c.animate();
            if (this.f1250m != ITabView.Scene.SCENE_PORTRAIT_HORIZONTAL) {
                f = 0.9f;
            }
            viewPropertyAnimatorAnimate3.alpha(f).setDuration(200L).withStartAction(new Runnable() { // from class: X.07Od
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.a.c;
                    Intrinsics.checkNotNullExpressionValue(textView, "access$getMTitle$p(...)");
                    C07OR.LIZIZ(textView, false);
                }
            }).start();
            TextView textView = this.f;
            if (textView != null && (viewPropertyAnimatorAnimate2 = textView.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.5f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(200L)) != null && (viewPropertyAnimatorWithStartAction = duration2.withStartAction(new Runnable() { // from class: X.07Og
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C07OR.LIZIZ(this.a.f, false);
                }
            })) != null) {
                viewPropertyAnimatorWithStartAction.start();
            }
            this.d.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.07Ob
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.cancelAnimation();
                    ViewGroup viewGroup = this.a.d;
                    Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getMPlayingContainer$p(...)");
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                    LottieAnimationView lottieAnimationView = this.a.e;
                    Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "access$getMLivingView$p(...)");
                    UtilityKotlinExtentionsKt.LJIJI(lottieAnimationView);
                }
            });
            View view2 = this.i;
            if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
                duration.withEndAction(new Runnable() { // from class: X.07Oj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3 = this.a.i;
                        if (view3 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(view3);
                        }
                    }
                });
            }
        } else {
            TextView textView2 = this.c;
            if (this.f1250m != ITabView.Scene.SCENE_PORTRAIT_HORIZONTAL) {
                f = 0.9f;
            }
            textView2.setAlpha(f);
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.setAlpha(0.5f);
            }
            TextView mTitle = this.c;
            Intrinsics.checkNotNullExpressionValue(mTitle, "mTitle");
            C07OR.LIZIZ(mTitle, false);
            TextView textView4 = this.f;
            if (textView4 != null) {
                C07OR.LIZIZ(textView4, false);
            }
            this.e.cancelAnimation();
            ViewGroup mPlayingContainer = this.d;
            Intrinsics.checkNotNullExpressionValue(mPlayingContainer, "mPlayingContainer");
            UtilityKotlinExtentionsKt.LJIJI(mPlayingContainer);
            LottieAnimationView mLivingView = this.e;
            Intrinsics.checkNotNullExpressionValue(mLivingView, "mLivingView");
            UtilityKotlinExtentionsKt.LJIJI(mLivingView);
            View view3 = this.i;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view3);
            }
        }
        this.n = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07OY(View itemView, C07OS callback) {
        TextView textView;
        TextView textView2;
        int i;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tle);
        this.d = viewGroup;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbm);
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1884507Jo.class);
        Intrinsics.checkNotNull(objProvideService);
        Intrinsics.checkNotNull(lottieAnimationView);
        ((InterfaceC1884507Jo) objProvideService).LIZ(lottieAnimationView);
        this.e = lottieAnimationView;
        if (!AnonymousClass0701.LIZLLL().isSaas()) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgn);
        } else {
            textView = null;
        }
        this.f = textView;
        if (!AnonymousClass0701.LIZLLL().isSaas()) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s0o);
        } else {
            textView2 = null;
        }
        this.g = textView2;
        this.h = AnonymousClass0701.LIZLLL().isSaas() ? null : (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._42t_res_0x7f0ac930);
        DataCenter dataCenter = callback.getDataCenter();
        this.l = dataCenter;
        ITabView.Scene scene = callback.getScene();
        this.f1250m = scene;
        if (scene.enableCameraSelectBg() && C1883707Jg.LJIIIZ(DataCenterExtensionsKt.LJ(dataCenter))) {
            this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xn6);
        }
        if (scene.enablePaidCameraBuyButton()) {
            this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cfb);
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a3q);
        }
        if (viewGroup != null) {
            if (scene == ITabView.Scene.SCENE_PAD_LANDSCAPE) {
                i = R.drawable.__res_0x7f086360;
            } else {
                i = R.drawable.__res_0x7f08635f;
            }
            viewGroup.setBackgroundResource(i);
        }
    }
}
