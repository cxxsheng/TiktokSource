package com.bytedance.android.live.recharge.platform.core.keyboard;

import X.C0XNL;
import X.C1621630sBy;
import X.C633220Olp;
import X.InterfaceC838910Woo;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class LiveRechargeKeyBoardView extends KeyboardView implements KeyboardView.OnKeyboardActionListener {
    public static final int j = C1621630sBy.LIZJ(18.0f);
    public static final int k = C1621630sBy.LIZJ(15.0f);
    public static final int l = C1621630sBy.LIZJ(20.0f);

    /* renamed from: m, reason: collision with root package name */
    public static final int f6060m = C1621630sBy.LIZJ(15.0f);
    public static final int n = C1621630sBy.LIZJ(6.0f);
    public static final int o = C1621630sBy.LIZJ(10.0f);
    public static final int p = -1;
    public static final int q = C1621630sBy.LJ(R.color.__res_0x7f0621ee);
    public Paint a;
    public Rect b;
    public int c;
    public final Typeface d;
    public final Typeface e;
    public String f;
    public boolean g;
    public InterfaceC838910Woo h;
    public boolean i;

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void onRelease(int i) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void onText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void swipeDown() {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void swipeLeft() {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void swipeRight() {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void swipeUp() {
    }

    public final void setInputStatus(boolean z) {
        this.g = z;
    }

    public final void setShowFastPayment(boolean z) {
        this.i = z;
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void onPress(int i) {
        InterfaceC838910Woo interfaceC838910Woo = this.h;
        if (interfaceC838910Woo != null) {
            interfaceC838910Woo.LIZ();
        }
    }

    public final void setKeyboardListener(InterfaceC838910Woo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void setDoneLabel(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.f = label;
        invalidate();
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.pla.co.ke.LiveRechargeKeyBoardView", "com_bytedance_android_live_recharge_platform_core_keyboard_LiveRechargeKeyBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        for (Keyboard.Key key : getKeyboard().getKeys()) {
            int i = key.codes[0];
            if (i == -5) {
                Intrinsics.checkNotNull(key);
                LIZIZ(canvas, key);
                Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866b0);
                int intrinsicHeight = f6060m;
                int intrinsicWidth = l;
                if (drawableLJIIJJI != null) {
                    Rect rect = this.b;
                    if (rect == null || rect.isEmpty()) {
                        if (intrinsicWidth <= 0) {
                            intrinsicWidth = drawableLJIIJJI.getIntrinsicWidth();
                        }
                        if (intrinsicHeight <= 0) {
                            intrinsicHeight = drawableLJIIJJI.getIntrinsicHeight();
                        }
                        int i2 = key.width;
                        if (intrinsicWidth > i2) {
                            intrinsicHeight = (int) (((i2 * 1.0f) / intrinsicWidth) * intrinsicHeight);
                            intrinsicWidth = i2;
                        } else {
                            int i3 = key.height;
                            if (intrinsicHeight > i3) {
                                intrinsicWidth = (int) (((i3 * 1.0f) / intrinsicHeight) * intrinsicWidth);
                                intrinsicHeight = i3;
                            }
                        }
                        int i4 = (key.x + (i2 / 2)) - (intrinsicWidth / 2);
                        int i5 = (key.y + (key.height / 2)) - (intrinsicHeight / 2);
                        this.b = new Rect(i4, i5, intrinsicWidth + i4, intrinsicHeight + i5);
                    }
                    Rect rect2 = this.b;
                    if (rect2 != null && !rect2.isEmpty()) {
                        Rect rect3 = this.b;
                        if (rect3 != null) {
                            drawableLJIIJJI.setBounds(rect3);
                        }
                        drawableLJIIJJI.draw(canvas);
                    }
                }
            } else if (i == -4) {
                if (!StringsKt__StringsKt.isBlank(this.f)) {
                    key.label = this.f;
                }
                Intrinsics.checkNotNull(key);
                boolean z = this.g;
                Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08616b);
                int i6 = key.x;
                int i7 = key.y;
                drawableLJIIJJI2.setBounds(i6, i7, key.width + i6, key.height + i7);
                drawableLJIIJJI2.draw(canvas);
                Drawable drawableLJIIJJI3 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086169);
                if (z) {
                    drawableLJIIJJI3 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08616a);
                }
                int i8 = key.x;
                int i9 = key.y;
                drawableLJIIJJI3.setBounds(i8, i9, key.width + i8, key.height + i9);
                drawableLJIIJJI3.setState(key.getCurrentDrawableState());
                drawableLJIIJJI3.draw(canvas);
                LIZ(key, canvas, k, p);
            } else {
                Intrinsics.checkNotNull(key);
                LIZIZ(canvas, key);
                LIZ(key, canvas, j, q);
            }
        }
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public final void onKey(int i, int[] keyCodes) {
        Intrinsics.checkNotNullParameter(keyCodes, "keyCodes");
        if (i != -5) {
            if (i != -4) {
                InterfaceC838910Woo interfaceC838910Woo = this.h;
                if (interfaceC838910Woo != null) {
                    interfaceC838910Woo.onInput(String.valueOf((char) i));
                    return;
                }
                return;
            }
            InterfaceC838910Woo interfaceC838910Woo2 = this.h;
            if (interfaceC838910Woo2 == null) {
                return;
            }
            interfaceC838910Woo2.onDone();
            return;
        }
        InterfaceC838910Woo interfaceC838910Woo3 = this.h;
        if (interfaceC838910Woo3 == null) {
            return;
        }
        interfaceC838910Woo3.onDelete();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRechargeKeyBoardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZJ = C1621630sBy.LIZJ(18.0f);
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f0621ee);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        this.d = typeface;
        this.e = Typeface.create(Typeface.SANS_SERIF, 0);
        this.f = "";
        setKeyboard(new Keyboard(context, R.xml.__res_0x7f1700bb));
        setEnabled(true);
        setFocusable(true);
        setPreviewEnabled(false);
        setOnKeyboardActionListener(this);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setTextAlign(Paint.Align.CENTER);
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setTextSize(iLIZJ);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setColor(iLJ);
        }
        Paint paint4 = this.a;
        if (paint4 != null) {
            paint4.setTypeface(typeface);
        }
        setDoneLabel(C633220Olp.LIZ());
    }

    public final void LIZIZ(Canvas canvas, Keyboard.Key key) {
        int i = key.codes[0];
        if (i == 51) {
            this.c = key.x + key.width;
        }
        int i2 = key.x + key.width;
        if (i == 48) {
            i2 = this.c;
        }
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08616b);
        int i3 = key.x;
        int i4 = key.y;
        drawableLJIIJJI.setBounds(i3, i4, i2, key.height + i4);
        drawableLJIIJJI.draw(canvas);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08616c);
        int i5 = key.x;
        int i6 = key.y;
        drawableLJIIJJI2.setBounds(i5, i6, i2, key.height + i6);
        drawableLJIIJJI2.setState(key.getCurrentDrawableState());
        drawableLJIIJJI2.draw(canvas);
    }

    public final void LIZ(Keyboard.Key key, Canvas canvas, int i, int i2) {
        Paint paint;
        int i3;
        double dAbs;
        if (!TextUtils.isEmpty(key.label) && (paint = this.a) != null) {
            float f = i;
            paint.setTextSize(f);
            paint.setColor(i2);
            paint.setTypeface(this.d);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f2 = fontMetrics.bottom - fontMetrics.top;
            int i4 = 0;
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key.label.toString(), new String[]{"\n"}, false, 0, 6, (Object) null);
            int i5 = 1;
            if (!listSplit$default.isEmpty()) {
                for (Object obj : listSplit$default) {
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    int i7 = key.width;
                    Paint paint2 = this.a;
                    if (paint2 != null) {
                        paint2.setTextSize(f);
                        while (paint2.measureText(str) > i7 - (n * 2)) {
                            paint2.setTextSize(paint2.getTextSize() - i5);
                        }
                    }
                    if (listSplit$default.size() % 2 == i5) {
                        canvas.drawText(str, key.x + (key.width / 2) + 0, (float) ((((key.y + (key.height / 2.0d)) + (f2 / 2)) - fontMetrics.bottom) + ((i4 - (listSplit$default.size() / 2)) * f2)), paint);
                    } else {
                        if (key.codes[0] == -4 && this.i && i4 > 0) {
                            paint.setTypeface(this.e);
                            paint.setTextSize(o);
                        }
                        if (i4 < listSplit$default.size() / 2) {
                            dAbs = ((key.y + (key.height / 2.0d)) - fontMetrics.bottom) - ((((listSplit$default.size() / 2) - i4) - 1) * f2);
                            i3 = 2;
                        } else {
                            i3 = 2;
                            dAbs = key.y + (key.height / 2.0d) + Math.abs(fontMetrics.top) + ((i4 - (listSplit$default.size() / 2)) * f2);
                        }
                        canvas.drawText(str, key.x + (key.width / i3) + 0, (float) dAbs, paint);
                    }
                    i4 = i6;
                    i5 = 1;
                }
            }
        }
    }
}
