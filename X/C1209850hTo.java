package X;

import android.graphics.Paint;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209850hTo {
    @JvmStatic
    public static final <T extends CharacterStyle> boolean LIZIZ(TextView widget, Class<T> spanType) {
        Spannable spannable;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(spanType, "spanType");
        CharSequence text = widget.getText();
        if (text instanceof Spannable) {
            spannable = (Spannable) text;
        } else {
            spannable = null;
        }
        boolean z = false;
        if (spannable == null) {
            return false;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(0, spannable.length(), spanType);
        Intrinsics.checkNotNull(characterStyleArr);
        if (characterStyleArr.length == 0) {
            z = true;
        }
        return !z;
    }

    @JvmStatic
    public static final CharacterStyle LIZ(MotionEvent event, TextView widget, Class tClass) {
        Spannable spannable;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        CharSequence text = widget.getText();
        if (!(text instanceof Spannable) || (spannable = (Spannable) text) == null) {
            return null;
        }
        int x = (((int) event.getX()) - widget.getTotalPaddingLeft()) + widget.getScrollX();
        int y = (((int) event.getY()) - widget.getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(widget);
        Layout layout = widget.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y), x);
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, tClass);
        Intrinsics.checkNotNull(characterStyleArr);
        if (characterStyleArr.length == 0) {
            return null;
        }
        CharacterStyle characterStyle = characterStyleArr[0];
        Intrinsics.checkNotNullExpressionValue(characterStyle, "get(...)");
        if (offsetForHorizontal < spannable.getSpanStart(characterStyle) || offsetForHorizontal > spannable.getSpanEnd(characterStyle)) {
            return null;
        }
        return characterStyleArr[0];
    }

    @JvmStatic
    public static final String LIZJ(String text, int i, List otherPaddingList, Paint paint) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(otherPaddingList, "otherPaddingList");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float fMeasureText = paint.measureText(text);
        while (otherPaddingList.iterator().hasNext()) {
            fMeasureText += ((Number) r1.next()).intValue();
        }
        float f = i;
        if (fMeasureText >= f) {
            float fMeasureText2 = f - paint.measureText("...");
            while (otherPaddingList.iterator().hasNext()) {
                fMeasureText2 -= ((Number) r1.next()).intValue();
            }
            int length = text.length();
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    String strSubstring = text.substring(0, i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (paint.measureText(strSubstring) >= fMeasureText2) {
                        StringBuilder sb = StringBuilderCache.get();
                        String strSubstring2 = text.substring(0, i2 - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb.append(strSubstring2);
                        sb.append("...");
                        return StringBuilderCache.release(sb);
                    }
                    if (i2 == length) {
                        return text;
                    }
                    i2++;
                }
            } else {
                return text;
            }
        } else {
            return text;
        }
    }
}
