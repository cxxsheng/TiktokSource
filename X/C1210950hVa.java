package X;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210950hVa extends LinkMovementMethod {
    public static C1210950hVa LIZIZ;
    public AbstractC815470Vs6 LIZ;

    public static AbstractC815470Vs6 LIZ(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int offsetForHorizontal;
        int x = (((int) motionEvent.getX()) - textView.getTotalPaddingLeft()) + textView.getScrollX();
        int y = (((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
        Layout layout = textView.getLayout();
        if (layout != null) {
            offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y), x);
        } else {
            offsetForHorizontal = 0;
        }
        AbstractC815470Vs6[] abstractC815470Vs6Arr = (AbstractC815470Vs6[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, AbstractC815470Vs6.class);
        if (abstractC815470Vs6Arr.length > 0) {
            AbstractC815470Vs6 abstractC815470Vs6 = abstractC815470Vs6Arr[0];
            if (offsetForHorizontal >= spannable.getSpanStart(abstractC815470Vs6) && offsetForHorizontal <= spannable.getSpanEnd(abstractC815470Vs6)) {
                return abstractC815470Vs6Arr[0];
            }
            return null;
        }
        return null;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            try {
                AbstractC815470Vs6 abstractC815470Vs6LIZ = LIZ(textView, spannable, motionEvent);
                this.LIZ = abstractC815470Vs6LIZ;
                if (abstractC815470Vs6LIZ != null) {
                    abstractC815470Vs6LIZ.a = true;
                    Selection.setSelection(spannable, spannable.getSpanStart(abstractC815470Vs6LIZ), spannable.getSpanEnd(this.LIZ));
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.LinkTouchMovementMethod", "otoe", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        } else if (motionEvent.getAction() == 2) {
            try {
                AbstractC815470Vs6 abstractC815470Vs6LIZ2 = LIZ(textView, spannable, motionEvent);
                AbstractC815470Vs6 abstractC815470Vs6 = this.LIZ;
                if (abstractC815470Vs6 != null && abstractC815470Vs6LIZ2 != abstractC815470Vs6) {
                    abstractC815470Vs6.a = false;
                    this.LIZ = null;
                    Selection.removeSelection(spannable);
                    return true;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cha2.LinkTouchMovementMethod", "otoe", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            }
        } else {
            AbstractC815470Vs6 abstractC815470Vs62 = this.LIZ;
            if (abstractC815470Vs62 != null) {
                abstractC815470Vs62.a = false;
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.LIZ = null;
            Selection.removeSelection(spannable);
            return true;
        }
        return true;
    }
}
