package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext.TextArtist;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Emq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2295771Emq extends View {
    public final C2295831Emw a;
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
    public int f4850m;
    public int n;
    public final RectF o;
    public Function1<? super MotionEvent, Boolean> p;
    public Function1<? super MotionEvent, Boolean> q;
    public Function1<? super MotionEvent, Boolean> r;
    public AbstractC1171110gTK s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4851t;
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
        return this.f4850m;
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

    public final int getTextColor() {
        return this.e;
    }

    public final float getTextSize() {
        return this.f;
    }

    public final float getMaxLineWidth() {
        return this.c.LJIIJ();
    }

    public final void setMaxWidth(int i) {
        this.f4850m = i;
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
        this.c.LJIILJJIL = z;
        requestLayout();
    }

    public final void setEllipsis(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.i = value;
        this.c.LJIILLIIL(value);
        requestLayout();
    }

    public final void setExtraLineSpacing(float f) {
        this.g = f;
        this.c.LJIIJJI = f;
        requestLayout();
    }

    public final void setIncludeFontPadding(boolean z) {
        this.l = z;
        this.c.LJIILLIIL = z;
        requestLayout();
    }

    public final void setNeedAddFakeSpace(boolean z) {
        this.k = z;
        this.c.LJIILL = z;
        requestLayout();
    }

    public final void setMaxLines(int i) {
        this.h = i;
        TextArtist textArtist = this.c;
        textArtist.getClass();
        textArtist.LJJIIZ = Math.max(0, i);
        requestLayout();
    }

    public final void setTextSize(float f) {
        this.f = f;
        this.a.setTextSize(f);
        this.c.LJIILIIL = this.f;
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
        this.c.LJII(this.n, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null && numValueOf.intValue() == 3) {
            invalidate();
            this.s = null;
        }
        getContext();
        GestureDetector gestureDetector = this.u;
        Intrinsics.checkNotNull(motionEvent);
        Boolean boolValueOf = Boolean.valueOf(gestureDetector.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.videofileplay.w.richtext.ArtistTextView", "com_ss_android_ugc_aweme_im_sdk_videofileplay_widget_richtext_ArtistTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.d = value;
        this.a.setTextSize(this.f);
        this.a.setColor(this.e);
        TextArtist textArtist = new TextArtist(value, this.a, this.b);
        textArtist.LJIIL = this.e;
        textArtist.LJIILIIL = this.f;
        textArtist.LJIIJJI = this.g;
        textArtist.LJJIIZ = Math.max(0, this.h);
        textArtist.LJIILLIIL(this.i);
        textArtist.LJIILJJIL = this.j;
        textArtist.LJIILLIIL = this.l;
        textArtist.LJIILL = this.k;
        this.c = textArtist;
        requestLayout();
    }

    public final AbstractC1171110gTK LIZ(MotionEvent motionEvent) {
        Spanned spanned;
        int iIntValue;
        float f;
        CharSequence charSequence = this.d;
        if (!(charSequence instanceof Spanned) || (spanned = (Spanned) charSequence) == null) {
            return null;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        TextArtist textArtist = this.c;
        float paddingLeft = x - getPaddingLeft();
        float paddingTop = y - getPaddingTop();
        int iLJIIIIZZ = textArtist.LJIIIIZZ();
        int i = 0;
        float f2 = 0.0f;
        while (true) {
            if (i >= iLJIIIIZZ) {
                break;
            }
            float f3 = textArtist.LJIJJLI[textArtist.LJIL.get(i).getStart().intValue()];
            Paint.FontMetrics fontMetrics = textArtist.LJJIJIIJIL;
            float f4 = fontMetrics.descent;
            float f5 = 2;
            float f6 = (textArtist.LJIIJJI / f5) + ((textArtist.LJJIJLIJ / f5) - (((f4 - fontMetrics.ascent) / f5) - f4));
            if (f2 > 0.0f) {
                f = f2 + f6;
            } else {
                f = 0.0f;
            }
            if (f <= paddingTop && paddingTop <= f6 + f3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("touchY: ");
                sb.append(paddingTop);
                sb.append(", touched line is ");
                sb.append(i);
                StringBuilderCache.release(sb);
                if (i < 0 || i >= textArtist.LJIIIIZZ()) {
                    break;
                }
                IntRange intRange = textArtist.LJIL.get(i);
                Intrinsics.checkNotNullExpressionValue(intRange, "get(...)");
                IntRange intRange2 = intRange;
                iIntValue = intRange2.getStart().intValue();
                int iIntValue2 = intRange2.getEndInclusive().intValue();
                if (iIntValue <= iIntValue2) {
                    while (true) {
                        float f7 = textArtist.LJIJJ[iIntValue];
                        if (paddingLeft <= textArtist.LJIJI[iIntValue] + f7 && f7 <= paddingLeft) {
                            break;
                        }
                        if (iIntValue == iIntValue2) {
                            break;
                        }
                        iIntValue++;
                    }
                }
            } else {
                i++;
                f2 = f3;
            }
        }
        iIntValue = -1;
        int iLIZ = textArtist.LIZ(iIntValue);
        AbstractC1171110gTK[] abstractC1171110gTKArr = (AbstractC1171110gTK[]) spanned.getSpans(iLIZ, iLIZ, AbstractC1171110gTK.class);
        Intrinsics.checkNotNull(abstractC1171110gTKArr);
        if (abstractC1171110gTKArr.length == 0) {
            return null;
        }
        return abstractC1171110gTKArr[0];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2295771Emq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C1752040vaJ LIZIZ(int i, String text) {
        CharSequence charSequenceSubSequence;
        SpannableStringBuilder spannableStringBuilderAppend;
        Intrinsics.checkNotNullParameter(text, "text");
        this.a.setTextSize(this.f);
        this.a.setColor(this.e);
        TextArtist textArtist = new TextArtist(text, this.a, this.b);
        textArtist.LJIIL = this.e;
        textArtist.LJIILIIL = this.f;
        textArtist.LJIIJJI = this.g;
        textArtist.LJJIIZ = Math.max(0, this.h);
        textArtist.LJIILLIIL(this.i);
        textArtist.LJIILJJIL = this.j;
        textArtist.LJIILLIIL = this.l;
        textArtist.LJIILL = this.k;
        textArtist.LJIIL(i);
        if (textArtist.LJIIIIZZ() < textArtist.LJJIIZ) {
            spannableStringBuilderAppend = new SpannableStringBuilder(textArtist.LIZ);
        } else {
            int lastIndex = StringsKt__StringsKt.getLastIndex(textArtist.LIZ);
            IntRange intRange = textArtist.LJIL.get(textArtist.LJJIIZ - 1);
            Intrinsics.checkNotNullExpressionValue(intRange, "get(...)");
            IntRange intRange2 = intRange;
            float fWidth = textArtist.LJJIJIIJI.width();
            float f = i;
            if (fWidth <= f - (textArtist.LJIJJ[intRange2.getLast()] + textArtist.LJIJI[intRange2.getLast()])) {
                lastIndex = intRange2.getLast();
            } else {
                int first = intRange2.getFirst();
                int last = intRange2.getLast();
                if (first <= last) {
                    while (true) {
                        int i2 = lastIndex;
                        lastIndex = first;
                        if (textArtist.LJIJJ[first] + textArtist.LJIJI[first] + fWidth >= f) {
                            lastIndex = i2;
                            break;
                        }
                        if (first == last) {
                            break;
                        }
                        first++;
                    }
                }
            }
            int iLIZ = textArtist.LIZ(lastIndex);
            if (iLIZ > 0) {
                charSequenceSubSequence = textArtist.LIZ.subSequence(0, iLIZ);
            } else {
                charSequenceSubSequence = "";
            }
            spannableStringBuilderAppend = new SpannableStringBuilder(charSequenceSubSequence).append(textArtist.LJJIIZI);
            Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        }
        return new C1752040vaJ(textArtist.LJIIIIZZ(), spannableStringBuilderAppend);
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
        int i3 = this.f4850m;
        if (i3 <= 0) {
            paddingLeft = size - getPaddingLeft();
            paddingRight = getPaddingRight();
        } else {
            paddingLeft = i3 - getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int i4 = paddingLeft - paddingRight;
        this.n = i4;
        this.c.LIZIZ(i4, this.o);
        if (mode != 1073741824) {
            size = ((int) (this.o.width() + 0.5f)) + getPaddingLeft() + getPaddingRight();
        }
        if (mode2 != 1073741824) {
            size2 = ((int) (this.o.height() + ((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 1)))) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2295771Emq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C2295831Emw c2295831Emw = new C2295831Emw();
        this.a = c2295831Emw;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.c = new TextArtist("", c2295831Emw, textPaint);
        this.d = "";
        this.e = -1;
        this.f = UIUtils.dip2Px(C1740710vI2.LIZJ(), 16);
        this.g = (C1740710vI2.LIZJ().getResources().getDisplayMetrics().density * 2) + 0.5f;
        this.h = UserPublishActiveness.INVALID_VALUE;
        this.i = "";
        this.j = true;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth((C1740710vI2.LIZJ().getResources().getDisplayMetrics().density * 0.5f) + 0.5f);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C6C7C9"));
        this.o = new RectF();
        this.u = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.1Ems
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C2295771Emq c2295771Emq = this.a;
                c2295771Emq.f4851t = false;
                AbstractC1171110gTK abstractC1171110gTKLIZ = c2295771Emq.LIZ(e);
                if (abstractC1171110gTKLIZ != null) {
                    C2295771Emq c2295771Emq2 = this.a;
                    c2295771Emq2.s = abstractC1171110gTKLIZ;
                    c2295771Emq2.invalidate();
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LIZ(e) != null) {
                    C2295771Emq widget = this.a;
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
                    C2295771Emq widget = this.a;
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
                C2295771Emq c2295771Emq = this.a;
                if (c2295771Emq.f4851t) {
                    c2295771Emq.f4851t = false;
                    return false;
                }
                AbstractC1171110gTK abstractC1171110gTKLIZ = c2295771Emq.LIZ(e);
                if ((abstractC1171110gTKLIZ == null || !abstractC1171110gTKLIZ.LIZ()) && ((onTextContentClick = this.a.getOnTextContentClick()) == null || !onTextContentClick.invoke(e).booleanValue())) {
                    return false;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.getOnTextContentDoubleClick() == null) {
                    C2295771Emq c2295771Emq = this.a;
                    AbstractC1171110gTK abstractC1171110gTK = c2295771Emq.s;
                    if (abstractC1171110gTK == null) {
                        Function1<MotionEvent, Boolean> onTextContentClick = c2295771Emq.getOnTextContentClick();
                        if (onTextContentClick != null) {
                            onTextContentClick.invoke(e);
                        }
                        this.a.f4851t = true;
                    } else {
                        abstractC1171110gTK.LIZ();
                        this.a.f4851t = true;
                    }
                }
                this.a.invalidate();
                this.a.s = null;
                return super.onSingleTapUp(e);
            }
        });
    }
}
