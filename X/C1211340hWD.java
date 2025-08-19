package X;

import android.text.Layout;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0hWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211340hWD extends ScrollingMovementMethod {
    public static C1211340hWD LIZIZ;
    public static final Object LIZJ = new NoCopySpan.Concrete();
    public final int LIZ = 0;

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean canSelectArbitrarily() {
        return true;
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final void onTakeFocus(TextView textView, Spannable spannable, int i) {
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    public final boolean down(TextView textView, Spannable spannable) {
        if (LIZ(textView, spannable, 3)) {
            return true;
        }
        return super.down(textView, spannable);
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final void initialize(TextView textView, Spannable spannable) {
        Selection.removeSelection(spannable);
        spannable.removeSpan(LIZJ);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    public final boolean left(TextView textView, Spannable spannable) {
        if (LIZ(textView, spannable, 2)) {
            return true;
        }
        return super.left(textView, spannable);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    public final boolean right(TextView textView, Spannable spannable) {
        if (LIZ(textView, spannable, 3)) {
            return true;
        }
        return super.right(textView, spannable);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    public final boolean up(TextView textView, Spannable spannable) {
        if (LIZ(textView, spannable, 2)) {
            return true;
        }
        return super.up(textView, spannable);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            int lineForVertical = layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            if (lineForVertical == 0 && scrollX < this.LIZ) {
                return false;
            }
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                if (action == 1) {
                    clickableSpanArr[0].onClick(textView);
                }
                return true;
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }

    public static boolean LIZ(TextView textView, Spannable spannable, int i) {
        Layout layout = textView.getLayout();
        int totalPaddingTop = textView.getTotalPaddingTop() + textView.getTotalPaddingBottom();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
        int height = (textView.getHeight() + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) - totalPaddingTop;
        int lineForVertical = layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        int lineForVertical2 = layout.getLineForVertical(height);
        int lineStart = layout.getLineStart(lineForVertical);
        int lineEnd = layout.getLineEnd(lineForVertical2);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(lineStart, lineEnd, ClickableSpan.class);
        int selectionStart = Selection.getSelectionStart(spannable);
        int selectionEnd = Selection.getSelectionEnd(spannable);
        int iMin = Math.min(selectionStart, selectionEnd);
        int iMax = Math.max(selectionStart, selectionEnd);
        if (iMin < 0 && spannable.getSpanStart(LIZJ) >= 0) {
            iMin = spannable.length();
            iMax = iMin;
        }
        if (iMin > lineEnd) {
            iMax = UserPublishActiveness.INVALID_VALUE;
            iMin = UserPublishActiveness.INVALID_VALUE;
        }
        int spanStart = -1;
        if (iMax < lineStart) {
            iMax = -1;
            iMin = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    int spanEnd = UserPublishActiveness.INVALID_VALUE;
                    int i2 = UserPublishActiveness.INVALID_VALUE;
                    for (int i3 = 0; i3 < clickableSpanArr.length; i3++) {
                        int spanStart2 = spannable.getSpanStart(clickableSpanArr[i3]);
                        if ((spanStart2 > iMin || iMin == iMax) && spanStart2 < i2) {
                            spanEnd = spannable.getSpanEnd(clickableSpanArr[i3]);
                            i2 = spanStart2;
                        }
                    }
                    if (spanEnd < Integer.MAX_VALUE) {
                        Selection.setSelection(spannable, i2, spanEnd);
                        return true;
                    }
                }
            } else {
                int i4 = -1;
                for (int i5 = 0; i5 < clickableSpanArr.length; i5++) {
                    int spanEnd2 = spannable.getSpanEnd(clickableSpanArr[i5]);
                    if ((spanEnd2 < iMax || iMin == iMax) && spanEnd2 > i4) {
                        spanStart = spannable.getSpanStart(clickableSpanArr[i5]);
                        i4 = spanEnd2;
                    }
                }
                if (spanStart >= 0) {
                    Selection.setSelection(spannable, i4, spanStart);
                    return true;
                }
            }
        } else {
            if (iMin == iMax) {
                return false;
            }
            ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannable.getSpans(iMin, iMax, ClickableSpan.class);
            if (clickableSpanArr2.length != 1) {
                return false;
            }
            clickableSpanArr2[0].onClick(textView);
        }
        return false;
    }

    @Override // android.text.method.BaseMovementMethod
    public final boolean handleMovementKey(TextView textView, Spannable spannable, int i, int i2, KeyEvent keyEvent) {
        if ((i != 23 && i != 66) || !KeyEvent.metaStateHasNoModifiers(i2) || keyEvent.getAction() != 0 || keyEvent.getRepeatCount() != 0 || !LIZ(textView, spannable, 1)) {
            return super.handleMovementKey(textView, spannable, i, i2, keyEvent);
        }
        return true;
    }
}
