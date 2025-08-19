package com.bytedance.android.livesdk.interactivity.enteranim.view;

import X.C0XNL;
import X.C1602600rhH;
import X.InterfaceC1602610rhI;
import X.InterfaceC1611690rvw;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.view.UserEnterLevelView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;

/* loaded from: classes27.dex */
public class UserEnterLevelView extends FrameLayout implements InterfaceC1602610rhI {
    public C1602600rhH a;
    public Bitmap b;
    public float c;
    public Matrix d;
    public Shader e;
    public RectF f;
    public Shader g;
    public Shader h;
    public ComposeShader i;
    public Bitmap j;
    public Canvas k;
    public Matrix l;

    /* renamed from: m, reason: collision with root package name */
    public float f6616m;
    public Matrix n;
    public Paint o;
    public Paint p;
    public Paint q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6617t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;

    public final void LIZJ() throws Resources.NotFoundException {
        if (this.w == 2) {
            float f = this.r;
            float f2 = this.s;
            if (!this.u) {
                this.u = true;
                this.d = new Matrix();
                this.c = (-f) * 3.0f;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062347);
                this.f = new RectF(0.0f, 0.0f, f, f2);
                float f3 = f * 4.0f;
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f3, 0.0f, ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 180), ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 180), Shader.TileMode.CLAMP);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) f3, (int) f2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.e = new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, tileMode, tileMode);
                float f4 = f / 4.0f;
                float f5 = f2 / 4.0f;
                float dimension = getResources().getDimension(R.dimen.__res_0x7f070dce);
                float dimension2 = getResources().getDimension(R.dimen.__res_0x7f070dcd);
                float f6 = f4 * 2.0f;
                float f7 = f5 * 2.0f;
                float f8 = f6 + dimension;
                float f9 = f4 * 1.0f;
                float f10 = f5 * 3.0f;
                float f11 = 0.0f * f4;
                float f12 = f11 + dimension;
                float f13 = f4 * 3.0f;
                float f14 = f5 * 1.0f;
                float f15 = dimension + f13;
                float f16 = 2.0f * f;
                float f17 = f * 3.0f;
                canvas.drawPaint(this.q);
                this.p.setShader(linearGradient);
                this.p.setStrokeWidth(dimension2);
                canvas.drawLines(new float[]{f6, f7, f8, f7, f9, f10, f9 + dimension, f10, f11 + f, f7, f12 + f, f7, f6 + f, f10, f8 + f, f10, f13 + f, f14, f15 + f, f14, f11 + f16, f10, f12 + f16, f10, f13 + f16, f14, f16 + f15, f14, f11 + f17, f10, f12 + f17, f10, f13 + f17, f14, f15 + f17, f14}, this.p);
                this.e.setLocalMatrix(this.n);
            }
        } else if (!this.v) {
            this.v = true;
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062344);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062346);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062345);
            this.l = new Matrix();
            this.f6616m = 0.0f;
            this.f = new RectF(0.0f, 0.0f, this.r, this.s);
            this.g = new LinearGradient(0.0f, 0.0f, this.r, this.s, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, Shader.TileMode.CLAMP);
            this.h = new LinearGradient(0.0f, 0.0f, 30.0f, 7.0f, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            this.i = new ComposeShader(this.g, this.h, PorterDuff.Mode.DST_ATOP);
            int i = (int) this.s;
            int i2 = (int) this.r;
            if (i > 0 && i2 > 0) {
                this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                this.k = new Canvas(this.j);
            }
            this.g.setLocalMatrix(this.n);
            this.h.setLocalMatrix(this.n);
            this.i.setLocalMatrix(this.n);
        }
        invalidate();
    }

    public void setEnableBitmap(boolean z) {
        this.y = z;
    }

    public void setEnableShader(boolean z) {
        this.x = z;
    }

    public final void LJ(C1602600rhH c1602600rhH) {
        this.b = BitmapTranslateUtils.LIZ(c1602600rhH);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f6617t && this.y) {
            this.o.reset();
            canvas.drawBitmap(this.b, 0.0f, 0.0f, this.o);
            if (!this.x) {
                return;
            }
            try {
                if (this.u) {
                    LIZIZ(canvas);
                } else if (this.v) {
                    LIZ(canvas);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.use44", "odra", "java/lang/Exception", ProfileManager.VERSION);
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.use44", "com_bytedance_android_livesdk_interactivity_enteranim_view_UserEnterLevelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setUI(BaseEnterUserMessage baseEnterUserMessage) {
        this.w = baseEnterUserMessage.LJII;
        this.a.setUI(baseEnterUserMessage);
        this.b = BitmapTranslateUtils.LIZ(this.a);
        this.r = this.a.getWidth();
        this.s = this.a.getHeight();
        invalidate();
    }

    public final void LIZ(Canvas canvas) {
        Canvas canvas2 = this.k;
        if (canvas2 != null) {
            canvas2.drawPaint(this.q);
            float f = this.f6616m + 30.0f;
            this.f6616m = f;
            this.l.setTranslate(f, 0.0f);
            this.h.setLocalMatrix(this.l);
            ComposeShader composeShader = new ComposeShader(this.g, this.h, PorterDuff.Mode.DST_ATOP);
            this.i = composeShader;
            composeShader.setLocalMatrix(this.n);
            this.o.setShader(this.i);
            this.k.drawRoundRect(this.f, 10.0f, 10.0f, this.o);
            this.o.setAlpha(128);
            Bitmap bitmap = this.j;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.o);
            }
            float f2 = this.f6616m;
            float f3 = this.r;
            if (f2 >= f3 * 1.5f) {
                this.v = false;
                this.f6616m = (-f3) / 2.0f;
            }
            if (this.v && this.f6616m <= f3 * 1.5f) {
                postInvalidateDelayed(20L);
            }
        }
    }

    public final void LIZIZ(Canvas canvas) {
        float f = this.c + 60.0f;
        this.c = f;
        this.d.setTranslate(f, 0.0f);
        this.e.setLocalMatrix(this.d);
        this.o.setAlpha(ReportExperiment.MASK_REPORT);
        this.o.setShader(this.e);
        canvas.drawRoundRect(this.f, 10.0f, 10.0f, this.o);
        float f2 = this.c;
        float f3 = this.r;
        if (f2 >= f3 * 4.0f) {
            this.u = false;
            this.c = -f3;
        }
        if (this.u && this.c <= f3 * 4.0f) {
            postInvalidateDelayed(20L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.r = this.a.getWidth();
        float height = this.a.getHeight();
        this.s = height;
        setMeasuredDimension((int) this.r, (int) height);
    }

    public UserEnterLevelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.x = true;
        this.y = true;
        C1602600rhH c1602600rhH = new C1602600rhH(context);
        this.a = c1602600rhH;
        c1602600rhH.setDrawingCacheListener(this);
        this.b = BitmapTranslateUtils.LIZ(this.a);
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.p = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.q = paint3;
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Matrix matrix = new Matrix();
        this.n = matrix;
        matrix.setTranslate(1.0f, 0.0f);
        setWillNotDraw(false);
    }

    public final void LIZLLL(BaseEnterUserMessage baseEnterUserMessage, int i, CharSequence charSequence) {
        final C1602600rhH c1602600rhH;
        if (baseEnterUserMessage != null && (c1602600rhH = this.a) != null) {
            this.w = baseEnterUserMessage.LJII;
            View view = c1602600rhH.e;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1602600rhH.e, layoutParams);
                c1602600rhH.e.setBackgroundResource(R.drawable.__res_0x7f08619b);
                c1602600rhH.d.setVisibility(8);
                if (!TextUtils.isEmpty(charSequence)) {
                    c1602600rhH.c.setText(charSequence);
                } else {
                    c1602600rhH.c.setText(R.string.__res_0x7f119647);
                }
                c1602600rhH.b.setText(baseEnterUserMessage.LIZIZ);
                c1602600rhH.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1602600rhH.getResources(), R.color.__res_0x7f061ed5));
                c1602600rhH.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1602600rhH.getResources(), R.color.__res_0x7f061ed5));
                ImageLoader.LJIJI(baseEnterUserMessage.LJI, 0, 0, new InterfaceC1611690rvw() { // from class: X.0rhG
                    @Override // X.InterfaceC1611690rvw
                    public final void onFailed() {
                    }

                    @Override // X.InterfaceC1611690rvw
                    public final void onSuccess(Bitmap bitmap) {
                        if (bitmap != null) {
                            c1602600rhH.a.setImageBitmap(bitmap);
                            c1602600rhH.invalidate();
                            C1602600rhH c1602600rhH2 = c1602600rhH;
                            InterfaceC1602610rhI interfaceC1602610rhI = c1602600rhH2.f;
                            if (interfaceC1602610rhI != null) {
                                ((UserEnterLevelView) interfaceC1602610rhI).LJ(c1602600rhH2);
                            }
                        }
                    }
                });
            }
            this.b = BitmapTranslateUtils.LIZ(this.a);
            this.r = this.a.getWidth();
            this.s = this.a.getHeight();
            invalidate();
        }
    }
}
