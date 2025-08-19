package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS65S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.detail.views.CoinRoundContainerView;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.music.ab.MusicDetailPadAdapt;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailBottomBtnDelayShow;
import com.ss.android.ugc.aweme.music.v2.ab.MusicOneClickFilmEntranceBottom;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.trends.ab.EnableShootPageButtonUIOptStatus;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptMusicDetailAB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* renamed from: X.0kn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337100kn3 {
    public final MusicDetailBottomController LIZ;
    public final Uri LIZIZ;
    public final View LIZJ;
    public final ImageView LIZLLL;
    public final DmtTextView LJ;
    public final FrameLayout LJFF;
    public final View LJI;
    public final CheckableImageView LJII;
    public final DmtTextView LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public final FrameLayout LJIIJ;
    public final ViewGroup LJIIJJI;
    public final ViewGroup LJIIL;

    public final void LIZ() {
        boolean z;
        if (!((Boolean) EnableShootPageButtonUIOptStatus.LIZ.getValue()).booleanValue()) {
            return;
        }
        ImageView imageView = this.LIZLLL;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            float f = 22;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            DmtTextView dmtTextView = this.LJ;
            dmtTextView.setTextSize(2, 16.0f);
            float f2 = 4;
            ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView);
            CheckableImageView checkableImageView = this.LJII;
            ViewGroup.LayoutParams layoutParams2 = checkableImageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(checkableImageView, layoutParams2);
                DmtTextView dmtTextView2 = this.LJIIIIZZ;
                dmtTextView2.setTextSize(2, 16.0f);
                ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView2);
                int i = 0;
                if (this.LJI.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    Object parent = this.LIZJ.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((View) parent).getWidth(), 1073741824);
                    this.LIZJ.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth = this.LIZJ.getMeasuredWidth();
                    if (measuredWidth <= iRoundToInt * 2) {
                        return;
                    }
                    int i2 = (measuredWidth - (iRoundToInt * 3)) / 2;
                    View[] viewArr = {this.LJIIJ, this.LJFF, this.LJI, this.LJIIIZ};
                    do {
                        View view = viewArr[i];
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.width = i2;
                            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                            i++;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    } while (i < 4);
                    ViewExKt.LIZIZ(iRoundToInt, this.LJIIJ);
                    ViewExKt.updateMarginRight(this.LJIIJ, iRoundToInt);
                    ViewExKt.LIZIZ(iRoundToInt, this.LJFF);
                    return;
                }
                FrameLayout frameLayout = this.LJIIJ;
                ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public C1337100kn3(final View musicView, MusicDetailBottomController controller, boolean z, Uri uri) {
        String useSameAction;
        String stringExtra;
        Activity activity;
        Intent intent;
        Intrinsics.checkNotNullParameter(musicView, "musicView");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZIZ = uri;
        this.LIZJ = musicView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.nfb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.vpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJ = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.i05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJFF = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.pfe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id._0m9_res_0x7f0aad79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJII = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id._1yn_res_0x7f0ab5a2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIIIZZ = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.pfa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.yy3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIJ = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.yyz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJIIJJI = viewGroup;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.ruc), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.rub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.LJIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.bottom_layout);
        dmtTextView.setText("拍同款");
        frameLayout.setContentDescription("拍同款");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS65S0100000_28(this, 64));
        if (((Boolean) MusicOneClickFilmEntranceBottom.LIZ.getValue()).booleanValue() && ((Boolean) MusicDetailBottomBtnDelayShow.LIZ.getValue()).booleanValue()) {
            frameLayout.setVisibility(8);
        }
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        String awemeId = controller.LIZIZ.getAwemeId();
        MusicDetail musicDetail = controller.LJIILIIL;
        if (musicDetail != null) {
            useSameAction = musicDetail.getUseSameAction();
        } else {
            useSameAction = null;
        }
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.MUSIC_DETAIL;
        if (iSocialCameraFollowShootServiceLJ.LJI(awemeId, useSameAction, null, null, page)) {
            c2252381Cz3.LJ().LIZJ(frameLayout, page);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(this, 385));
        imageView.setImageResource(R.drawable.__res_0x7f082734);
        imageView2.setImageResource(R.drawable.__res_0x7f084962);
        if (z) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
        if (uri != null) {
            stringExtra = uri.getQueryParameter("reward_num");
        } else {
            stringExtra = null;
        }
        if (TextUtils.isEmpty(stringExtra) && (activity = ViewUtils.getActivity(musicView.getContext())) != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("desc_text");
            String stringExtra2 = intent.getStringExtra("extra_music_from");
            if (StringExtKt.isNotNullOrEmpty(stringExtra) && StringsKt__StringsJVMKt.equals$default(stringExtra2, "coin_task", false, 2, null)) {
                EnterMusicDetailEvent enterMusicDetailEvent = new EnterMusicDetailEvent();
                enterMusicDetailEvent.LJJL = intent.getStringExtra("id");
                enterMusicDetailEvent.LIZJ = stringExtra2;
                enterMusicDetailEvent.post();
            }
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.x_m_res_0x7f0a9eb6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            final CoinRoundContainerView coinRoundContainerView = (CoinRoundContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.j5l);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.j6f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.bottom_layout);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.height = (int) UIUtils.dip2Px(musicView.getContext(), 58.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            linearLayout.setGravity(80);
            linearLayout.setHorizontalGravity(1);
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            layoutParams2.height = (int) UIUtils.dip2Px(musicView.getContext(), 50.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.yy__res_0x7f0aa2c2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setBackgroundColor(0);
            }
            if (!TextUtils.isEmpty(stringExtra)) {
                coinRoundContainerView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f084959);
                lightenImageRequestBuilderLoad.intoImageView(imageView3);
                lightenImageRequestBuilderLoad.display();
                textView.setText(stringExtra);
                textView.setContentDescription(stringExtra);
            }
            coinRoundContainerView.setAlpha(0.0f);
            coinRoundContainerView.setScaleX(0.0f);
            coinRoundContainerView.setScaleY(0.0f);
            TimonTransmit.android_view_View_post(coinRoundContainerView, new Runnable() { // from class: X.03pl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnimatorSet animatorSet = new AnimatorSet();
                    final AppCompatImageView appCompatImageView = new AppCompatImageView(coinRoundContainerView.getContext());
                    int height = coinRoundContainerView.getHeight();
                    if (height == 0) {
                        height = (int) UIUtils.dip2Px(musicView.getContext(), 20.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, new ViewGroup.LayoutParams(-2, height));
                    appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    appCompatImageView.setImageResource(R.drawable.__res_0x7f082951);
                    coinRoundContainerView.addView(appCompatImageView);
                    coinRoundContainerView.setPivotX(0.0f);
                    coinRoundContainerView.setPivotY(r1.getHeight());
                    animatorSet.play(ObjectAnimator.ofFloat(coinRoundContainerView, (Property<CoinRoundContainerView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(350L)).with(ObjectAnimator.ofFloat(coinRoundContainerView, (Property<CoinRoundContainerView, Float>) View.SCALE_X, 0.0f, 1.0f).setDuration(350L)).with(ObjectAnimator.ofFloat(coinRoundContainerView, (Property<CoinRoundContainerView, Float>) View.SCALE_Y, 0.0f, 1.0f).setDuration(350L)).before(ObjectAnimator.ofFloat(appCompatImageView, "translationX", (-coinRoundContainerView.getWidth()) / 3.0f, coinRoundContainerView.getWidth()).setDuration(500L));
                    animatorSet.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03fV
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            appCompatImageView.setVisibility(8);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            appCompatImageView.setVisibility(8);
                        }
                    });
                    animatorSet.start();
                }
            });
        }
        IExternalService.Companion companion = IExternalService.Companion;
        if (C0G0D.LIZLLL(Boolean.valueOf(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera())) && !TrendsLargeFontAdaptMusicDetailAB.LIZ()) {
            IABTestService iABTestServiceAbTestService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.bottom_layout);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
            iABTestServiceAbTestService.zoomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, false);
        }
        controller.LJIIIIZZ(this);
        if ((IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) && ((Boolean) MusicDetailPadAdapt.LIZ.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(musicView, R.id.bottom_layout);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15);
            ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15);
        }
        if (TrendsLargeFontAdaptMusicDetailAB.LIZ()) {
            float f = 23;
            ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
            float f2 = 4;
            ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView);
            ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), checkableImageView);
            ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView2);
        }
        LIZ();
    }
}
