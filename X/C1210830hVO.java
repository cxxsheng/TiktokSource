package X;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.BaseMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;

/* renamed from: X.0hVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210830hVO extends BaseMovementMethod {
    public static C1210830hVO LIZ;

    public static C1210830hVO LIZ() {
        if (LIZ == null) {
            synchronized (C1210800hVL.class) {
                if (LIZ == null) {
                    LIZ = new C1210830hVO();
                }
            }
        }
        return LIZ;
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            if (layout == null) {
                return true;
            }
            int lineForVertical = layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            float f = scrollX;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && f <= layout.getLineWidth(lineForVertical)) {
                clickableSpanArr[0].onClick(textView);
            }
        }
        return true;
    }
}
