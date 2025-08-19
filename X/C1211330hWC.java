package X;

import android.text.Layout;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211330hWC extends ScrollingMovementMethod {
    public static final C1211330hWC LIZ = new C1211330hWC();

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (textView == null || spannable == null || motionEvent == null) {
            return false;
        }
        boolean zOnTouchEvent = super.onTouchEvent(textView, spannable, motionEvent);
        if (motionEvent.getAction() == 1 && !zOnTouchEvent) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            if (layout == null) {
                return zOnTouchEvent;
            }
            int lineForVertical = layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            float f = scrollX;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            Intrinsics.checkNotNull(clickableSpanArr);
            if (clickableSpanArr.length != 0) {
                int lineStart = layout.getLineStart(lineForVertical);
                int lineEnd = layout.getLineEnd(lineForVertical);
                TextPaint paint = textView.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                if (f <= paint.measureText(textView.getText().subSequence(lineStart, lineEnd).toString())) {
                    clickableSpanArr[0].onClick(textView);
                    return true;
                }
            }
        }
        return zOnTouchEvent;
    }
}
