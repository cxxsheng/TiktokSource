package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21592019Vj extends View {
    public final PopupWindow a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final int[] j;
    public final Rect k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4515m;
    public InterfaceC21592419Vn n;
    public C19VI o;
    public View p;
    public TextView q;
    public C21592119Vk r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f4516t;

    public final int getColorValue() {
        return this.f4515m;
    }

    public final InterfaceC21592419Vn getEventCallback() {
        return this.n;
    }

    public final C19VI getParams() {
        return this.o;
    }

    private final C21592519Vo getMagnifier() {
        return (C21592519Vo) this.f4516t.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.s.getValue();
    }

    public final View getMaskView() {
        View view = this.p;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("maskView");
        return null;
    }

    public final C21592119Vk getSegment() {
        C21592119Vk c21592119Vk = this.r;
        if (c21592119Vk != null) {
            return c21592119Vk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("segment");
        return null;
    }

    public final TextView getTextView() {
        TextView textView = this.q;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textView");
        return null;
    }

    private final int getExtraX() {
        return (this.j[0] - ((int) this.e)) + getTextView().getPaddingLeft();
    }

    public final void setColorValue(int i) {
        this.f4515m = i;
    }

    public final void setEventCallback(InterfaceC21592419Vn interfaceC21592419Vn) {
        this.n = interfaceC21592419Vn;
    }

    public final void setParams(C19VI c19vi) {
        this.o = c19vi;
    }

    public final void setStart(boolean z) {
        this.l = z;
    }

    public final void setMaskView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.p = view;
    }

    public final void setSegment(C21592119Vk c21592119Vk) {
        Intrinsics.checkNotNullParameter(c21592119Vk, "<set-?>");
        this.r = c21592119Vk;
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.q = textView;
    }

    public final int LIZJ(boolean z) {
        int iRoundToInt;
        int paddingTop = this.j[1] + getTextView().getPaddingTop();
        if (z) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(getTextView().getLineSpacingExtra());
        }
        return paddingTop - iRoundToInt;
    }

    public final void LIZ(boolean z) {
        if (z != this.l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeDirection, cur ");
            sb.append(this.l);
            sb.append(", new: ");
            sb.append(z);
            LIZIZ(StringBuilderCache.release(sb));
            this.l = z;
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.l);
        sb.append("] ");
        sb.append(str);
        C19VL.LIZIZ("VisualSpeechCursor", StringBuilderCache.release(sb), false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.d;
        canvas.drawCircle(i + this.e, i, i, getPaint());
        if (this.l) {
            int i2 = this.d;
            float f = this.e;
            canvas.drawRect(i2 + f, 0.0f, f + (i2 * 2), i2, getPaint());
        } else {
            float f2 = this.e;
            int i3 = this.d;
            canvas.drawRect(f2, 0.0f, i3 + f2, i3, getPaint());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21592019Vj(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = 20;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.b = iRoundToInt;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = iRoundToInt2;
        this.d = iRoundToInt / 2;
        this.e = 20.0f;
        this.j = new int[2];
        this.k = new Rect();
        this.s = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 360));
        this.f4516t = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 359));
        int i = (int) 20.0f;
        int i2 = iRoundToInt + (i * 2);
        int i3 = iRoundToInt2 + (i / 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(i2, i3));
        PopupWindow popupWindow = new PopupWindow(this, i2, i3);
        this.a = popupWindow;
        popupWindow.setClippingEnabled(false);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r13) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21592019Vj.LIZLLL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0275  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21592019Vj.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
