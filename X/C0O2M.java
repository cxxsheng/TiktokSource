package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0O2M, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0O2M extends AppCompatTextView {
    public final AttributeSet a;
    public int b;
    public Scroller c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f1900m;
    public int n;
    public boolean o;
    public boolean p;
    public Function0<Unit> q;
    public Boolean r;
    public final List<C0O2R> s;

    public final AttributeSet getAttrs() {
        return this.a;
    }

    public final boolean getCanScrollable() {
        return this.d;
    }

    public final int getCurrentLoop() {
        return this.n;
    }

    public final boolean getHasAdjusted() {
        return this.o;
    }

    public final boolean getMFirst() {
        return this.k;
    }

    public final int getMScrollVelocity() {
        return this.e;
    }

    public final Scroller getMScroller() {
        return this.c;
    }

    public final int getMaxLoopCount() {
        return this.f;
    }

    public final boolean getNeedAdaptWidth() {
        return this.j;
    }

    public final Function0<Unit> getOnScrollEndAction() {
        return this.q;
    }

    public final int getScrollFirstDelay() {
        return this.h;
    }

    public final int getScrollMode() {
        return this.f1900m;
    }

    public final boolean getScrollOnVisible() {
        return this.l;
    }

    public final int getScrollStartDelay() {
        return this.g;
    }

    public final int getScrollTimeInterval() {
        return this.i;
    }

    public final int LJIJJ() {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String string = getText().toString();
        paint.getTextBounds(string, 0, string.length(), rect);
        paint.measureText(string);
        return (int) paint.measureText(string);
    }

    public final void LJIJJLI() {
        final Integer numValueOf;
        int i;
        if (this.n >= this.f) {
            this.p = true;
            Function0<Unit> function0 = this.q;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        setHorizontallyScrolling(true);
        Scroller scroller = this.c;
        if (scroller != null) {
            setScroller(scroller);
        }
        final int iLJIJJ = LJIJJ() - getMeasuredWidth();
        if (iLJIJJ <= 0) {
            this.p = true;
            Function0<Unit> function02 = this.q;
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        final int i2 = (iLJIJJ * 100) / this.e;
        if (this.k) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DeepFeedMarqueeTextView_resumeScroll");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0O2Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Scroller mScroller = this.a.getMScroller();
                    if (mScroller != null) {
                        mScroller.startScroll(0, 0, iLJIJJ, 0, i2);
                    }
                    this.a.invalidate();
                }
            }, this.g);
            return;
        }
        Scroller scroller2 = this.c;
        if (scroller2 == null || (numValueOf = Integer.valueOf(scroller2.getCurrX())) == null) {
            return;
        }
        numValueOf.intValue();
        if (numValueOf.intValue() == iLJIJJ) {
            this.n++;
        }
        if (numValueOf.intValue() == 0) {
            i = this.i;
        } else {
            i = this.h;
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0O2P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                Scroller mScroller = this.a.getMScroller();
                if (mScroller != null) {
                    int iIntValue = numValueOf.intValue();
                    Integer num = numValueOf;
                    if (num != null && num.intValue() == 0) {
                        i3 = iLJIJJ;
                    } else {
                        i3 = -iLJIJJ;
                    }
                    mScroller.startScroll(iIntValue, 0, i3, 0, i2);
                }
                this.a.invalidate();
            }
        }, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void computeScroll() {
        Scroller scroller;
        Scroller scroller2;
        super.computeScroll();
        if (this.p || (scroller = this.c) == null || !this.d) {
            return;
        }
        int currX = scroller.getCurrX();
        if (currX != this.b) {
            Iterator it = ((ArrayList) this.s).iterator();
            while (it.hasNext()) {
                C0O2R c0o2r = (C0O2R) it.next();
                c0o2r.LIZIZ();
                Float fValueOf = Float.valueOf(LJIJJ() - getMeasuredWidth());
                if (fValueOf.floatValue() > 0.0f) {
                    fValueOf.floatValue();
                    c0o2r.LIZ();
                }
            }
        }
        this.b = currX;
        Scroller scroller3 = this.c;
        if (scroller3 != null && scroller3.isFinished()) {
            if (this.f1900m == 101 && (scroller2 = this.c) != null && scroller2.getCurrX() == 0) {
                Scroller scroller4 = this.c;
                if (scroller4 != null) {
                    scroller4.startScroll(0, 0, 0, 0, 0);
                    return;
                }
                return;
            }
            Boolean bool = this.r;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                return;
            }
            this.k = false;
            LJIJJLI();
            this.r = bool2;
            return;
        }
        this.r = Boolean.FALSE;
    }

    public final void setCanScrollable(boolean z) {
        this.d = z;
    }

    public final void setCurrentLoop(int i) {
        this.n = i;
    }

    public final void setHasAdjusted(boolean z) {
        this.o = z;
    }

    public final void setMFirst(boolean z) {
        this.k = z;
    }

    public final void setMScrollVelocity(int i) {
        this.e = i;
    }

    public final void setMScroller(Scroller scroller) {
        this.c = scroller;
    }

    public final void setMaxLoopCount(int i) {
        this.f = i;
    }

    public final void setNeedAdaptWidth(boolean z) {
        this.j = z;
    }

    public final void setOnScrollEndAction(Function0<Unit> function0) {
        this.q = function0;
    }

    public final void setScrollEnd(boolean z) {
        this.p = z;
    }

    public final void setScrollFirstDelay(int i) {
        this.h = i;
    }

    public final void setScrollMode(int i) {
        this.f1900m = i;
    }

    public final void setScrollOnVisible(boolean z) {
        this.l = z;
    }

    public final void setScrollStartDelay(int i) {
        this.g = i;
    }

    public final void setScrollTimeInterval(int i) {
        this.i = i;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.com.DeepFeedMarqueeTextView", "com_bytedance_android_shopping_deepfeed_weights_common_DeepFeedMarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0O2M(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 0 && this.l && this.d) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0O2N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CharSequence text;
                    C0O2M c0o2m = this.a;
                    if (!c0o2m.o && c0o2m.j && (text = c0o2m.getText()) != null && !StringsKt__StringsKt.isBlank(text) && c0o2m.getVisibility() != 8 && c0o2m.getMeasuredWidth() > 0) {
                        TextPaint paint = c0o2m.getPaint();
                        String string = c0o2m.getText().toString();
                        int length = string.length();
                        while (true) {
                            if (-1 >= length) {
                                break;
                            }
                            float fMeasureText = paint.measureText(string, 0, length);
                            if (fMeasureText <= c0o2m.getMeasuredWidth()) {
                                c0o2m.setMaxWidth((int) fMeasureText);
                                c0o2m.o = true;
                                c0o2m.requestLayout();
                                break;
                            }
                            length--;
                        }
                        c0o2m.o = false;
                    }
                    final C0O2M c0o2m2 = this.a;
                    TimonTransmit.android_view_View_post(c0o2m2, new Runnable() { // from class: X.0O2O
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0O2M c0o2m3 = c0o2m2;
                            if (c0o2m3.getMeasuredWidth() > 0 && c0o2m3.getMeasuredWidth() < c0o2m3.LJIJJ()) {
                                c0o2m2.setCanScrollable(true);
                                C0O2M c0o2m4 = c0o2m2;
                                c0o2m4.k = true;
                                Scroller scroller = c0o2m4.c;
                                if (scroller != null) {
                                    scroller.startScroll(0, 0, 0, 0, 0);
                                }
                                c0o2m4.LJIJJLI();
                                return;
                            }
                            C0O2M c0o2m5 = c0o2m2;
                            c0o2m5.p = true;
                            Function0<Unit> function0 = c0o2m5.q;
                            if (function0 == null) {
                                return;
                            }
                            function0.invoke();
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O2M(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = attributeSet;
        this.d = true;
        this.f = UserPublishActiveness.INVALID_VALUE;
        this.k = true;
        this.l = true;
        this.s = new ArrayList();
        this.c = new Scroller(context, new LinearInterpolator());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040563, R.attr.__res_0x7f040564, R.attr.__res_0x7f040565, R.attr.__res_0x7f040566, R.attr.__res_0x7f04056a, R.attr.__res_0x7f04056b, R.attr.__res_0x7f04056c, R.attr.__res_0x7f04056e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.e = typedArrayObtainStyledAttributes.getInt(7, 7);
        this.f1900m = typedArrayObtainStyledAttributes.getInt(4, 100);
        this.g = typedArrayObtainStyledAttributes.getInt(5, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        this.h = typedArrayObtainStyledAttributes.getInt(2, 1000);
        this.i = typedArrayObtainStyledAttributes.getInt(6, 1000);
        if (typedArrayObtainStyledAttributes.getInt(0, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.d = typedArrayObtainStyledAttributes.getInt(1, 102) == 102;
        this.f = typedArrayObtainStyledAttributes.getInt(3, UserPublishActiveness.INVALID_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        setSingleLine();
        setEllipsize(null);
    }
}
