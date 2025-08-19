package X;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.DynamicDrawableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1210910hVW extends LinkMovementMethod {
    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0 || action == 1) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Intrinsics.checkNotNull(textView);
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            int lineForVertical = layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            float f = scrollX;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            Intrinsics.checkNotNull(spannable);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            Object key = null;
            if (clickableSpanArr.length > 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intrinsics.checkNotNull(clickableSpanArr);
                for (ClickableSpan clickableSpan : clickableSpanArr) {
                    int spanStart = spannable.getSpanStart(clickableSpan);
                    DynamicDrawableSpan[] dynamicDrawableSpanArr = (DynamicDrawableSpan[]) spannable.getSpans(spanStart, spannable.getSpanEnd(clickableSpan), DynamicDrawableSpan.class);
                    Intrinsics.checkNotNull(dynamicDrawableSpanArr);
                    if (dynamicDrawableSpanArr.length != 0) {
                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                        if (f > primaryHorizontal) {
                            linkedHashMap.put(clickableSpan, Float.valueOf(f - primaryHorizontal));
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    float fFloatValue = Float.MAX_VALUE;
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (((Number) entry.getValue()).floatValue() < fFloatValue) {
                            key = entry.getKey();
                            fFloatValue = ((Number) entry.getValue()).floatValue();
                        }
                    }
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(key);
                    if (!listListOf.isEmpty()) {
                        clickableSpanArr = (ClickableSpan[]) listListOf.toArray(new ClickableSpan[0]);
                    }
                }
            }
            if ((lineForVertical == layout.getLineCount() - 1 && f > layout.getLineRight(lineForVertical)) || clickableSpanArr == null || clickableSpanArr.length == 0) {
                Selection.removeSelection(spannable);
            } else {
                ClickableSpan clickableSpan2 = clickableSpanArr[0];
                if (action != 0) {
                    clickableSpan2.onClick(textView);
                    return true;
                }
                Selection.setSelection(spannable, spannable.getSpanStart(clickableSpan2), spannable.getSpanEnd(clickableSpan2));
                return true;
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
