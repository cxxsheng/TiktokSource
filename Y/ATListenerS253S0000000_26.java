package Y;

import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ATListenerS253S0000000_26 implements View.OnTouchListener {
    public final int $t;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS253S0000000_26(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$0(ATListenerS253S0000000_26 aTListenerS253S0000000_26, View view, MotionEvent motionEvent) {
        TextView textView;
        Integer numValueOf;
        if (view instanceof TextView) {
            textView = (TextView) view;
        } else {
            textView = null;
        }
        if (textView == null) {
            return false;
        }
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if ((text instanceof Spanned) && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 1) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - (textView.getTotalPaddingLeft() + textView.getScrollX());
            int totalPaddingTop = y - (textView.getTotalPaddingTop() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView));
            Layout layout = textView.getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(totalPaddingTop), totalPaddingLeft);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            Intrinsics.checkNotNull(clickableSpanArr);
            if (clickableSpanArr.length != 0) {
                clickableSpanArr[0].onClick(textView);
            }
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS253S0000000_26 aTListenerS253S0000000_26, View view, MotionEvent motionEvent) {
        TextView textView;
        Spanned spanned;
        Layout layout;
        ClickableSpan clickableSpan;
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return true;
        }
        if (!(view instanceof TextView) || (textView = (TextView) view) == null) {
            return false;
        }
        CharSequence text = textView.getText();
        if (!(text instanceof Spanned) || (spanned = (Spanned) text) == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView)), (x - textView.getTotalPaddingLeft()) + textView.getScrollX());
        Object[] spans = spanned.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (spans != null && (clickableSpan = (ClickableSpan) ArraysKt___ArraysKt.firstOrNull(spans)) != null) {
            clickableSpan.onClick(textView);
        }
        return true;
    }
}
