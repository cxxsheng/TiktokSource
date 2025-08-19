package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import X.C15O4;
import X.C1621630sBy;
import X.C1644670sn8;
import X.C1646450sq0;
import X.C1650070svq;
import X.C1650220sw5;
import X.C1652420szd;
import X.C1652560szr;
import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.android.livesdk.gift.util.GiftPanelIconLoadListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class LiveSendGiftAnimationView extends FrameLayout {
    public String A;
    public String B;
    public Bitmap C;
    public Spannable D;
    public HSImageView E;
    public HSImageView F;
    public final boolean G;
    public final boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6464J;
    public boolean K;
    public int L;
    public int M;
    public final float a;
    public Pair<Float, Animator> b;
    public HSImageView c;
    public HSImageView d;
    public HSImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public View i;
    public View j;
    public View k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6465m;
    public AnimatorSet n;
    public IImageModel o;
    public IImageModel p;
    public AnimatedDrawable2 q;
    public boolean r;
    public ObjectAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f6466t;
    public ObjectAnimator u;
    public ObjectAnimator v;
    public ObjectAnimator w;
    public ObjectAnimator x;
    public ObjectAnimator y;
    public ObjectAnimator z;

    public HSImageView getGiftImage() {
        return this.d;
    }

    public HSImageView getIconAnimationContainer() {
        return this.E;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        HSImageView hSImageView;
        if (this.H && (hSImageView = this.e) != null) {
            hSImageView.setController(null);
            setGiftImageVisible(true);
            AnimatedDrawable2 animatedDrawable2 = this.q;
            if (animatedDrawable2 != null) {
                animatedDrawable2.stop();
                this.q = null;
            }
        }
        super.onDetachedFromWindow();
    }

    public final void LJII() {
        if (this.H && this.e != null && this.q != null && getVisibility() == 0) {
            if (this.r) {
                if (this.q.isRunning()) {
                    this.q.stop();
                    this.q.jumpToFrame(0);
                    return;
                }
                return;
            }
            this.q.start();
        }
    }

    public final void LJFF() {
        this.s = ObjectAnimator.ofFloat(this.d, "translationX", -this.a, 0.0f);
        this.f6466t = ObjectAnimator.ofFloat(this.c, "translationX", 0.0f, this.a);
        this.s.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.f6466t.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.s.addUpdateListener(new AUListenerS216S0100000_32(this, 10));
        this.f6466t.addUpdateListener(new AUListenerS216S0100000_32(this, 11));
        this.s.setDuration(200L);
        this.f6466t.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(this.f6466t, new Animator.AnimatorListener() { // from class: X.18hx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.c.setVisibility(8);
                LiveSendGiftAnimationView liveSendGiftAnimationView = this.a;
                liveSendGiftAnimationView.r = false;
                liveSendGiftAnimationView.LJII();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                LiveSendGiftAnimationView liveSendGiftAnimationView = this.a;
                liveSendGiftAnimationView.r = true;
                liveSendGiftAnimationView.c.setVisibility(0);
                this.a.setGiftImageVisible(true);
                this.a.LJII();
            }
        });
    }

    public final void LJI() {
        this.u = ObjectAnimator.ofFloat(this.d, "translationX", this.a, 0.0f);
        this.v = ObjectAnimator.ofFloat(this.c, "translationX", 0.0f, -this.a);
        this.u.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.v.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
        this.u.addUpdateListener(new AUListenerS216S0100000_32(this, 14));
        this.v.addUpdateListener(new AUListenerS216S0100000_32(this, 15));
        this.u.setDuration(200L);
        this.v.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(this.v, new Animator.AnimatorListener() { // from class: X.18hy
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.c.setVisibility(8);
                LiveSendGiftAnimationView liveSendGiftAnimationView = this.a;
                liveSendGiftAnimationView.r = false;
                liveSendGiftAnimationView.LJII();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                LiveSendGiftAnimationView liveSendGiftAnimationView = this.a;
                liveSendGiftAnimationView.r = true;
                liveSendGiftAnimationView.c.setVisibility(0);
                this.a.setGiftImageVisible(true);
            }
        });
    }

    public final void LJIIIZ() {
        if (this.f6464J) {
            this.h.setText(R.string.__res_0x7f11af16);
            if (this.K) {
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
                this.j.setBackgroundResource(R.drawable.__res_0x7f086032);
            } else {
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d9f));
                this.j.setBackgroundResource(R.drawable.__res_0x7f086033);
            }
        } else if (this.f6465m) {
            this.h.setText(R.string.__res_0x7f11af0c);
            this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
            this.j.setBackgroundResource(R.drawable.__res_0x7f086033);
        } else {
            this.h.setText(R.string.__res_0x7f11af16);
            if (this.I == 1) {
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d4e));
                this.j.setBackgroundResource(R.drawable.__res_0x7f08602d);
            } else {
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
                this.j.setBackgroundResource(R.drawable.__res_0x7f086032);
            }
        }
        if (!TextUtils.isEmpty(this.A)) {
            this.h.setText(this.A);
        }
        if (!TextUtils.isEmpty(this.B)) {
            this.h.setText(this.B);
            return;
        }
        Spannable spannable = this.D;
        if (spannable != null) {
            this.h.setText(spannable);
        }
    }

    public void setLockText(String str) {
        this.B = str;
    }

    public void setDiamondText(String str) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setLockStatus(boolean z) {
        this.f6464J = z;
        LJIIIZ();
    }

    public void setUseCustomTextStyleWhenLocked(boolean z) {
        this.K = z;
        LJIIIZ();
    }

    public void setPanelBackground(Drawable drawable) {
        ViewGroup viewGroup;
        if (drawable != null && (viewGroup = this.l) != null) {
            viewGroup.setBackground(drawable);
        }
    }

    public void setPanelTopBackground(Drawable drawable) {
        if (drawable != null && this.l != null) {
            this.i.setBackground(drawable);
        }
    }

    public void setSendText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.A = str;
            this.h.setText(str);
        }
    }

    public void setSendText(Spannable spannable) {
        if (spannable != null && spannable.length() > 0) {
            this.D = spannable;
            this.h.setText(spannable);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.LiveSendGiftAnimationView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_LiveSendGiftAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setGiftImageVisible(boolean z) {
        int i;
        HSImageView hSImageView;
        int i2;
        HSImageView hSImageView2 = this.d;
        int i3 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        hSImageView2.setVisibility(i);
        if (this.H && (hSImageView = this.e) != null) {
            int visibility = hSImageView.getVisibility();
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            if (visibility == i2) {
                HSImageView hSImageView3 = this.e;
                if (z) {
                    i3 = 8;
                }
                hSImageView3.setVisibility(i3);
            }
        }
    }

    public void setRightTopSelectedLabelView(IImageModel iImageModel) {
        HSImageView hSImageView = this.F;
        if (hSImageView == null) {
            return;
        }
        if (iImageModel == null) {
            hSImageView.setVisibility(4);
        } else {
            hSImageView.setVisibility(0);
            ImageLoader.LJI(this.F, iImageModel, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bf0), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bf0));
        }
    }

    public final void LIZIZ(IImageModel iImageModel) {
        if (!this.H || this.e == null) {
            return;
        }
        if (iImageModel != null && iImageModel.isValid()) {
            IImageModel iImageModel2 = this.p;
            if (iImageModel2 != null && iImageModel2.equalsOnlyUri(iImageModel) && this.e.hasController()) {
                LJII();
                return;
            }
            C1652560szr c1652560szr = new C1652560szr(this);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(ImageLoader.LJIIZILJ(iImageModel, null, null, false));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.e.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c1652560szr);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            this.e.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            if (this.e.getDrawable() != null) {
                this.e.getDrawable().setVisible(true, false);
                return;
            }
            return;
        }
        this.e.setVisibility(8);
        this.e.setController(null);
        this.p = null;
        this.q = null;
    }

    public static boolean LJ(IImageModel iImageModel, IImageModel iImageModel2) {
        if (((Boolean) C1646450sq0.LJJLIIJ.getValue(null, C1646450sq0.LIZ[66])).booleanValue() && iImageModel != null && !TextUtils.isEmpty(iImageModel.getUri()) && iImageModel.equalsOnlyUri(iImageModel2)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(String str, boolean z) {
        if (!C1646450sq0.LJI()) {
            return;
        }
        if (z) {
            this.w = ObjectAnimator.ofFloat(this.f, "translationX", -this.a, 0.0f);
            this.x = ObjectAnimator.ofFloat(this.g, "translationX", 0.0f, this.a);
            this.w.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
            this.x.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
            this.w.addUpdateListener(new AUListenerS216S0100000_32(this, 12));
            this.x.addUpdateListener(new AUListenerS216S0100000_32(this, 13));
            this.w.setDuration(200L);
            this.x.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(this.x, new C15O4() { // from class: X.15O7
                public DelegateAnimatorListener _d_p;

                @Override // X.C15O4, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.g.setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z2) {
                    this.a.g.setVisibility(0);
                }
            });
        } else {
            this.y = ObjectAnimator.ofFloat(this.f, "translationX", this.a, 0.0f);
            this.z = ObjectAnimator.ofFloat(this.g, "translationX", 0.0f, -this.a);
            this.y.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
            this.z.setInterpolator(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f));
            this.y.addUpdateListener(new AUListenerS216S0100000_32(this, 8));
            this.z.addUpdateListener(new AUListenerS216S0100000_32(this, 9));
            this.y.setDuration(200L);
            this.z.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(this.z, new C15O4() { // from class: X.15O8
                public DelegateAnimatorListener _d_p;

                @Override // X.C15O4, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.g.setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z2) {
                    this.a.g.setVisibility(0);
                }
            });
        }
        this.g.setText(this.f.getText());
        this.f.setText(str);
        if (z) {
            this.w.start();
            this.x.start();
        } else {
            this.y.start();
            this.z.start();
        }
    }

    public LiveSendGiftAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = UIUtils.dip2Px(getContext(), 120.0f);
        this.f6465m = false;
        this.r = false;
        this.A = "";
        this.B = "";
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        ReadOnlyProperty readOnlyProperty = C1646450sq0.LJJLIIIJJIZ;
        KProperty<?>[] kPropertyArr = C1646450sq0.LIZ;
        this.G = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[62])).booleanValue();
        this.H = ((Boolean) C1646450sq0.LJJLIL.getValue(null, kPropertyArr[67])).booleanValue();
        this.I = 0;
        this.f6464J = false;
        this.K = false;
        if (C1644670sn8.LIZIZ() != null && C1644670sn8.LIZIZ().Kl1().getValue().booleanValue()) {
            View.inflate(context, R.layout.__res_0x7f0d434c, this);
        } else {
            C1650070svq c1650070svq = GiftPanelViewPreloadService.j;
            View viewLIZ = C1650220sw5.LIZ(R.layout.__res_0x7f0d3832);
            if (viewLIZ != null) {
                addView(viewLIZ);
            } else {
                View.inflate(context, R.layout.__res_0x7f0d3832, this);
            }
        }
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j0n);
        this.d = hSImageView;
        LJIIIIZZ((int) UIUtils.dip2Px(getContext(), 64.0f), (int) UIUtils.dip2Px(getContext(), 64.0f), hSImageView);
        HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r4__res_0x7f0a7789);
        this.c = hSImageView2;
        LJIIIIZZ((int) UIUtils.dip2Px(getContext(), 64.0f), (int) UIUtils.dip2Px(getContext(), 64.0f), hSImageView2);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f43);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r43);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.send);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v4__res_0x7f0a90bb);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fam);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a_x_res_0x7f0a0c61);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        this.c.setVisibility(8);
        this.E = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ky__res_0x7f0a4a64);
        this.F = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_1_res_0x7f0a91f7);
        HSImageView hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gqr);
        this.e = hSImageView3;
        LJIIIIZZ((int) UIUtils.dip2Px(getContext(), 88.0f), (int) UIUtils.dip2Px(getContext(), 80.0f), hSImageView3);
    }

    public final void LJIIIIZZ(int i, int i2, HSImageView hSImageView) {
        ViewGroup.LayoutParams layoutParams;
        if (this.G && hSImageView != null && (layoutParams = hSImageView.getLayoutParams()) != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
        }
    }

    public final void LIZJ(IImageModel iImageModel, Bitmap bitmap, boolean z, boolean z2, String str) {
        if (z2) {
            LIZLLL(str, z);
            if (z) {
                LJFF();
            } else {
                LJI();
            }
            Bitmap bitmap2 = this.C;
            if (bitmap2 == null) {
                HSImageView hSImageView = this.c;
                IImageModel iImageModel2 = this.o;
                if (iImageModel2 == null) {
                    iImageModel2 = iImageModel;
                }
                ImageLoader.LJFF(hSImageView, iImageModel2);
            } else {
                this.c.setImageBitmap(bitmap2);
            }
            if (bitmap == null) {
                ImageLoader.LJFF(this.d, iImageModel);
            } else {
                this.d.setImageBitmap(bitmap);
            }
            this.c.setVisibility(0);
            setGiftImageVisible(true);
            if (z) {
                this.s.start();
                this.f6466t.start();
            } else {
                this.u.start();
                this.v.start();
            }
        } else if (bitmap == null) {
            ImageLoader.LJFF(this.d, iImageModel);
        } else {
            this.d.setImageBitmap(bitmap);
        }
        this.C = bitmap;
    }

    public final void LIZ(int i, int i2, IImageModel iImageModel, IImageModel iImageModel2, String str, String str2, boolean z) {
        Bitmap bitmap = this.C;
        if (bitmap == null) {
            LIZIZ(iImageModel2);
            if (LJ(this.p, iImageModel)) {
                GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
                HSImageView hSImageView = this.d;
                int iIntValue = ((Number) GiftImageLoader.LJIIIIZZ.getValue()).intValue();
                int iLIZIZ = C1652420szd.LIZIZ(R.dimen.__res_0x7f070be9);
                int iLIZIZ2 = C1652420szd.LIZIZ(R.dimen.__res_0x7f070be9);
                final GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                GiftPanelIconLoadListener giftPanelIconLoadListener = new GiftPanelIconLoadListener(giftContextLIZIZ) { // from class: X.0siu
                    @Override // com.bytedance.android.livesdk.gift.util.GiftPanelIconLoadListener
                    public final Map<String, String> LIZIZ() {
                        HashMap map = new HashMap();
                        map.put("position", String.valueOf(this.LJII.L));
                        map.put("tab_position", String.valueOf(this.LJII.M));
                        map.put("icon_type", "send_item");
                        return map;
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.M);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(this.L);
                StringBuilderCache.release(sb);
                giftImageLoader.getClass();
                GiftImageLoader.LIZ(hSImageView, iImageModel, null, iIntValue, iLIZIZ, iLIZIZ2, null, giftPanelIconLoadListener, false, true, "live_gift_panel_send_icon");
            }
        } else {
            this.d.setImageBitmap(bitmap);
        }
        this.o = iImageModel;
        this.p = iImageModel2;
        this.f.setText(str);
        this.f.setTextColor(i);
        this.h.setText(str2);
        this.f6464J = z;
        this.I = i2;
        LJIIIZ();
    }
}
