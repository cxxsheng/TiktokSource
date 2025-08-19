package X;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractViewOnClickListenerC1594540rUH implements View.OnClickListener {
    public abstract boolean LIZ(View view, InterfaceC1586960rI3 interfaceC1586960rI3, ClickableSpan clickableSpan);

    public abstract void LIZIZ(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        View view3;
        Integer numValueOf;
        View view4;
        Integer numValueOf2;
        ViewEventTracker.onViewClick(view);
        if (view == null) {
            return;
        }
        boolean z = view instanceof TextView;
        if (!z) {
            view2 = null;
        } else {
            view2 = view;
        }
        TextView textView = (TextView) view2;
        if (!z) {
            view3 = null;
        } else {
            view3 = view;
        }
        TextView textView2 = (TextView) view3;
        if (textView2 != null) {
            numValueOf = Integer.valueOf(textView2.getSelectionStart());
        } else {
            numValueOf = null;
        }
        if (!z) {
            view4 = null;
        } else {
            view4 = view;
        }
        TextView textView3 = (TextView) view4;
        if (textView3 != null) {
            numValueOf2 = Integer.valueOf(textView3.getSelectionEnd());
        } else {
            numValueOf2 = null;
        }
        if (textView != null && numValueOf != null && numValueOf2 != null && numValueOf.intValue() != -1 && numValueOf2.intValue() != -1) {
            CharSequence text = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "textView.text");
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (!(text instanceof Spanned)) {
                text = null;
            }
            Spanned spanned = (Spanned) text;
            if (spanned != null) {
                C1595930rWW[] spans = (C1595930rWW[]) spanned.getSpans(iIntValue, iIntValue2, C1595930rWW.class);
                Intrinsics.checkNotNullExpressionValue(spans, "spans");
                if (spans.length != 0) {
                    C1595930rWW c1595930rWW = spans[0];
                    Pair pair = new Pair(c1595930rWW, c1595930rWW.a);
                    InterfaceC1586960rI3 interfaceC1586960rI3 = (InterfaceC1586960rI3) pair.getSecond();
                    ClickableSpan clickableSpan = (ClickableSpan) pair.getFirst();
                    numValueOf.intValue();
                    numValueOf2.intValue();
                    if (LIZ(view, interfaceC1586960rI3, clickableSpan)) {
                        return;
                    }
                }
            }
            LIZIZ(view);
            return;
        }
        LIZIZ(view);
    }
}
