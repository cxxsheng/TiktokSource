package X;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.BaseMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hVP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210840hVP extends BaseMovementMethod {
    public static ClickableSpan LIZIZ;
    public static final C1210840hVP LIZ = new C1210840hVP();
    public static final RunnableC1210850hVQ LIZJ = RunnableC1210850hVQ.a;

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (textView != null && spannable != null && motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 3) {
                        if (LIZIZ == null) {
                            return false;
                        }
                        return true;
                    }
                    LIZIZ = null;
                    return false;
                }
                if (LIZIZ != null) {
                    TimonTransmit.android_view_View_removeCallbacks(textView, LIZJ);
                    ClickableSpan clickableSpan = LIZIZ;
                    if (clickableSpan != null) {
                        clickableSpan.onClick(textView);
                    }
                    LIZIZ = null;
                    return true;
                }
            } else {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int totalPaddingLeft = x - textView.getTotalPaddingLeft();
                int totalPaddingTop = y - textView.getTotalPaddingTop();
                int scrollX = totalPaddingLeft + textView.getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
                Layout layout = textView.getLayout();
                if (layout == null) {
                    return super.onTouchEvent(textView, spannable, motionEvent);
                }
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
                Object[] spans = spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spans;
                if (clickableSpanArr.length != 0) {
                    if (LIZIZ == null) {
                        TimonTransmit.android_view_View_postDelayed(textView, LIZJ, 500L);
                        LIZIZ = clickableSpanArr[0];
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
