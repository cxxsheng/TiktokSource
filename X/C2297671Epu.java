package X;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;

/* renamed from: X.1Epu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297671Epu implements MovementMethod {
    public final MovementMethod LIZ;

    @Override // android.text.method.MovementMethod
    public final boolean canSelectArbitrarily() {
        return this.LIZ.canSelectArbitrarily();
    }

    public C2297671Epu(C1211020hVh c1211020hVh) {
        this.LIZ = c1211020hVh;
    }

    @Override // android.text.method.MovementMethod
    public final void initialize(TextView textView, Spannable spannable) {
        this.LIZ.initialize(textView, spannable);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onGenericMotionEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.LIZ.onGenericMotionEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onKeyOther(TextView textView, Spannable spannable, KeyEvent keyEvent) {
        return this.LIZ.onKeyOther(textView, spannable, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public final void onTakeFocus(TextView textView, Spannable spannable, int i) {
        this.LIZ.onTakeFocus(textView, spannable, i);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onTrackballEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.LIZ.onTrackballEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        ClickableSpan[] clickableSpanArr;
        if (!this.LIZ.onTouchEvent(textView, spannable, motionEvent)) {
            if (motionEvent.getAction() == 1) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int totalPaddingLeft = x - textView.getTotalPaddingLeft();
                int totalPaddingTop = y - textView.getTotalPaddingTop();
                int scrollX = totalPaddingLeft + textView.getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
                Layout layout = textView.getLayout();
                int lineForVertical = layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
                AbstractC2297431EpW[] abstractC2297431EpWArr = (AbstractC2297431EpW[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, AbstractC2297431EpW.class);
                if (abstractC2297431EpWArr.length != 0 && (clickableSpanArr = (ClickableSpan[]) abstractC2297431EpWArr[0].LIZ(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - layout.getLineTop(lineForVertical), ClickableSpan.class)) != null && clickableSpanArr.length > 0) {
                    clickableSpanArr[0].onClick(textView);
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // android.text.method.MovementMethod
    public final boolean onKeyDown(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.LIZ.onKeyDown(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onKeyUp(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.LIZ.onKeyUp(textView, spannable, i, keyEvent);
    }
}
