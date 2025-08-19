package X;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210870hVS extends LinkMovementMethod {
    public ClickableSpan LIZ;

    public static ClickableSpan LIZ(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - textView.getTotalPaddingLeft();
        int totalPaddingTop = y - textView.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + textView.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
        Layout layout = textView.getLayout();
        if (layout == null) {
            return null;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        Intrinsics.checkNotNull(clickableSpanArr);
        if (clickableSpanArr.length == 0) {
            return null;
        }
        return clickableSpanArr[0];
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent event) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            ClickableSpan clickableSpanLIZ = LIZ(textView, spannable, event);
            this.LIZ = clickableSpanLIZ;
            if (clickableSpanLIZ != null) {
                Selection.setSelection(spannable, spannable.getSpanStart(clickableSpanLIZ), spannable.getSpanEnd(this.LIZ));
            }
        } else if (event.getAction() == 2) {
            ClickableSpan clickableSpanLIZ2 = LIZ(textView, spannable, event);
            ClickableSpan clickableSpan = this.LIZ;
            if (clickableSpan != null && !Intrinsics.areEqual(clickableSpanLIZ2, clickableSpan)) {
                this.LIZ = null;
                Selection.removeSelection(spannable);
            }
        } else {
            if (this.LIZ != null) {
                super.onTouchEvent(textView, spannable, event);
            }
            this.LIZ = null;
            Selection.removeSelection(spannable);
        }
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }
}
