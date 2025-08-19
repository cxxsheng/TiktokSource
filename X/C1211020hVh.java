package X;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211020hVh extends LinkMovementMethod {
    public int LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public long LJ;
    public final int LIZ = ViewConfiguration.getLongPressTimeout();
    public InterfaceC1211030hVi[] LJFF = new InterfaceC1211030hVi[0];

    @Override // android.text.method.LinkMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final void initialize(TextView textView, Spannable spannable) {
        super.initialize(textView, spannable);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(textView.getContext());
        Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(widget.context)");
        this.LIZIZ = viewConfiguration.getScaledTouchSlop();
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 3) {
            float x = (motionEvent.getX() - textView.getTotalPaddingLeft()) + textView.getScrollX();
            float y = (motionEvent.getY() - textView.getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) y), x);
            ClickableSpan[] links = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            int i = 0;
            if (motionEvent.getActionMasked() == 0) {
                this.LIZJ = motionEvent.getX();
                this.LIZLLL = motionEvent.getY();
                this.LJ = System.currentTimeMillis();
                Object[] spans = spannable.getSpans(offsetForHorizontal, offsetForHorizontal, InterfaceC1211030hVi.class);
                Intrinsics.checkExpressionValueIsNotNull(spans, "buffer.getSpans(off, off…lerTouchSpan::class.java)");
                InterfaceC1211030hVi[] interfaceC1211030hViArr = (InterfaceC1211030hVi[]) spans;
                this.LJFF = interfaceC1211030hViArr;
                for (InterfaceC1211030hVi interfaceC1211030hVi : interfaceC1211030hViArr) {
                    interfaceC1211030hVi.LIZ(textView);
                }
                Intrinsics.checkExpressionValueIsNotNull(links, "links");
                if (links.length != 0) {
                    Selection.setSelection(spannable, spannable.getSpanStart(ArraysKt___ArraysKt.first(links)), spannable.getSpanEnd(ArraysKt___ArraysKt.first(links)));
                }
            } else {
                if (motionEvent.getActionMasked() == 1) {
                    for (InterfaceC1211030hVi interfaceC1211030hVi2 : this.LJFF) {
                        interfaceC1211030hVi2.LIZIZ(textView);
                    }
                    if (Math.abs(motionEvent.getX() - this.LIZJ) < this.LIZIZ && Math.abs(motionEvent.getY() - this.LIZLLL) < this.LIZIZ && System.currentTimeMillis() - this.LJ < this.LIZ) {
                        Intrinsics.checkExpressionValueIsNotNull(links, "links");
                        if (links.length != 0) {
                            float primaryHorizontal = layout.getPrimaryHorizontal(offsetForHorizontal);
                            int length = links.length;
                            while (i < length) {
                                ClickableSpan clickableSpan = links[i];
                                if (primaryHorizontal < x) {
                                    if (spannable.getSpanEnd(clickableSpan) > offsetForHorizontal) {
                                        clickableSpan.onClick(textView);
                                        return true;
                                    }
                                } else if (spannable.getSpanStart(clickableSpan) < offsetForHorizontal) {
                                    clickableSpan.onClick(textView);
                                    return true;
                                }
                                i++;
                            }
                        }
                    }
                    Selection.removeSelection(spannable);
                    return Touch.onTouchEvent(textView, spannable, motionEvent);
                }
                InterfaceC1211030hVi[] interfaceC1211030hViArr2 = this.LJFF;
                int length2 = interfaceC1211030hViArr2.length;
                while (i < length2) {
                    interfaceC1211030hViArr2[i].LIZJ(textView);
                    i++;
                }
            }
        }
        return Touch.onTouchEvent(textView, spannable, motionEvent);
    }
}
