package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS148S0110000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0zMZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897280zMZ extends View {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final RectF j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3855m;
    public final Lazy n;
    public final Lazy o;
    public final List<String> p;
    public int q;
    public Function1<? super Integer, Unit> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f3856t;
    public boolean u;

    private final C1897270zMY getAccessibilityNodeProvider() {
        return (C1897270zMY) this.k.getValue();
    }

    private final Paint getBackgroundPaint() {
        return (Paint) this.l.getValue();
    }

    private final Paint getSelectedTextPaint() {
        return (Paint) this.o.getValue();
    }

    private final Paint getSelectionPaint() {
        return (Paint) this.f3855m.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.n.getValue();
    }

    public final void setWidthChangeListener(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f3856t = block;
    }

    public final void LIZ(Function1<? super Paint, Unit> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.invoke(getTextPaint());
    }

    public final void LIZJ(Function1<? super Paint, Unit> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.invoke(getSelectedTextPaint());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setVisibleToUser(false);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        }
    }

    private final void setSelectedIndex(int i) {
        if (this.q != i) {
            this.q = i;
            Function1<? super Integer, Unit> function1 = this.r;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }
    }

    public final void LIZIZ(Function1<? super Paint, Unit> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.invoke(getTextPaint());
        params.invoke(getSelectedTextPaint());
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (motionEvent != null && getAccessibilityNodeProvider().dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        if (configuration != null && (i = configuration.screenWidthDp) > 0) {
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), i);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0zMa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (Math.abs(iDip2Px - this.s) > 100) {
                        C1897280zMZ c1897280zMZ = this;
                        c1897280zMZ.s = iDip2Px;
                        Function0<Unit> function0 = c1897280zMZ.f3856t;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }
            });
        }
    }

    public final void setSelectIndex(int i) {
        if (i >= 0 && i < this.p.size()) {
            setSelectedIndex(i);
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelSpeedSelectorView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelSpeedSelectorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            float measuredWidth = getMeasuredWidth();
            float x = motionEvent.getX();
            if (0.0f <= x && x <= measuredWidth) {
                float measuredHeight = getMeasuredHeight();
                float y = motionEvent.getY();
                if (0.0f <= y && y <= measuredHeight) {
                    setSelectIndex((int) ((motionEvent.getX() - this.h) / ((getWidth() - (this.h * 2)) / ((ArrayList) this.p).size())));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Paint textPaint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float f = this.e;
        Paint backgroundPaint = getBackgroundPaint();
        RectF rectF = this.j;
        rectF.left = 0.0f;
        rectF.top = this.i + 0.0f;
        rectF.right = width;
        rectF.bottom = getHeight() - this.i;
        canvas.drawRoundRect(rectF, f, f, backgroundPaint);
        int size = ((ArrayList) this.p).size();
        int i = this.q;
        int i2 = 0;
        if (i >= 0 && i < size) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float width2 = (getWidth() - (this.h * 2)) / ((ArrayList) this.p).size();
            float f2 = this.h;
            float f3 = (this.q * width2) + f2;
            float height = (getHeight() - this.h) - this.i;
            float f4 = this.f;
            Paint selectionPaint = getSelectionPaint();
            RectF rectF2 = this.j;
            rectF2.left = f3;
            rectF2.top = f2 + this.i;
            rectF2.right = width2 + f3;
            rectF2.bottom = height;
            canvas.drawRoundRect(rectF2, f4, f4, selectionPaint);
        }
        Paint.FontMetrics fontMetrics = getTextPaint().getFontMetrics();
        float f5 = fontMetrics.bottom;
        float f6 = 2;
        float height2 = (getHeight() / 2) + (((f5 - fontMetrics.top) / f6) - f5);
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            float width3 = (getWidth() - (this.h * f6)) / ((ArrayList) this.p).size();
            float f7 = (i2 * width3) + this.h + (width3 / f6);
            if (i2 == this.q) {
                textPaint = getSelectedTextPaint();
            } else {
                textPaint = getTextPaint();
            }
            canvas.drawText(str, f7, height2, textPaint);
            i2 = i3;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        getAccessibilityNodeProvider().onFocusChanged(z, i, rect);
    }

    public final void LIZLLL(List<String> items, int i, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!items.isEmpty()) {
            ((ArrayList) this.p).clear();
            ((ArrayList) this.p).addAll(items);
            setSelectedIndex(i);
            this.r = function1;
            if (!this.u) {
                this.u = true;
                if (getImportantForAccessibility() == 0) {
                    setImportantForAccessibility(1);
                }
                ViewCompat.setAccessibilityDelegate(this, getAccessibilityNodeProvider());
            }
            invalidate();
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897280zMZ(Context context, Float f, boolean z) {
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        float fApplyDimension;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        this.a = i;
        this.b = z ? 0 : -1;
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        }
        this.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060279);
        float f2 = 4;
        this.e = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.f = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        if (f != null) {
            fApplyDimension = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * f.floatValue();
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        this.g = fApplyDimension;
        this.h = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.i = iRoundToInt;
        this.j = new RectF();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 334));
        setPadding(0, iRoundToInt, 0, iRoundToInt);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 335));
        this.f3855m = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 336));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 337));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS148S0110000_37(this, z, 3));
        this.p = new ArrayList();
        this.s = UIUtils.getScreenWidth(getContext());
    }
}
