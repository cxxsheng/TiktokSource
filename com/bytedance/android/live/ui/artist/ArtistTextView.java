package com.bytedance.android.live.ui.artist;

import X.AbstractC1171100gTJ;
import X.C0XNL;
import X.C1621630sBy;
import X.C2295821Emv;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ui.artist.ArtistTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ArtistTextView extends View {
    public final C2295821Emv a;
    public final TextPaint b;
    public TextArtist c;
    public CharSequence d;
    public int e;
    public float f;
    public float g;
    public int h;
    public CharSequence i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6207m;
    public int n;
    public final RectF o;
    public Function1<? super MotionEvent, Boolean> p;
    public Function1<? super MotionEvent, Boolean> q;
    public Function1<? super MotionEvent, Boolean> r;
    public AbstractC1171100gTJ s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6208t;
    public final GestureDetector u;

    public final boolean getAlwaysUseAreaWidthForDisplay() {
        return this.j;
    }

    public final CharSequence getEllipsis() {
        return this.i;
    }

    public final float getExtraLineSpacing() {
        return this.g;
    }

    public final boolean getIncludeFontPadding() {
        return this.l;
    }

    public final int getMaxLines() {
        return this.h;
    }

    public final int getMaxWidth() {
        return this.f6207m;
    }

    public final int getMeasureWidth() {
        return this.n;
    }

    public final boolean getNeedAddFakeSpace() {
        return this.k;
    }

    public final Function1<MotionEvent, Boolean> getOnTextContentClick() {
        return this.p;
    }

    public final Function1<MotionEvent, Boolean> getOnTextContentDoubleClick() {
        return this.q;
    }

    public final Function1<MotionEvent, Boolean> getOnTextContentLongClick() {
        return this.r;
    }

    public final CharSequence getText() {
        return this.d;
    }

    public final TextArtist getTextArtist() {
        return this.c;
    }

    public final int getTextColor() {
        return this.e;
    }

    public final C2295821Emv getTextPaint() {
        return this.a;
    }

    public final TextPaint getTextPaintForSpan() {
        return this.b;
    }

    public final float getTextSize() {
        return this.f;
    }

    public final float getMaxLineWidth() {
        return this.c.LJIIIIZZ();
    }

    public final void setMaxWidth(int i) {
        this.f6207m = i;
    }

    public final void setMeasureWidth(int i) {
        this.n = i;
    }

    public final void setOnTextContentClick(Function1<? super MotionEvent, Boolean> function1) {
        this.p = function1;
    }

    public final void setOnTextContentDoubleClick(Function1<? super MotionEvent, Boolean> function1) {
        this.q = function1;
    }

    public final void setOnTextContentLongClick(Function1<? super MotionEvent, Boolean> function1) {
        this.r = function1;
    }

    public final void setTextColor(int i) {
        this.e = i;
    }

    public final void setAlwaysUseAreaWidthForDisplay(boolean z) {
        this.j = z;
        this.c.LJIILL = z;
        requestLayout();
    }

    public final void setEllipsis(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.i = value;
        this.c.LJIILL(value);
        requestLayout();
    }

    public final void setExtraLineSpacing(float f) {
        this.g = f;
        this.c.LJIIL = f;
        requestLayout();
    }

    public final void setIncludeFontPadding(boolean z) {
        this.l = z;
        this.c.LJIIZILJ = z;
        requestLayout();
    }

    public final void setNeedAddFakeSpace(boolean z) {
        this.k = z;
        this.c.LJIILLIIL = z;
        requestLayout();
    }

    public final void setMaxLines(int i) {
        this.h = i;
        TextArtist textArtist = this.c;
        textArtist.getClass();
        textArtist.LJJIJ = Math.max(0, i);
        requestLayout();
    }

    public final void setTextSize(float f) {
        this.f = f;
        this.a.setTextSize(f);
        this.c.LJIILJJIL = this.f;
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        getHeight();
        getPaddingTop();
        getPaddingBottom();
        this.c.LJFF(this.n, canvas);
        canvas.restore();
    }

    public final void setText(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.d = value;
        this.a.setTextSize(this.f);
        this.a.setColor(this.e);
        TextArtist textArtist = new TextArtist(value, this.a, this.b, true);
        textArtist.LJIILIIL = this.e;
        textArtist.LJIILJJIL = this.f;
        textArtist.LJIIL = this.g;
        textArtist.LJJIJ = Math.max(0, this.h);
        textArtist.LJIILL(this.i);
        textArtist.LJIILL = this.j;
        textArtist.LJIIZILJ = this.l;
        textArtist.LJIILLIIL = this.k;
        this.c = textArtist;
        requestLayout();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Spanned spanned;
        Integer numValueOf;
        AbstractC1171100gTJ[] abstractC1171100gTJArr;
        CharSequence charSequence = this.d;
        if (charSequence instanceof Spanned) {
            spanned = (Spanned) charSequence;
        } else {
            spanned = null;
        }
        boolean zOnTouchEvent = false;
        if ((spanned != null && (abstractC1171100gTJArr = (AbstractC1171100gTJ[]) spanned.getSpans(0, charSequence.length(), AbstractC1171100gTJ.class)) != null && abstractC1171100gTJArr.length != 0) || this.p != null || this.r != null || this.q != null) {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null && numValueOf.intValue() == 3) {
                invalidate();
                this.s = null;
            }
            getContext();
            if (motionEvent != null) {
                zOnTouchEvent = this.u.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ui.artist.ArtistTextView", "com_bytedance_android_live_ui_artist_ArtistTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1171100gTJ LIZ(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ui.artist.ArtistTextView.LIZ(android.view.MotionEvent):X.0gTJ");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C2295821Emv c2295821Emv = new C2295821Emv();
        this.a = c2295821Emv;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.c = new TextArtist("", c2295821Emv, textPaint, true);
        this.d = "";
        this.e = -1;
        this.f = C1621630sBy.LIZIZ(16.0f);
        this.g = C1621630sBy.LIZIZ(2.0f);
        this.h = UserPublishActiveness.INVALID_VALUE;
        this.i = "";
        this.j = true;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(C1621630sBy.LIZIZ(0.5f));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C6C7C9"));
        this.o = new RectF();
        this.u = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.1Emr
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ArtistTextView artistTextView = this.a;
                artistTextView.f6208t = false;
                AbstractC1171100gTJ abstractC1171100gTJLIZ = artistTextView.LIZ(e);
                if (abstractC1171100gTJLIZ != null) {
                    ArtistTextView artistTextView2 = this.a;
                    artistTextView2.s = abstractC1171100gTJLIZ;
                    artistTextView2.invalidate();
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LIZ(e) != null) {
                    ArtistTextView widget = this.a;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                }
                Function1<MotionEvent, Boolean> onTextContentLongClick = this.a.getOnTextContentLongClick();
                if (onTextContentLongClick != null) {
                    onTextContentLongClick.invoke(e);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LIZ(e) != null) {
                    ArtistTextView widget = this.a;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                }
                Function1<MotionEvent, Boolean> onTextContentDoubleClick = this.a.getOnTextContentDoubleClick();
                if (onTextContentDoubleClick == null || !onTextContentDoubleClick.invoke(e).booleanValue()) {
                    return false;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Function1<MotionEvent, Boolean> onTextContentClick;
                Intrinsics.checkNotNullParameter(e, "e");
                ArtistTextView artistTextView = this.a;
                if (artistTextView.f6208t) {
                    artistTextView.f6208t = false;
                    return false;
                }
                AbstractC1171100gTJ abstractC1171100gTJLIZ = artistTextView.LIZ(e);
                if ((abstractC1171100gTJLIZ == null || !abstractC1171100gTJLIZ.LIZ()) && ((onTextContentClick = this.a.getOnTextContentClick()) == null || !onTextContentClick.invoke(e).booleanValue())) {
                    return false;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.getOnTextContentDoubleClick() == null) {
                    ArtistTextView artistTextView = this.a;
                    AbstractC1171100gTJ abstractC1171100gTJ = artistTextView.s;
                    if (abstractC1171100gTJ == null) {
                        Function1<MotionEvent, Boolean> onTextContentClick = artistTextView.getOnTextContentClick();
                        if (onTextContentClick != null) {
                            onTextContentClick.invoke(e);
                        }
                        this.a.f6208t = true;
                    } else {
                        abstractC1171100gTJ.LIZ();
                        this.a.f6208t = true;
                    }
                }
                this.a.invalidate();
                this.a.s = null;
                return super.onSingleTapUp(e);
            }
        });
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingLeft;
        int paddingRight;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            this.n = (size - getPaddingLeft()) - getPaddingRight();
            setMeasuredDimension(size, size2);
            return;
        }
        int i3 = this.f6207m;
        if (i3 <= 0) {
            paddingLeft = size - getPaddingLeft();
            paddingRight = getPaddingRight();
        } else {
            paddingLeft = i3 - getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int i4 = paddingLeft - paddingRight;
        this.n = i4;
        this.c.LIZ(i4, this.o);
        if (mode != 1073741824) {
            size = ((int) (this.o.width() + 0.5f)) + getPaddingLeft() + getPaddingRight();
        }
        if (mode2 != 1073741824) {
            size2 = ((int) (this.o.height() + 0.5f)) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }
}
