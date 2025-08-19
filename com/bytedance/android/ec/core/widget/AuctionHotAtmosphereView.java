package com.bytedance.android.ec.core.widget;

import X.C041E;
import X.C0XNL;
import X.C357840Dtj;
import X.RunnableC1358010lKm;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnvImpl;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS94S0201000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class AuctionHotAtmosphereView extends LinearLayout {
    public boolean a;
    public boolean b;
    public ECDraweeView c;
    public C041E d;
    public ImageView e;
    public ViewGroup f;
    public Animator g;
    public Integer h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final LinkedList<ECHotAtmosphere> l;

    /* renamed from: m, reason: collision with root package name */
    public ECHotAtmosphere f5296m;
    public ECHotAtmosphere n;
    public Function0<Integer> o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5297t;
    public IHotAtmosphereViewCallback u;
    public boolean v;
    public final Lazy w;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasTransientState() {
        return false;
    }

    private final Paint getBorderPaint() {
        return (Paint) this.s.getValue();
    }

    private final RunnableC1358010lKm getHideHotAtmosphereAction() {
        return (RunnableC1358010lKm) this.p.getValue();
    }

    private final Typeface getNumberTypeface() {
        return (Typeface) this.w.getValue();
    }

    private final Path getPath() {
        return (Path) this.q.getValue();
    }

    private final Paint getSolidPaint() {
        return (Paint) this.r.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback = this.u;
        if (iHotAtmosphereViewCallback != null) {
            iHotAtmosphereViewCallback.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback = this.u;
        if (iHotAtmosphereViewCallback != null) {
            iHotAtmosphereViewCallback.onDetachedFromWindow();
        }
        this.v = false;
    }

    public final void LJIIIIZZ() {
        this.l.clear();
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
        SystemClock.elapsedRealtime();
        this.i = false;
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.f5296m = null;
    }

    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator listener2;
        animate().setListener(null).cancel();
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && (viewPropertyAnimatorAnimate2 = viewGroup.animate()) != null && (listener2 = viewPropertyAnimatorAnimate2.setListener(null)) != null) {
            listener2.cancel();
        }
        ECDraweeView eCDraweeView = this.c;
        if (eCDraweeView != null && (viewPropertyAnimatorAnimate = eCDraweeView.animate()) != null && (listener = viewPropertyAnimatorAnimate.setListener(null)) != null) {
            listener.cancel();
        }
    }

    public final void LIZIZ() {
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback;
        IHotAtmosphereViewCallback iHotAtmosphereViewCallback2;
        ECHotAtmosphere eCHotAtmospherePeek = this.l.peek();
        ECHotAtmosphere eCHotAtmosphere = this.f5296m;
        if (eCHotAtmosphere == null) {
            if (eCHotAtmospherePeek != null && (iHotAtmosphereViewCallback2 = this.u) != null) {
                iHotAtmosphereViewCallback2.LIZ(eCHotAtmospherePeek);
            }
        } else if (eCHotAtmospherePeek != null && eCHotAtmosphere != null) {
            if (eCHotAtmospherePeek.type != eCHotAtmosphere.type) {
                IHotAtmosphereViewCallback iHotAtmosphereViewCallback3 = this.u;
                if (iHotAtmosphereViewCallback3 != null) {
                    iHotAtmosphereViewCallback3.LIZ(eCHotAtmospherePeek);
                }
            } else {
                String str = eCHotAtmospherePeek.num;
                String str2 = eCHotAtmosphere.num;
                if (str != null && str2 != null && str.length() > 0 && str2.length() > 0 && !Intrinsics.areEqual(str, str2) && (iHotAtmosphereViewCallback = this.u) != null) {
                    iHotAtmosphereViewCallback.LIZ(eCHotAtmospherePeek);
                }
            }
        }
        ECHotAtmosphere eCHotAtmosphere2 = this.f5296m;
        ECHotAtmosphere eCHotAtmospherePeek2 = this.l.peek();
        if (eCHotAtmosphere2 != null && eCHotAtmospherePeek2 != null && eCHotAtmosphere2.type != eCHotAtmospherePeek2.type) {
            if (!this.j && !this.k) {
                IHotAtmosphereViewCallback iHotAtmosphereViewCallback4 = this.u;
                if (iHotAtmosphereViewCallback4 != null) {
                    iHotAtmosphereViewCallback4.onSwitchType(this.l.peek());
                }
                this.j = true;
                ViewPropertyAnimator duration = animate().alpha(0.0f).setDuration(300L);
                AnimatorUtilsKt.doOnEnd(duration, new ALambdaS934S0100000_50(this, 29));
                duration.start();
                return;
            }
            return;
        }
        if (this.l.size() <= 0) {
            return;
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            ECHotAtmosphere eCHotAtmospherePeekFirst = this.l.peekFirst();
            if (eCHotAtmospherePeekFirst != null) {
                LJIIJJI(eCHotAtmospherePeekFirst);
            }
        }
        if (!this.i) {
            return;
        }
        LJI(false);
    }

    public final void setCallback(IHotAtmosphereViewCallback iHotAtmosphereViewCallback) {
        this.u = iHotAtmosphereViewCallback;
    }

    public final void setDegradeModeCallback(Function0<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.o = callback;
    }

    public final void setMaxWidth(int i) {
        this.h = Integer.valueOf(i);
    }

    public final float LIZLLL(float f) {
        return UIUtils.dip2Px(getContext(), f);
    }

    public final void LJIIJ(boolean z) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            if (z) {
                viewGroup.setVisibility(8);
                return;
            }
            viewGroup.animate().cancel();
            viewGroup.setVisibility(0);
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationX(0.0f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.AuctionHotAtmosphereView", "com_bytedance_android_ec_core_widget_AuctionHotAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(boolean z) {
        float f;
        float f2;
        this.a = z;
        this.b = true;
        if (getChildCount() == 0) {
            if (z) {
                f = 4.0f;
            } else {
                f = 16.0f;
            }
            setPadding(0, 0, (int) LIZLLL(f), 0);
            if (z) {
                f2 = 24.0f;
            } else {
                f2 = 20.0f;
            }
            int iLIZLLL = (int) LIZLLL(f2);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(80);
            linearLayout.setClipChildren(false);
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
            this.c = eCDraweeView;
            eCDraweeView.setAdjustMode(1);
            eCDraweeView.setAutoPlayAnimation(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, iLIZLLL);
            layoutParams.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            linearLayout.addView(eCDraweeView);
            FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
            this.f = frameLayout;
            frameLayout.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-2, iLIZLLL));
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C041E c041e = new C041E(context2);
            this.d = c041e;
            c041e.setIncludeFontPadding(false);
            c041e.setTypeface(getNumberTypeface());
            c041e.setTextColor(-1);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c041e, layoutParams2);
            c041e.setMaxLines(1);
            frameLayout.addView(c041e);
            linearLayout.addView(frameLayout);
            ImageView imageView = new ImageView(linearLayout.getContext());
            this.e = imageView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams(-2, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setAdjustViewBounds(true);
            imageView.setPadding((int) LIZLLL(2.0f), 0, 0, 0);
            linearLayout.addView(imageView);
            addView(linearLayout);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding((int) LIZLLL(2.0f), 0, 0, 0);
            }
        }
    }

    public final void LJI(boolean z) {
        Animator animator = this.g;
        if ((animator != null && animator.isRunning()) || this.j) {
            return;
        }
        ECHotAtmosphere eCHotAtmosphere = this.f5296m;
        ECHotAtmosphere eCHotAtmospherePeekFirst = this.l.peekFirst();
        if (eCHotAtmosphere != null && eCHotAtmospherePeekFirst != null && eCHotAtmosphere.type != eCHotAtmospherePeekFirst.type && !z) {
            return;
        }
        ECHotAtmosphere eCHotAtmospherePoll = this.l.poll();
        ViewGroup viewGroup = this.f;
        if (eCHotAtmospherePoll != null && viewGroup != null) {
            ECHotAtmosphere eCHotAtmosphere2 = eCHotAtmospherePoll;
            this.f5296m = eCHotAtmosphere2;
            LJIIJ(false);
            TimonTransmit.android_view_View_removeCallbacks(this, getHideHotAtmosphereAction());
            Function0<Integer> function0 = this.o;
            if (function0 != null && function0.invoke().intValue() >= 2) {
                LJI(false);
            } else {
                AnimatorSet animatorSetLIZ = AnimatorUtilsKt.LIZ(viewGroup, 1.0f, 1.3f, 1.0f);
                animatorSetLIZ.setDuration(250L);
                AnimatorUtilsKt.doOnEnd(animatorSetLIZ, new ALambdaS934S0100000_50(this, 30));
                animatorSetLIZ.start();
                this.g = animatorSetLIZ;
            }
            LJIIJJI(eCHotAtmosphere2);
        }
    }

    public final void LJIIJJI(ECHotAtmosphere eCHotAtmosphere) {
        int i;
        int i2;
        boolean z;
        ECHotAtmosphere eCHotAtmosphere2;
        ECDraweeView eCDraweeView = this.c;
        if (eCDraweeView != null) {
            Object tag = eCDraweeView.getTag();
            if (!(tag instanceof ECHotAtmosphere) || (eCHotAtmosphere2 = (ECHotAtmosphere) tag) == null || eCHotAtmosphere2.type != eCHotAtmosphere.type || !Intrinsics.areEqual(eCHotAtmosphere2.img, eCHotAtmosphere.img)) {
                eCDraweeView.setTag(eCHotAtmosphere);
                Function0<Integer> function0 = this.o;
                if (function0 != null && function0.invoke().intValue() >= 2) {
                    z = true;
                } else {
                    z = false;
                }
                eCDraweeView.setAutoPlayAnimation(!z);
                ECFrescoHelper.bindImage(eCDraweeView, eCHotAtmosphere.img);
            }
        }
        String str = eCHotAtmosphere.topImg;
        if (str != null && str.length() > 0) {
            ECFrescoHelper.bindImage((GenericDraweeView) null, eCHotAtmosphere.topImg);
        }
        Integer numValueOf = Integer.valueOf(eCHotAtmosphere.afterTextIconResId);
        if (numValueOf.intValue() != 0) {
            int iIntValue = numValueOf.intValue();
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.setImageResource(iIntValue);
            }
            numValueOf.intValue();
        } else {
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        C041E c041e = this.d;
        if (c041e != null) {
            int numInt = eCHotAtmosphere.getNumInt();
            SpannableStringBuilderEnvImpl spannableStringBuilderEnvImpl = new SpannableStringBuilderEnvImpl(new SpannableStringBuilder());
            int i3 = eCHotAtmosphere.type;
            int i4 = 11;
            if (i3 == 2 || i3 == 1) {
                if (this.a) {
                    i = 12;
                } else {
                    i = 11;
                }
                spannableStringBuilderEnvImpl.LJ(i, AFLambdaS410S0000000_50.get$arr$(7));
                SpannableStringBuilderEnv.DefaultImpls.space$default(spannableStringBuilderEnvImpl, (int) LIZLLL(1.0f), 0, null, 6, null);
            }
            if (Intrinsics.areEqual(eCHotAtmosphere.auctionType, "digital")) {
                spannableStringBuilderEnvImpl.LJ(10, AFLambdaS410S0000000_50.get$arr$(9));
                SpannableStringBuilderEnv.DefaultImpls.space$default(spannableStringBuilderEnvImpl, (int) LIZLLL(1.0f), 0, null, 6, null);
            }
            if (this.a) {
                i2 = 18;
            } else {
                i2 = 15;
            }
            spannableStringBuilderEnvImpl.LJ(i2, new ALambdaS94S0201000_50(eCHotAtmosphere, numInt, this, 1));
            if (eCHotAtmosphere.type == 2 && eCHotAtmosphere.uiType == 2 && (eCHotAtmosphere.getNumInt() < 500 || eCHotAtmosphere.getNumInt() >= 10000)) {
                SpannableStringBuilderEnv.DefaultImpls.space$default(spannableStringBuilderEnvImpl, (int) LIZLLL(2.5f), 0, null, 6, null);
                if (this.a) {
                    i4 = 13;
                }
                spannableStringBuilderEnvImpl.LJ(i4, new ALambdaS522S0200000_50(eCHotAtmosphere, this, 6));
            }
            c041e.setText(spannableStringBuilderEnvImpl.buildSpannableString());
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float height;
        boolean z;
        boolean z2;
        int iColor;
        int iColor2;
        char c;
        ECHotAtmosphere eCHotAtmosphere;
        ECHotAtmosphere eCHotAtmosphere2;
        List<String> list;
        Object objFirstOrNull;
        List<String> list2;
        Object objFirstOrNull2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        ECHotAtmosphere eCHotAtmospherePeek = this.f5296m;
        if (eCHotAtmospherePeek == null && (eCHotAtmospherePeek = this.l.peek()) == null) {
            return;
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), eCHotAtmospherePeek.leftMargin);
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            height = viewGroup.getHeight();
        } else {
            height = 0.0f;
        }
        float width = getWidth() - fDip2Px;
        float height2 = getHeight() - height;
        if (!this.f5297t && (eCHotAtmosphere2 = this.n) != null && eCHotAtmosphere2.type == eCHotAtmospherePeek.type && eCHotAtmosphere2.leftMargin == eCHotAtmospherePeek.leftMargin && (list = eCHotAtmosphere2.bgColors) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null && (list2 = eCHotAtmospherePeek.bgColors) != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null && Intrinsics.areEqual(objFirstOrNull, objFirstOrNull2)) {
            z = false;
        } else {
            z = true;
        }
        if (!this.f5297t && (eCHotAtmosphere = this.n) != null && eCHotAtmosphere.leftMargin == eCHotAtmospherePeek.leftMargin) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.n = eCHotAtmospherePeek;
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String str = eCHotAtmospherePeek.bgColor;
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(str);
        if (numLIZIZ != null) {
            iColor = numLIZIZ.intValue();
        } else {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iColor = PluginResourcesKt.color(context, R.color.__res_0x7f061a10);
        }
        float f = 255;
        int i = (int) (0.8f * f);
        int i2 = (int) (f * 0.6f);
        int[] iArr = {ColorUtils.setAlphaComponent(iColor, i), ColorUtils.setAlphaComponent(iColor, i2), 0};
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(eCHotAtmospherePeek.borderColor);
        if (numLIZIZ2 != null) {
            iColor2 = numLIZIZ2.intValue();
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iColor2 = PluginResourcesKt.color(context2, R.color.__res_0x7f061a10);
        }
        int[] iArr2 = {ColorUtils.setAlphaComponent(iColor2, i), ColorUtils.setAlphaComponent(iColor2, i2), 0};
        float[] fArr = {0.0f, 0.8f, 1.0f};
        if (z) {
            c = 3;
            getSolidPaint().setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, iArr, fArr, Shader.TileMode.CLAMP));
            getBorderPaint().setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, iArr2, fArr, Shader.TileMode.CLAMP));
        } else {
            c = 3;
        }
        if (z2) {
            float height3 = getHeight() / 2.0f;
            getPath().reset();
            Path path = getPath();
            RectF rectF = new RectF(fDip2Px, height2, width + fDip2Px, height + height2);
            float[] fArr2 = new float[8];
            fArr2[0] = height3;
            fArr2[1] = height3;
            fArr2[2] = 0.0f;
            fArr2[c] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[5] = 0.0f;
            fArr2[6] = height3;
            fArr2[7] = height3;
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
        }
        canvas.drawPath(getPath(), getSolidPaint());
        canvas.drawPath(getPath(), getBorderPaint());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuctionHotAtmosphereView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new LinkedList<>();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 31));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(211));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 3));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 2));
        this.f5297t = true;
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(13));
        setWillNotDraw(false);
        setClipToPadding(false);
        setOrientation(1);
    }

    public static String LJ(int i, int i2) {
        if (i2 != 2) {
            if (i >= 9999) {
                return "9999+";
            }
            return String.valueOf(i);
        }
        if (i > 9999) {
            if ((i / 1000) % 10 == 0) {
                return String.valueOf(i / 10000);
            }
            try {
                String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(i / 10000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.AuctionHotAtmosphereView", "formatSaleNum", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return "";
            }
        }
        return String.valueOf(i);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C041E c041e;
        int measuredWidth;
        int measuredWidth2;
        float fLIZIZ;
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z = true;
        if (this.b && !this.a && !this.v) {
            this.v = true;
            LIZJ(0, this, false);
        }
        Integer numValueOf = this.h;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(View.MeasureSpec.getSize(i));
        }
        if (getLayoutParams().width != -1) {
            i = View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE);
        }
        if (!this.a) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > numValueOf.intValue()) {
            setMeasuredDimension(numValueOf.intValue(), getMeasuredHeight());
        }
        if (getMeasuredWidth() > 0 && (c041e = this.d) != null) {
            int measuredWidth3 = (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
            ECDraweeView eCDraweeView = this.c;
            if (eCDraweeView != null) {
                measuredWidth = eCDraweeView.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int i3 = measuredWidth3 - measuredWidth;
            CharSequence text = c041e.getText();
            if (text != null && text.length() > 0) {
                measuredWidth2 = (int) c041e.getPaint().measureText(text, 0, text.length());
            } else {
                measuredWidth2 = 0;
            }
            ImageView imageView = this.e;
            if (imageView == null || imageView.getVisibility() != 0) {
                z = false;
            }
            if (!z && this.a) {
                c041e.measure(View.MeasureSpec.makeMeasureSpec((int) LIZLLL(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                if (measuredWidth2 > 0) {
                    fLIZIZ = i3 - C357840Dtj.LIZIZ(8);
                    f = fLIZIZ / measuredWidth2;
                    if (f < 1.0f) {
                        c041e.setScaleX(f);
                        c041e.setScaleY(f);
                        c041e.setPivotX(0.0f);
                        c041e.setPivotY(c041e.getMeasuredHeight() / 2.0f);
                        return;
                    }
                }
            } else if (c041e.getMeasuredWidth() != 0) {
                fLIZIZ = i3;
                measuredWidth2 = c041e.getMeasuredWidth();
                f = fLIZIZ / measuredWidth2;
                if (f < 1.0f && f > 0.0f) {
                    c041e.setScaleX(f);
                    c041e.setScaleY(f);
                    c041e.setPivotX(0.0f);
                    c041e.setPivotY(c041e.getMeasuredHeight() / 2.0f);
                    return;
                }
            }
            c041e.setScaleX(1.0f);
            c041e.setScaleY(1.0f);
        }
    }

    public static void LIZJ(int i, View view, boolean z) {
        View view2;
        if (!z && i <= 4 && view != null) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            LIZJ(i + 1, view2, view instanceof RecyclerView);
        }
    }

    public final void LJIIIZ(ECHotAtmosphere info, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(info, "info");
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        if (imagePipeline != null && StringUtilsKt.isNonNullOrEmpty(info.img)) {
            try {
                Result.m1866constructorimpl(imagePipeline.prefetchToDiskCache(ImageRequest.fromUri(info.img), getContext()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.w.AuctionHotAtmosphereView", "pre3ic", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (z) {
            ECHotAtmosphere eCHotAtmosphereCopy = info.copy();
            Intrinsics.checkNotNullExpressionValue(eCHotAtmosphereCopy, "copy(...)");
            ECHotAtmosphere eCHotAtmospherePeek = this.l.peek();
            if (eCHotAtmospherePeek == null || eCHotAtmospherePeek.type != eCHotAtmosphereCopy.type) {
                this.l.clear();
            }
            ECHotAtmosphere eCHotAtmospherePeekLast = this.l.peekLast();
            if (eCHotAtmospherePeekLast == null) {
                eCHotAtmospherePeekLast = this.f5296m;
            }
            int i = eCHotAtmosphereCopy.type;
            if (i == 2 ? eCHotAtmospherePeekLast == null || (eCHotAtmospherePeekLast.getNumInt() < eCHotAtmosphereCopy.getNumInt() && !Intrinsics.areEqual(LJ(eCHotAtmospherePeekLast.getNumInt(), eCHotAtmospherePeekLast.uiType), LJ(eCHotAtmosphereCopy.getNumInt(), eCHotAtmospherePeekLast.uiType))) : i == 4 ? eCHotAtmospherePeekLast == null || eCHotAtmospherePeekLast.getNumInt() < eCHotAtmosphereCopy.getNumInt() : (i != 10001 && i != 10002) || (true ^ eCHotAtmosphereCopy.isEquals(eCHotAtmospherePeekLast))) {
                this.l.offer(eCHotAtmosphereCopy);
            }
            LIZIZ();
            return;
        }
        this.l.clear();
        LIZ();
        setAlpha(1.0f);
        this.f5296m = info;
        LJIIJ(z2);
        LJIIJJI(info);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f5297t = true;
        }
    }
}
