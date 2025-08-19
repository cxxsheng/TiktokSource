package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar;

import X.C0X29;
import X.C0XNL;
import X.C2370311Hjm;
import X.InterfaceC2370331Hjo;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class RangeSeekBar extends View {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public float F;
    public float G;
    public boolean H;
    public final List<Bitmap> H0;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f6300J;
    public float K;
    public boolean L;
    public int L0;
    public final Paint M;
    public final RectF N;

    /* renamed from: O, reason: collision with root package name */
    public final RectF f6301O;
    public final Rect P;
    public InterfaceC2370331Hjo P0;
    public final RectF Q;
    public final Rect R;
    public SeekBar S;
    public SeekBar T;
    public SeekBar U;
    public Bitmap V;
    public boolean V0;
    public Bitmap W;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence[] f6302m;
    public float n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6303t;
    public float u;
    public int v;
    public int w;
    public float x;
    public float y;
    public float z;

    public void getStep() {
    }

    public void setEnableThumbOverlap(boolean z) {
    }

    public int getGravity() {
        return this.v;
    }

    public SeekBar getLeftSeekBar() {
        return this.S;
    }

    public float getMaxProgress() {
        return this.G;
    }

    public float getMinInterval() {
        return this.u;
    }

    public float getMinProgress() {
        return this.F;
    }

    public int getProgressBottom() {
        return this.b;
    }

    public int getProgressColor() {
        return this.o;
    }

    public int getProgressDefaultColor() {
        return this.p;
    }

    public int getProgressDefaultDrawableId() {
        return this.r;
    }

    public int getProgressDrawableId() {
        return this.q;
    }

    public int getProgressHeight() {
        return this.s;
    }

    public int getProgressLeft() {
        return this.c;
    }

    public int getProgressPaddingRight() {
        return this.L0;
    }

    public float getProgressRadius() {
        return this.n;
    }

    public int getProgressRight() {
        return this.d;
    }

    public int getProgressTop() {
        return this.a;
    }

    public int getProgressWidth() {
        return this.f6303t;
    }

    public SeekBar getRightSeekBar() {
        return this.T;
    }

    public int getSeekBarMode() {
        return this.e;
    }

    public int getStepCount() {
        return this.A;
    }

    public List<Bitmap> getStepsBitmaps() {
        return this.H0;
    }

    public int getStepsColor() {
        return this.w;
    }

    public int getStepsDrawableId() {
        return this.E;
    }

    public float getStepsHeight() {
        return this.y;
    }

    public float getStepsRadius() {
        return this.z;
    }

    public float getStepsWidth() {
        return this.x;
    }

    public int getTickMarkGravity() {
        return this.i;
    }

    public int getTickMarkInRangeTextColor() {
        return this.l;
    }

    public int getTickMarkLayoutGravity() {
        return this.j;
    }

    public int getTickMarkMode() {
        return this.f;
    }

    public CharSequence[] getTickMarkTextArray() {
        return this.f6302m;
    }

    public int getTickMarkTextColor() {
        return this.k;
    }

    public int getTickMarkTextMargin() {
        return this.g;
    }

    public int getTickMarkTextSize() {
        return this.h;
    }

    public final boolean LJIIJJI() {
        if (this.A >= 1 && this.y > 0.0f && this.x > 0.0f) {
            return true;
        }
        return false;
    }

    public int getTickMarkRawHeight() {
        CharSequence[] charSequenceArr = this.f6302m;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return 0;
        }
        return this.g + C0X29.LJ(this.h, String.valueOf(charSequenceArr[0])).height() + 3;
    }

    public final void LIZLLL() {
        if (this.V == null) {
            this.V = C0X29.LIZLLL(getContext(), this.f6303t, this.s, this.q);
        }
        if (this.W == null) {
            this.W = C0X29.LIZLLL(getContext(), this.f6303t, this.s, this.r);
        }
    }

    public final void LJ() {
        if (LJIIJJI() && this.E != 0 && this.H0.isEmpty()) {
            Bitmap bitmapLIZLLL = C0X29.LIZLLL(getContext(), (int) this.x, (int) this.y, this.E);
            for (int i = 0; i <= this.A; i++) {
                this.H0.add(bitmapLIZLLL);
            }
        }
    }

    public final void LJII() {
        SeekBar seekBar = this.U;
        if (seekBar != null && seekBar.LJIJJ > 1.0f && this.L) {
            this.L = false;
            seekBar.LJJJJ = seekBar.LJIJ;
            seekBar.LJJJJI = seekBar.LJIJI;
            int progressBottom = seekBar.LJJIJL.getProgressBottom();
            int i = seekBar.LJJJJI;
            int i2 = i / 2;
            seekBar.LJJ = progressBottom - i2;
            seekBar.LJJI = progressBottom + i2;
            seekBar.LJIIL(seekBar.LJIILLIIL, seekBar.LJJJJ, i);
        }
    }

    public final void LJIIIIZZ() {
        SeekBar seekBar = this.U;
        if (seekBar != null && seekBar.LJIJJ > 1.0f && !this.L) {
            this.L = true;
            seekBar.LJJJJ = (int) seekBar.LJI();
            seekBar.LJJJJI = (int) seekBar.LJFF();
            int progressBottom = seekBar.LJJIJL.getProgressBottom();
            int i = seekBar.LJJJJI;
            int i2 = i / 2;
            seekBar.LJJ = progressBottom - i2;
            seekBar.LJJI = progressBottom + i2;
            seekBar.LJIIL(seekBar.LJIILLIIL, seekBar.LJJJJ, i);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.F;
        savedState.b = this.G;
        savedState.c = this.u;
        C2370311Hjm[] rangeSeekBarState = getRangeSeekBarState();
        savedState.e = rangeSeekBarState[0].LIZIZ;
        savedState.f = rangeSeekBarState[1].LIZIZ;
        return savedState;
    }

    public C2370311Hjm[] getRangeSeekBarState() {
        SeekBar seekBar;
        C2370311Hjm c2370311Hjm = new C2370311Hjm();
        SeekBar seekBar2 = this.S;
        if (seekBar2 != null) {
            c2370311Hjm.LIZIZ = seekBar2.LJJIJL.getMinProgress() + ((seekBar2.LJJIJL.getMaxProgress() - seekBar2.LJJIJL.getMinProgress()) * seekBar2.LJJIFFI);
        }
        c2370311Hjm.LIZ = String.valueOf(c2370311Hjm.LIZIZ);
        if (C0X29.LIZ(c2370311Hjm.LIZIZ, this.F) == 0) {
            c2370311Hjm.LIZJ = true;
        } else if (C0X29.LIZ(c2370311Hjm.LIZIZ, this.G) == 0) {
            c2370311Hjm.LIZLLL = true;
        }
        C2370311Hjm c2370311Hjm2 = new C2370311Hjm();
        if (this.e == 2 && (seekBar = this.T) != null) {
            float minProgress = seekBar.LJJIJL.getMinProgress() + ((seekBar.LJJIJL.getMaxProgress() - seekBar.LJJIJL.getMinProgress()) * seekBar.LJJIFFI);
            c2370311Hjm2.LIZIZ = minProgress;
            c2370311Hjm2.LIZ = String.valueOf(minProgress);
            if (C0X29.LIZ(this.T.LJJIFFI, this.F) == 0) {
                c2370311Hjm2.LIZJ = true;
            } else if (C0X29.LIZ(this.T.LJJIFFI, this.G) == 0) {
                c2370311Hjm2.LIZLLL = true;
            }
        }
        return new C2370311Hjm[]{c2370311Hjm, c2370311Hjm2};
    }

    public float getRawHeight() {
        SeekBar seekBar = this.S;
        if (seekBar != null && this.T != null) {
            if (this.e == 1) {
                float fLJFF = seekBar.LIZLLL + seekBar.LJII + seekBar.LJFF + seekBar.LJFF();
                if (this.j == 1 && this.f6302m != null) {
                    return (fLJFF - (this.S.LJFF() / 2.0f)) + (this.s / 2.0f) + Math.max((this.S.LJFF() - this.s) / 2.0f, getTickMarkRawHeight());
                }
                return fLJFF;
            }
            float fMax = Math.max(seekBar.LIZLLL + seekBar.LJII + seekBar.LJFF + seekBar.LJFF(), r2.LIZLLL + r2.LJII + r2.LJFF + this.T.LJFF());
            if (this.j != 1 || this.f6302m == null) {
                return fMax;
            }
            float fMax2 = Math.max(this.S.LJFF(), this.T.LJFF());
            return (fMax - (fMax2 / 2.0f)) + (this.s / 2.0f) + Math.max((fMax2 - this.s) / 2.0f, getTickMarkRawHeight());
        }
        return 0.0f;
    }

    public void setGravity(int i) {
        this.v = i;
    }

    public void setOnRangeChangedListener(InterfaceC2370331Hjo interfaceC2370331Hjo) {
        this.P0 = interfaceC2370331Hjo;
    }

    public void setProgressBottom(int i) {
        this.b = i;
    }

    public void setProgressColor(int i) {
        this.o = i;
    }

    public void setProgressDefaultColor(int i) {
        this.p = i;
    }

    public void setProgressHeight(int i) {
        this.s = i;
    }

    public void setProgressLeft(int i) {
        this.c = i;
    }

    public void setProgressRadius(float f) {
        this.n = f;
    }

    public void setProgressRight(int i) {
        this.d = i;
    }

    public void setProgressTop(int i) {
        this.a = i;
    }

    public void setProgressWidth(int i) {
        this.f6303t = i;
    }

    public void setStepCount(int i) {
        this.A = i;
    }

    public void setStepsAutoBonding(boolean z) {
        this.C = z;
    }

    public void setStepsColor(int i) {
        this.w = i;
    }

    public void setStepsHeight(float f) {
        this.y = f;
    }

    public void setStepsRadius(float f) {
        this.z = f;
    }

    public void setStepsWidth(float f) {
        this.x = f;
    }

    public void setTickMarkGravity(int i) {
        this.i = i;
    }

    public void setTickMarkInRangeTextColor(int i) {
        this.l = i;
    }

    public void setTickMarkLayoutGravity(int i) {
        this.j = i;
    }

    public void setTickMarkMode(int i) {
        this.f = i;
    }

    public void setTickMarkTextArray(CharSequence[] charSequenceArr) {
        this.f6302m = charSequenceArr;
    }

    public void setTickMarkTextColor(int i) {
        this.k = i;
    }

    public void setTickMarkTextMargin(int i) {
        this.g = i;
    }

    public void setTickMarkTextSize(int i) {
        this.h = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.H = z;
    }

    public void setProgress(float f) {
        LJIIIZ(f, this.G);
    }

    public void setTypeface(Typeface typeface) {
        this.M.setTypeface(typeface);
    }

    public void setProgressDefaultDrawableId(int i) {
        this.r = i;
        this.W = null;
        LIZLLL();
    }

    public void setProgressDrawableId(int i) {
        this.q = i;
        this.V = null;
        LIZLLL();
    }

    public void setSeekBarMode(int i) {
        this.e = i;
        SeekBar seekBar = this.T;
        if (seekBar != null) {
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            seekBar.LJJIJIL = z;
        }
    }

    public void setStep(int i) {
        int i2 = this.A;
        if (i2 <= 0) {
            return;
        }
        setProgress((i * 100.0f) / i2);
    }

    public void setStepsDrawableId(int i) {
        ((ArrayList) this.H0).clear();
        this.E = i;
        LJ();
    }

    public void setIndicatorText(String str) {
        SeekBar seekBar;
        SeekBar seekBar2 = this.S;
        if (seekBar2 != null) {
            seekBar2.LJJIJIIJI = str;
        }
        if (this.e == 2 && (seekBar = this.T) != null) {
            seekBar.LJJIJIIJI = str;
        }
    }

    public void setIndicatorTextDecimalFormat(String str) {
        SeekBar seekBar;
        SeekBar seekBar2 = this.S;
        if (seekBar2 != null) {
            seekBar2.LJJJIL = new DecimalFormat(str);
        }
        if (this.e == 2 && (seekBar = this.T) != null) {
            seekBar.LJJJIL = new DecimalFormat(str);
        }
    }

    public void setIndicatorTextStringFormat(String str) {
        SeekBar seekBar;
        SeekBar seekBar2 = this.S;
        if (seekBar2 != null) {
            seekBar2.LJJIJLIJ = str;
        }
        if (this.e == 2 && (seekBar = this.T) != null) {
            seekBar.LJJIJLIJ = str;
        }
    }

    public final void LIZIZ(boolean z) {
        SeekBar seekBar;
        SeekBar seekBar2;
        SeekBar seekBar3;
        boolean z2 = false;
        if (z && (seekBar2 = this.U) != null) {
            SeekBar seekBar4 = this.S;
            if (seekBar2 == seekBar4) {
                z2 = true;
            } else {
                if (seekBar4 != null) {
                }
                if (this.e != 2 && (seekBar3 = this.T) != null) {
                    seekBar3.LJJIJIIJIL = !z2;
                    return;
                }
                return;
            }
            seekBar4.LJJIJIIJIL = z2;
            if (this.e != 2) {
                return;
            } else {
                return;
            }
        }
        SeekBar seekBar5 = this.S;
        if (seekBar5 != null) {
            seekBar5.LJJIJIIJIL = false;
        }
        if (this.e != 2 || (seekBar = this.T) == null) {
            return;
        }
        seekBar.LJJIJIIJIL = false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        try {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            LJIIJ(savedState.a, savedState.b, savedState.c);
            LJIIIZ(savedState.e, savedState.f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.see.ran1", "ores7ins1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setStepsBitmaps(List<Bitmap> list) {
        if (list != null && !list.isEmpty() && list.size() > this.A) {
            ((ArrayList) this.H0).clear();
            ((ArrayList) this.H0).addAll(list);
            return;
        }
        throw new IllegalArgumentException("stepsBitmaps must > stepCount !");
    }

    public final float LIZ(float f) {
        float f2 = 0.0f;
        if (this.U == null) {
            return 0.0f;
        }
        float progressLeft = ((f - getProgressLeft()) * 1.0f) / this.f6303t;
        if (f >= getProgressLeft()) {
            if (f > getProgressRight()) {
                f2 = 1.0f;
            } else {
                f2 = progressLeft;
            }
        }
        if (this.e == 2) {
            SeekBar seekBar = this.U;
            SeekBar seekBar2 = this.S;
            if (seekBar == seekBar2) {
                SeekBar seekBar3 = this.T;
                if (seekBar3 != null) {
                    float f3 = seekBar3.LJJIFFI;
                    float f4 = this.K;
                    if (f2 > f3 - f4) {
                        return f3 - f4;
                    }
                    return f2;
                }
                return f2;
            }
            if (seekBar != this.T || seekBar2 == null) {
                return f2;
            }
            float f5 = seekBar2.LJJIFFI;
            float f6 = this.K;
            if (f2 >= f5 + f6) {
                return f2;
            }
            return f5 + f6;
        }
        return f2;
    }

    public void setStepsDrawable(List<Integer> list) {
        if (list != null && !list.isEmpty() && list.size() > this.A) {
            if (LJIIJJI()) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < list.size(); i++) {
                    arrayList.add(C0X29.LIZLLL(getContext(), (int) this.x, (int) this.y, list.get(i).intValue()));
                }
                setStepsBitmaps(arrayList);
                return;
            }
            throw new IllegalArgumentException("stepsWidth must > 0, stepsHeight must > 0,stepCount must > 0 First!!");
        }
        throw new IllegalArgumentException("stepsDrawableIds must > stepCount !");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws NumberFormatException {
        SeekBar seekBar;
        float f;
        float fWidth;
        int progressBottom;
        int progressLeft;
        super.onDraw(canvas);
        Paint paint = this.M;
        CharSequence[] charSequenceArr = this.f6302m;
        if (charSequenceArr != null) {
            int length = this.f6303t / (charSequenceArr.length - 1);
            int i = 0;
            while (true) {
                CharSequence[] charSequenceArr2 = this.f6302m;
                if (i >= charSequenceArr2.length) {
                    break;
                }
                String string = charSequenceArr2[i].toString();
                if (!TextUtils.isEmpty(string)) {
                    paint.getTextBounds(string, 0, string.length(), this.R);
                    paint.setColor(this.k);
                    if (this.f == 1) {
                        int i2 = this.i;
                        if (i2 == 2) {
                            progressLeft = (getProgressLeft() + (i * length)) - this.R.width();
                        } else if (i2 == 1) {
                            fWidth = (getProgressLeft() + (i * length)) - (this.R.width() / 2.0f);
                        } else {
                            progressLeft = getProgressLeft() + (i * length);
                        }
                        fWidth = progressLeft;
                    } else {
                        try {
                            f = Float.parseFloat(string);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.see.Utils", "pafl", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            f = 0.0f;
                        }
                        C2370311Hjm[] rangeSeekBarState = getRangeSeekBarState();
                        if (C0X29.LIZ(f, rangeSeekBarState[0].LIZIZ) != -1 && C0X29.LIZ(f, rangeSeekBarState[1].LIZIZ) != 1 && this.e == 2) {
                            paint.setColor(this.l);
                        }
                        float progressLeft2 = getProgressLeft();
                        float f2 = this.f6303t;
                        float f3 = this.F;
                        fWidth = (progressLeft2 + ((f2 * (f - f3)) / (this.G - f3))) - (this.R.width() / 2.0f);
                    }
                    if (this.j == 0) {
                        progressBottom = getProgressTop() - this.g;
                    } else {
                        progressBottom = getProgressBottom() + this.g + this.R.height();
                    }
                    canvas.drawText(string, fWidth, progressBottom, paint);
                }
                i++;
            }
        }
        if (this.D) {
            LJFF(canvas, this.M);
            LJI(canvas, this.M);
        } else {
            LJI(canvas, this.M);
            LJFF(canvas, this.M);
        }
        SeekBar seekBar2 = this.S;
        if (seekBar2 != null) {
            if (seekBar2.LIZ == 3) {
                seekBar2.LJIIJJI(true);
            }
            this.S.LIZIZ(canvas);
        }
        if (this.e == 2 && (seekBar = this.T) != null) {
            if (seekBar.LIZ == 3) {
                seekBar.LJIIJJI(true);
            }
            this.T.LIZIZ(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        SeekBar seekBar;
        SeekBar seekBar2;
        SeekBar seekBar3;
        SeekBar seekBar4;
        SeekBar seekBar5;
        boolean zOnTouchEvent = true;
        if (this.H) {
            int action = motionEvent.getAction();
            float f = 1.0f;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.e == 2 && (seekBar5 = this.T) != null) {
                                seekBar5.LJIIJJI(false);
                            }
                            SeekBar seekBar6 = this.U;
                            if (seekBar6 == this.S || seekBar6 == this.T) {
                                LJII();
                            }
                            SeekBar seekBar7 = this.S;
                            if (seekBar7 != null) {
                                seekBar7.LJIIJJI(false);
                            }
                            LIZJ(motionEvent.getX(), false);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            LIZIZ(false);
                        }
                    } else {
                        float x = motionEvent.getX();
                        if (Math.abs(x - this.I) <= Math.abs(motionEvent.getY() - this.f6300J) && !this.V0) {
                            zOnTouchEvent = false;
                        } else {
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                this.V0 = true;
                            }
                            if (this.e == 2 && (seekBar3 = this.S) != null && (seekBar4 = this.T) != null && seekBar3.LJJIFFI == seekBar4.LJJIFFI) {
                                this.U.LJIIIZ();
                                InterfaceC2370331Hjo interfaceC2370331Hjo = this.P0;
                                if (interfaceC2370331Hjo != null) {
                                    interfaceC2370331Hjo.LIZ();
                                }
                                if (x - this.I > 0.0f) {
                                    SeekBar seekBar8 = this.U;
                                    if (seekBar8 != this.T) {
                                        seekBar8.LJIIJJI(false);
                                        LJII();
                                        this.U = this.T;
                                    }
                                } else {
                                    SeekBar seekBar9 = this.U;
                                    if (seekBar9 != this.S) {
                                        seekBar9.LJIIJJI(false);
                                        LJII();
                                        this.U = this.S;
                                    }
                                }
                                InterfaceC2370331Hjo interfaceC2370331Hjo2 = this.P0;
                                if (interfaceC2370331Hjo2 != null) {
                                    interfaceC2370331Hjo2.onStartTrackingTouch();
                                }
                            }
                            LJIIIIZZ();
                            SeekBar seekBar10 = this.U;
                            float f2 = seekBar10.LJJII;
                            if (f2 < 1.0f) {
                                f = 0.1f + f2;
                            }
                            seekBar10.LJJII = f;
                            this.I = x;
                            seekBar10.LJIILIIL(LIZ(x));
                            this.U.LJIIJJI(true);
                            LIZJ(x, true);
                            invalidate();
                            LIZIZ(true);
                        }
                    }
                } else {
                    float fLIZ = LIZ(motionEvent.getX());
                    if (LJIIJJI() && this.C) {
                        this.U.LJIILIIL(new BigDecimal(fLIZ / r4).setScale(0, RoundingMode.HALF_UP).intValue() * (1.0f / this.A));
                    } else {
                        this.U.LJIILIIL(fLIZ);
                    }
                    if (this.e == 2 && (seekBar2 = this.T) != null) {
                        seekBar2.LJIIJJI(false);
                    }
                    SeekBar seekBar11 = this.S;
                    if (seekBar11 != null) {
                        seekBar11.LJIIJJI(false);
                    }
                    this.U.LJIIIZ();
                    LJII();
                    LIZJ(motionEvent.getX(), false);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    InterfaceC2370331Hjo interfaceC2370331Hjo3 = this.P0;
                    if (interfaceC2370331Hjo3 != null) {
                        interfaceC2370331Hjo3.LIZ();
                    }
                    LIZIZ(false);
                }
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                this.I = motionEvent.getX();
                this.f6300J = motionEvent.getY();
                this.V0 = false;
                if (this.e == 2) {
                    SeekBar seekBar12 = this.S;
                    if (seekBar12 != null && (seekBar = this.T) != null) {
                        if (seekBar.LJJIFFI >= 1.0f && seekBar12.LIZ(motionEvent.getX(), motionEvent.getY())) {
                            this.U = this.S;
                            LJIIIIZZ();
                        } else if (this.T.LIZ(motionEvent.getX(), motionEvent.getY())) {
                            this.U = this.T;
                            LJIIIIZZ();
                        } else {
                            float progressLeft = ((this.I - getProgressLeft()) * 1.0f) / this.f6303t;
                            if (Math.abs(this.S.LJJIFFI - progressLeft) < Math.abs(this.T.LJJIFFI - progressLeft)) {
                                this.U = this.S;
                            } else {
                                this.U = this.T;
                            }
                            this.U.LJIILIIL(LIZ(this.I));
                        }
                    }
                } else {
                    this.U = this.S;
                    LJIIIIZZ();
                }
                InterfaceC2370331Hjo interfaceC2370331Hjo4 = this.P0;
                if (interfaceC2370331Hjo4 != null) {
                    interfaceC2370331Hjo4.onStartTrackingTouch();
                }
                LIZIZ(true);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.see.ran1", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_seekbar_RangeSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(float f, boolean z) {
        if (this.P0 == null) {
            return;
        }
        if (LJIIJJI() && this.C) {
            this.P0.LIZIZ(this, new BigDecimal(LIZ(f) / (1.0f / this.A)).setScale(0, RoundingMode.HALF_UP).intValue(), z);
        }
        this.P0.LIZJ(this, getRangeSeekBarState()[0].LIZIZ);
    }

    public final void LJIIIZ(float f, float f2) {
        SeekBar seekBar;
        float fMin = Math.min(f, f2);
        float fMax = Math.max(fMin, f2);
        float f3 = fMax - fMin;
        float f4 = this.u;
        if (f3 < f4) {
            fMin = fMax - f4;
        }
        float f5 = this.F;
        if (fMin >= f5) {
            float f6 = this.G;
            if (fMax <= f6) {
                float f7 = f6 - f5;
                SeekBar seekBar2 = this.S;
                if (seekBar2 != null) {
                    seekBar2.LJJIFFI = Math.abs(fMin - f5) / f7;
                }
                if (this.e == 2 && (seekBar = this.T) != null) {
                    seekBar.LJJIFFI = Math.abs(fMax - this.F) / f7;
                }
                invalidate();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setProgress() max > (preset max - offsetValue) . #max:");
            sb.append(fMax);
            sb.append(" #preset max:");
            sb.append(fMax);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setProgress() min < (preset min - offsetValue) . #min:");
        sb2.append(fMin);
        sb2.append(" #preset min:");
        sb2.append(fMax);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float rawHeight;
        int i3;
        int iMakeMeasureSpec;
        float rawHeight2;
        float fMax;
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else if (mode == Integer.MIN_VALUE && (getParent() instanceof ViewGroup) && size == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((View) getParent()).getMeasuredHeight(), Integer.MIN_VALUE);
        } else {
            if (this.v == 2) {
                if (this.f6302m != null && this.j == 1) {
                    rawHeight2 = getRawHeight();
                    fMax = getTickMarkRawHeight();
                } else if (this.T != null && this.S != null) {
                    rawHeight2 = getRawHeight();
                    fMax = Math.max(this.S.LJFF(), this.T.LJFF()) / 2.0f;
                } else {
                    i3 = 0;
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                }
                rawHeight = (rawHeight2 - fMax) * 2.0f;
            } else {
                rawHeight = getRawHeight();
            }
            i3 = (int) rawHeight;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, iMakeMeasureSpec);
    }

    public final void LJFF(Canvas canvas, Paint paint) {
        boolean z;
        SeekBar seekBar;
        Bitmap bitmap = this.W;
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawBitmap(this.W, (Rect) null, this.N, paint);
        } else {
            paint.setColor(this.p);
            RectF rectF = this.N;
            float f = this.n;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        if (this.e == 2) {
            if (this.S != null && this.T != null) {
                this.f6301O.top = getProgressTop();
                this.f6301O.left = r1.LJIJJLI + (this.S.LJI() / 2.0f) + (this.f6303t * this.S.LJJIFFI);
                this.f6301O.right = r1.LJIJJLI + (this.T.LJI() / 2.0f) + (this.f6303t * this.T.LJJIFFI);
                this.f6301O.bottom = getProgressBottom();
            }
        } else if (this.S != null) {
            this.f6301O.top = getProgressTop();
            this.f6301O.left = r4.LJIJJLI + (this.S.LJI() / 2.0f);
            this.f6301O.right = r1.LJIJJLI + (this.S.LJI() / 2.0f) + (this.f6303t * this.S.LJJIFFI);
            this.f6301O.bottom = getProgressBottom();
        }
        Bitmap bitmap2 = this.V;
        if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2.getWidth() > 0 && bitmap2.getHeight() > 0) {
            Rect rect = this.P;
            rect.top = 0;
            rect.bottom = this.V.getHeight();
            int width = this.V.getWidth();
            if (this.e == 2) {
                SeekBar seekBar2 = this.S;
                if (seekBar2 != null && (seekBar = this.T) != null) {
                    Rect rect2 = this.P;
                    float f2 = width;
                    rect2.left = (int) (seekBar2.LJJIFFI * f2);
                    rect2.right = (int) (f2 * seekBar.LJJIFFI);
                }
            } else {
                SeekBar seekBar3 = this.S;
                if (seekBar3 != null) {
                    Rect rect3 = this.P;
                    rect3.left = 0;
                    rect3.right = (int) (width * seekBar3.LJJIFFI);
                }
            }
            canvas.drawBitmap(this.V, this.P, this.f6301O, (Paint) null);
            return;
        }
        paint.setColor(this.o);
        RectF rectF2 = this.f6301O;
        float f3 = this.n;
        canvas.drawRoundRect(rectF2, f3, f3, paint);
    }

    public final void LJI(Canvas canvas, Paint paint) {
        int i = 0;
        if (LJIIJJI()) {
            float progressWidth = (getProgressWidth() * 1.0f) / this.A;
            float progressHeight = (this.y - getProgressHeight()) / 2.0f;
            while (i <= this.A) {
                float progressLeft = (getProgressLeft() + (i * progressWidth)) - (this.x / 2.0f);
                this.Q.set(progressLeft, getProgressTop() - progressHeight, this.x + progressLeft, getProgressBottom() + progressHeight);
                if (!((ArrayList) this.H0).isEmpty() && ((ArrayList) this.H0).size() > i) {
                    canvas.drawBitmap((Bitmap) ((ArrayList) this.H0).get(i), (Rect) null, this.Q, paint);
                } else {
                    paint.setColor(this.w);
                    if (this.D) {
                        canvas.drawCircle(progressLeft + (this.x / 2.0f), (getProgressTop() + getProgressBottom()) / 2.0f, this.x, paint);
                    } else {
                        RectF rectF = this.Q;
                        float f = this.z;
                        canvas.drawRoundRect(rectF, f, f, paint);
                    }
                }
                i++;
            }
            return;
        }
        if (this.B) {
            float progressHeight2 = (this.y - getProgressHeight()) / 2.0f;
            do {
                float progressLeft2 = (getProgressLeft() + (getProgressWidth() * i)) - (this.x / 2.0f);
                this.Q.set(progressLeft2, getProgressTop() - progressHeight2, this.x + progressLeft2, getProgressBottom() + progressHeight2);
                if (!((ArrayList) this.H0).isEmpty() && ((ArrayList) this.H0).size() > i) {
                    canvas.drawBitmap((Bitmap) ((ArrayList) this.H0).get(i), (Rect) null, this.Q, paint);
                } else {
                    paint.setColor(this.w);
                    if (this.D) {
                        canvas.drawCircle(progressLeft2 + (this.x / 2.0f), (getProgressTop() + getProgressBottom()) / 2.0f, this.x, paint);
                    } else {
                        RectF rectF2 = this.Q;
                        float f2 = this.z;
                        canvas.drawRoundRect(rectF2, f2, f2, paint);
                    }
                }
                i++;
            } while (i <= 1);
        }
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = true;
        this.M = new Paint();
        this.N = new RectF();
        this.f6301O = new RectF();
        this.P = new Rect();
        this.Q = new RectF();
        this.R = new Rect();
        this.H0 = new ArrayList();
        this.V0 = false;
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b49, R.attr.__res_0x7f040b4c, R.attr.__res_0x7f040b4e, R.attr.__res_0x7f040b50, R.attr.__res_0x7f040b51, R.attr.__res_0x7f040b52, R.attr.__res_0x7f040b55, R.attr.__res_0x7f040b56, R.attr.__res_0x7f040b57, R.attr.__res_0x7f040b58, R.attr.__res_0x7f040b59, R.attr.__res_0x7f040b5c, R.attr.__res_0x7f040b5e, R.attr.__res_0x7f040b5f, R.attr.__res_0x7f040b61, R.attr.__res_0x7f040b64, R.attr.__res_0x7f040b65, R.attr.__res_0x7f040b66, R.attr.__res_0x7f040b67, R.attr.__res_0x7f040b68, R.attr.__res_0x7f040b6b, R.attr.__res_0x7f040b6c, R.attr.__res_0x7f040b6e, R.attr.__res_0x7f040b6f, R.attr.__res_0x7f040b70, R.attr.__res_0x7f040b71, R.attr.__res_0x7f040b72, R.attr.__res_0x7f040b73, R.attr.__res_0x7f040b74, R.attr.__res_0x7f040b75, R.attr.__res_0x7f040b76, R.attr.__res_0x7f040b77, R.attr.__res_0x7f040b79, R.attr.__res_0x7f040b7a, R.attr.__res_0x7f040b7b, R.attr.__res_0x7f040b7c, R.attr.__res_0x7f040b7d, R.attr.__res_0x7f040b7e, R.attr.__res_0x7f040b7f, R.attr.__res_0x7f040b80, R.attr.__res_0x7f040b81, R.attr.__res_0x7f040b82, R.attr.__res_0x7f040b83, R.attr.__res_0x7f040b84, R.attr.__res_0x7f040b85, R.attr.__res_0x7f040b86, R.attr.__res_0x7f040b87, R.attr.__res_0x7f040b88, R.attr.__res_0x7f040b89, R.attr.__res_0x7f040b8a});
            this.e = typedArrayObtainStyledAttributes.getInt(20, 2);
            this.F = typedArrayObtainStyledAttributes.getFloat(18, 0.0f);
            this.G = typedArrayObtainStyledAttributes.getFloat(17, 100.0f);
            this.u = typedArrayObtainStyledAttributes.getFloat(19, 0.0f);
            this.v = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.o = typedArrayObtainStyledAttributes.getColor(21, -11806366);
            this.n = (int) typedArrayObtainStyledAttributes.getDimension(26, -1.0f);
            this.p = typedArrayObtainStyledAttributes.getColor(22, -2631721);
            this.q = typedArrayObtainStyledAttributes.getResourceId(23, 0);
            this.r = typedArrayObtainStyledAttributes.getResourceId(24, 0);
            this.s = (int) typedArrayObtainStyledAttributes.getDimension(25, C0X29.LIZIZ(getContext(), 2.0f));
            this.f = typedArrayObtainStyledAttributes.getInt(44, 0);
            this.i = typedArrayObtainStyledAttributes.getInt(41, 1);
            this.j = typedArrayObtainStyledAttributes.getInt(43, 0);
            this.f6302m = typedArrayObtainStyledAttributes.getTextArray(46);
            this.g = (int) typedArrayObtainStyledAttributes.getDimension(48, C0X29.LIZIZ(getContext(), 7.0f));
            this.h = (int) typedArrayObtainStyledAttributes.getDimension(49, C0X29.LIZIZ(getContext(), 12.0f));
            this.k = typedArrayObtainStyledAttributes.getColor(47, this.p);
            this.l = typedArrayObtainStyledAttributes.getColor(47, this.o);
            this.A = typedArrayObtainStyledAttributes.getInt(35, 0);
            this.B = typedArrayObtainStyledAttributes.getBoolean(33, false);
            this.w = typedArrayObtainStyledAttributes.getColor(29, -6447715);
            this.z = typedArrayObtainStyledAttributes.getDimension(32, 0.0f);
            this.x = typedArrayObtainStyledAttributes.getDimension(34, 0.0f);
            this.y = typedArrayObtainStyledAttributes.getDimension(31, 0.0f);
            this.E = typedArrayObtainStyledAttributes.getResourceId(30, 0);
            this.C = typedArrayObtainStyledAttributes.getBoolean(27, true);
            this.D = typedArrayObtainStyledAttributes.getBoolean(28, false);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.see.ran1", "inatt6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.M.setFlags(1);
        this.M.setStyle(Paint.Style.FILL);
        this.M.setColor(this.p);
        this.M.setTextSize(this.h);
        this.S = new SeekBar(this, attributeSet, true);
        SeekBar seekBar = new SeekBar(this, attributeSet, false);
        this.T = seekBar;
        seekBar.LJJIJIL = this.e != 1;
        LJ();
    }

    public final void LJIIJ(float f, float f2, float f3) {
        SeekBar seekBar;
        SeekBar seekBar2;
        if (f2 > f) {
            if (f3 >= 0.0f) {
                float f4 = f2 - f;
                if (f3 < f4) {
                    this.G = f2;
                    this.F = f;
                    this.u = f3;
                    float f5 = f3 / f4;
                    this.K = f5;
                    if (this.e == 2 && (seekBar = this.S) != null && (seekBar2 = this.T) != null) {
                        float f6 = seekBar.LJJIFFI;
                        if (f6 + f5 <= 1.0f && f6 + f5 > seekBar2.LJJIFFI) {
                            seekBar2.LJJIFFI = f6 + f5;
                        } else {
                            float f7 = seekBar2.LJJIFFI;
                            if (f7 - f5 >= 0.0f && f7 - f5 < f6) {
                                seekBar.LJJIFFI = f7 - f5;
                            }
                        }
                    }
                    invalidate();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setRange() interval must be less than (max - min) ! #minInterval:");
                sb.append(f3);
                sb.append(" #max - min:");
                sb.append(f4);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setRange() interval must be greater than zero ! #minInterval:");
            sb2.append(f3);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setRange() max must be greater than min ! #max:");
        sb3.append(f2);
        sb3.append(" #min:");
        sb3.append(f);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        SeekBar seekBar;
        SeekBar seekBar2;
        SeekBar seekBar3;
        float fMax;
        super.onSizeChanged(i, i2, i3, i4);
        int paddingBottom = (i2 - getPaddingBottom()) - getPaddingTop();
        if (i2 > 0 && (seekBar2 = this.S) != null && (seekBar3 = this.T) != null) {
            int i5 = this.v;
            if (i5 == 0) {
                if (seekBar2.LIZ == 1 && seekBar3.LIZ == 1) {
                    fMax = 0.0f;
                } else {
                    fMax = Math.max(seekBar2.LIZLLL(), this.T.LIZLLL());
                }
                float fMax2 = Math.max(this.S.LJFF(), this.T.LJFF());
                float f = this.s;
                float f2 = fMax2 - (f / 2.0f);
                this.a = (int) (((f2 - f) / 2.0f) + fMax);
                if (this.f6302m != null && this.j == 0) {
                    this.a = (int) Math.max(getTickMarkRawHeight(), fMax + ((f2 - this.s) / 2.0f));
                }
                this.b = this.a + this.s;
            } else if (i5 == 1) {
                if (this.f6302m != null && this.j == 1) {
                    this.b = paddingBottom - getTickMarkRawHeight();
                } else {
                    this.b = (int) ((paddingBottom - (Math.max(seekBar2.LJFF(), this.T.LJFF()) / 2.0f)) + (this.s / 2.0f));
                }
                this.a = this.b - this.s;
            } else {
                int i6 = this.s;
                int i7 = (paddingBottom - i6) / 2;
                this.a = i7;
                this.b = i7 + i6;
            }
            int iMax = ((int) Math.max(this.S.LJI(), this.T.LJI())) / 2;
            this.c = getPaddingLeft() + iMax;
            int paddingRight = (i - iMax) - getPaddingRight();
            this.d = paddingRight;
            this.f6303t = paddingRight - this.c;
            RectF rectF = this.N;
            if (rectF != null) {
                rectF.set(getProgressLeft(), getProgressTop(), getProgressRight(), getProgressBottom());
            }
            this.L0 = i - this.d;
            if (this.n <= 0.0f) {
                this.n = (int) ((getProgressBottom() - getProgressTop()) * 0.45f);
            }
            LIZLLL();
        }
        LJIIJ(this.F, this.G, this.u);
        int progressBottom = (getProgressBottom() + getProgressTop()) / 2;
        SeekBar seekBar4 = this.S;
        if (seekBar4 != null) {
            seekBar4.LJIIJ(getProgressLeft(), progressBottom);
        }
        if (this.e == 2 && (seekBar = this.T) != null) {
            seekBar.LJIIJ(getProgressLeft(), progressBottom);
        }
    }
}
