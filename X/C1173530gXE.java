package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMidPageFontModeExp;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0gXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173530gXE extends C043H {
    public static final int l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    /* renamed from: m, reason: collision with root package name */
    public static final int f2972m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int n = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final VosComponent a;
    public final C1173550gXG b;
    public final int[] c;
    public final View d;
    public final DuxImageView e;
    public final LottieAnimationView f;
    public final FrameLayout g;
    public final TextView h;
    public final Lazy i;
    public final Lazy j;
    public final C1173740gXZ k;

    public final VosComponent getComponent() {
        return this.a;
    }

    public final C1173550gXG getConfig() {
        return this.b;
    }

    public final Runnable getOpenVosPanelRunnable() {
        return this.a.LJIIL;
    }

    public final long getPressInterval() {
        return this.a.LJIIIIZZ;
    }

    public final C1173730gXY getVosViewModel() {
        return this.a.LJII;
    }

    private final AnimatorSet getAnimateIn() {
        return (AnimatorSet) this.i.getValue();
    }

    private final AnimatorSet getAnimateOut() {
        return (AnimatorSet) this.j.getValue();
    }

    public final void setIconVisible(boolean z) {
        int i;
        DuxImageView duxImageView = this.e;
        if (duxImageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            duxImageView.setVisibility(i);
        }
    }

    public final void setLottieVisible(boolean z) {
        int i;
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            lottieAnimationView.setVisibility(i);
        }
    }

    @Override // X.C043H, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vos.v.MidVosEntrance", "com_ss_android_ugc_aweme_search_vos_view_MidVosEntrance_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setColorfulBg(boolean z) {
        if (z) {
            C1173550gXG c1173550gXG = this.b;
            int i = c1173550gXG.LIZ;
            int[] bgMask = this.c;
            int i2 = n;
            int i3 = c1173550gXG.LIZJ;
            int i4 = f2972m;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Intrinsics.checkNotNullParameter(bgMask, "bgMask");
            C1173540gXF c1173540gXF = new C1173540gXF();
            c1173540gXF.LJFF[0] = i;
            c1173540gXF.LJI = bgMask;
            c1173540gXF.LJII = 0;
            c1173540gXF.LIZ = i2;
            c1173540gXF.LIZIZ = i3;
            c1173540gXF.LIZJ = i4;
            c1173540gXF.LIZLLL = 0;
            c1173540gXF.LJ = iRoundToInt;
            final int[] iArr = c1173540gXF.LJFF;
            final int[] iArr2 = c1173540gXF.LJI;
            final int i5 = c1173540gXF.LIZ;
            final int i6 = c1173540gXF.LIZIZ;
            final int i7 = c1173540gXF.LIZJ;
            final int i8 = c1173540gXF.LIZLLL;
            final int i9 = c1173540gXF.LJ;
            final int i10 = c1173540gXF.LJII;
            Drawable drawable = new Drawable(iArr, iArr2, i5, i6, i7, i8, i9, i10) { // from class: X.04AO
                public static final /* synthetic */ int LJIIJ = 0;
                public final int LIZ = 1;
                public final int[] LIZIZ;
                public final int[] LIZJ;
                public final int LIZLLL;
                public final int LJ;
                public final int LJFF;
                public final Paint LJI;
                public final Paint LJII;
                public final Paint LJIIIIZZ;
                public RectF LJIIIZ;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i11) {
                    this.LJI.setAlpha(i11);
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                    this.LJI.setColorFilter(colorFilter);
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    RectF rectF;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    int[] iArr3 = this.LIZIZ;
                    if (iArr3 != null) {
                        if (iArr3.length == 1) {
                            this.LJII.setColor(iArr3[0]);
                        } else {
                            RectF rectF2 = this.LJIIIZ;
                            if (rectF2 != null) {
                                this.LJII.setShader(new LinearGradient(rectF2.left + (rectF2.width() * 0.0f), rectF2.top + (rectF2.height() * 0.0f), rectF2.left + (rectF2.width() * 0.0f), rectF2.top + (0.0f * rectF2.height()), iArr3, (float[]) null, Shader.TileMode.CLAMP));
                            }
                        }
                    }
                    int[] iArr4 = this.LIZJ;
                    if (iArr4 != null && (rectF = this.LJIIIZ) != null) {
                        float f = 2;
                        this.LJIIIIZZ.setShader(new LinearGradient(rectF.left, rectF.height() / f, rectF.right, rectF.height() / f, iArr4, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    RectF rectF3 = this.LJIIIZ;
                    if (rectF3 != null) {
                        if (this.LIZ == 1) {
                            float f2 = this.LIZLLL;
                            canvas.drawRoundRect(rectF3, f2, f2, this.LJI);
                            float f3 = this.LIZLLL;
                            canvas.drawRoundRect(rectF3, f3, f3, this.LJII);
                            if (this.LIZJ != null) {
                                float f4 = this.LIZLLL;
                                canvas.drawRoundRect(rectF3, f4, f4, this.LJIIIIZZ);
                                return;
                            }
                            return;
                        }
                        float f5 = 2;
                        canvas.drawCircle(rectF3.centerX(), rectF3.centerY(), RangesKt___RangesKt.coerceAtMost(rectF3.width(), rectF3.height()) / f5, this.LJI);
                        canvas.drawCircle(rectF3.centerX(), rectF3.centerY(), RangesKt___RangesKt.coerceAtMost(rectF3.width(), rectF3.height()) / f5, this.LJII);
                        if (this.LIZJ == null) {
                            return;
                        }
                        canvas.drawCircle(rectF3.centerX(), rectF3.centerY(), RangesKt___RangesKt.coerceAtMost(rectF3.width(), rectF3.height()) / f5, this.LJIIIIZZ);
                    }
                }

                @Override // android.graphics.drawable.Drawable
                public final void setBounds(int i11, int i12, int i13, int i14) {
                    super.setBounds(i11, i12, i13, i14);
                    int i15 = this.LJ;
                    int i16 = this.LJFF;
                    this.LJIIIZ = new RectF((i11 + i15) - i16, (i12 + i15) - i16, (i13 - i15) + i16, (i14 - i15) + i16);
                }

                {
                    this.LIZIZ = iArr;
                    this.LIZJ = iArr2;
                    this.LIZLLL = i5;
                    this.LJ = i7;
                    this.LJFF = i10;
                    Paint paint = new Paint();
                    this.LJI = paint;
                    Paint paint2 = new Paint();
                    this.LJII = paint2;
                    Paint paint3 = new Paint();
                    this.LJIIIIZZ = paint3;
                    paint.setColor(0);
                    paint.setAntiAlias(true);
                    paint.setShadowLayer(i7, i8, i9, i6);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                    paint2.setAntiAlias(true);
                    paint3.setAntiAlias(true);
                }
            };
            setLayerType(1, null);
            ViewCompat.setBackground(this, drawable);
            return;
        }
        C1173550gXG c1173550gXG2 = this.b;
        int i11 = c1173550gXG2.LIZ;
        int i12 = n;
        int i13 = c1173550gXG2.LIZJ;
        int i14 = f2972m;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1173540gXF c1173540gXF2 = new C1173540gXF();
        c1173540gXF2.LJFF[0] = i11;
        c1173540gXF2.LJII = 0;
        c1173540gXF2.LIZ = i12;
        c1173540gXF2.LIZIZ = i13;
        c1173540gXF2.LIZJ = i14;
        c1173540gXF2.LIZLLL = 0;
        c1173540gXF2.LJ = iRoundToInt2;
        final int[] iArr3 = c1173540gXF2.LJFF;
        final int[] iArr4 = c1173540gXF2.LJI;
        final int i15 = c1173540gXF2.LIZ;
        final int i16 = c1173540gXF2.LIZIZ;
        final int i17 = c1173540gXF2.LIZJ;
        final int i18 = c1173540gXF2.LIZLLL;
        final int i19 = c1173540gXF2.LJ;
        final int i20 = c1173540gXF2.LJII;
        Drawable drawable2 = new Drawable(iArr3, iArr4, i15, i16, i17, i18, i19, i20) { // from class: X.04AO
            public static final /* synthetic */ int LJIIJ = 0;
            public final int LIZ = 1;
            public final int[] LIZIZ;
            public final int[] LIZJ;
            public final int LIZLLL;
            public final int LJ;
            public final int LJFF;
            public final Paint LJI;
            public final Paint LJII;
            public final Paint LJIIIIZZ;
            public RectF LJIIIZ;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i112) {
                this.LJI.setAlpha(i112);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LJI.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                RectF rectF;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                int[] iArr32 = this.LIZIZ;
                if (iArr32 != null) {
                    if (iArr32.length == 1) {
                        this.LJII.setColor(iArr32[0]);
                    } else {
                        RectF rectF2 = this.LJIIIZ;
                        if (rectF2 != null) {
                            this.LJII.setShader(new LinearGradient(rectF2.left + (rectF2.width() * 0.0f), rectF2.top + (rectF2.height() * 0.0f), rectF2.left + (rectF2.width() * 0.0f), rectF2.top + (0.0f * rectF2.height()), iArr32, (float[]) null, Shader.TileMode.CLAMP));
                        }
                    }
                }
                int[] iArr42 = this.LIZJ;
                if (iArr42 != null && (rectF = this.LJIIIZ) != null) {
                    float f = 2;
                    this.LJIIIIZZ.setShader(new LinearGradient(rectF.left, rectF.height() / f, rectF.right, rectF.height() / f, iArr42, (float[]) null, Shader.TileMode.CLAMP));
                }
                RectF rectF3 = this.LJIIIZ;
                if (rectF3 != null) {
                    if (this.LIZ == 1) {
                        float f2 = this.LIZLLL;
                        canvas.drawRoundRect(rectF3, f2, f2, this.LJI);
                        float f3 = this.LIZLLL;
                        canvas.drawRoundRect(rectF3, f3, f3, this.LJII);
                        if (this.LIZJ != null) {
                            float f4 = this.LIZLLL;
                            canvas.drawRoundRect(rectF3, f4, f4, this.LJIIIIZZ);
                            return;
                        }
                        return;
                    }
                    float f5 = 2;
                    canvas.drawCircle(rectF3.centerX(), rectF3.centerY(), RangesKt___RangesKt.coerceAtMost(rectF3.width(), rectF3.height()) / f5, this.LJI);
                    canvas.drawCircle(rectF3.centerX(), rectF3.centerY(), RangesKt___RangesKt.coerceAtMost(rectF3.width(), rectF3.height()) / f5, this.LJII);
                    if (this.LIZJ == null) {
                        return;
                    }
                    canvas.drawCircle(rectF3.centerX(), rectF3.centerY(), RangesKt___RangesKt.coerceAtMost(rectF3.width(), rectF3.height()) / f5, this.LJIIIIZZ);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final void setBounds(int i112, int i122, int i132, int i142) {
                super.setBounds(i112, i122, i132, i142);
                int i152 = this.LJ;
                int i162 = this.LJFF;
                this.LJIIIZ = new RectF((i112 + i152) - i162, (i122 + i152) - i162, (i132 - i152) + i162, (i142 - i152) + i162);
            }

            {
                this.LIZIZ = iArr3;
                this.LIZJ = iArr4;
                this.LIZLLL = i15;
                this.LJ = i17;
                this.LJFF = i20;
                Paint paint = new Paint();
                this.LJI = paint;
                Paint paint2 = new Paint();
                this.LJII = paint2;
                Paint paint3 = new Paint();
                this.LJIIIIZZ = paint3;
                paint.setColor(0);
                paint.setAntiAlias(true);
                paint.setShadowLayer(i17, i18, i19, i16);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                paint2.setAntiAlias(true);
                paint3.setAntiAlias(true);
            }
        };
        setLayerType(1, null);
        ViewCompat.setBackground(this, drawable2);
    }

    @Override // X.C043H
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return this.k.onTouch(v, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1173530gXE(VosComponent component, Context context) {
        String str;
        String str2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = component;
        if (!C0Z8X.LIZ(getContext())) {
            str = "#FFFFFF";
        } else {
            str = "#393B44";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C0Z8X.LIZ(getContext()) ? "#FFFFFF" : "#161823");
        this.b = new C1173550gXG(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F000000"));
        this.c = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A10DDFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0AFA80F2"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0AFF284E")};
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d0e36, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.d = viewInflate;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_icon);
        this.e = duxImageView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_w_res_0x7f0a5f43);
        this.f = lottieAnimationView;
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i0i);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 403));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 404));
        this.k = new C1173740gXZ(this);
        int i = f2972m;
        setPadding(i, i, i, i);
        setColorfulBg(false);
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f081a68);
            Drawable drawable = duxImageView.getDrawable();
            if (drawable != null) {
                DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
            }
        }
        if (C0Z8X.LIZ(getContext())) {
            str2 = "voice/search_entrance_dynamic_dark.json";
        } else {
            str2 = "voice/search_entrance_dynamic_light.json";
        }
        if (lottieAnimationView != null) {
            try {
                lottieAnimationView.setAnimation(str2);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.playAnimation();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vos.v.MidVosEntrance", "inlotic", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHereDetail(e.toString());
            }
        }
        setIconVisible(false);
        setLottieVisible(true);
        TextView textView = this.h;
        if (textView != null) {
            textView.setTextColor(this.b.LIZIZ);
        }
        if (SearchMidPageFontModeExp.LIZ()) {
            int i2 = C2218708fu.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    TextView textView2 = this.h;
                    if (textView2 != null) {
                        AnonymousClass0852.LIZIZ(textView2, 15, FeedFontMode.SCALE_130.getValue());
                    }
                    FrameLayout frameLayout = this.g;
                    if (frameLayout != null) {
                        float value = FeedFontMode.SCALE_115.getValue();
                        frameLayout.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(r1.width * value);
                    }
                    LottieAnimationView lottieAnimationView2 = this.f;
                    if (lottieAnimationView2 != null) {
                        AnonymousClass0852.LIZ(FeedFontMode.SCALE_115.getValue(), lottieAnimationView2);
                    }
                    DuxImageView duxImageView2 = this.e;
                    if (duxImageView2 != null) {
                        AnonymousClass0852.LIZ(FeedFontMode.SCALE_115.getValue(), duxImageView2);
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView3 = this.h;
            if (textView3 == null) {
                return;
            }
            AnonymousClass0852.LIZIZ(textView3, 15, FeedFontMode.SCALE_115.getValue());
        }
    }
}
