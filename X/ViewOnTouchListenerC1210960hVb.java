package X;

import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class ViewOnTouchListenerC1210960hVb implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        ClickableSpan clickableSpan;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (v instanceof C1210990hVe) {
            TextView textView = (TextView) v;
            if (textView.getText() instanceof Spanned) {
                CharSequence text = textView.getText();
                Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
                Spanned spanned = (Spanned) text;
                int x = (((int) event.getX()) - textView.getTotalPaddingLeft()) + textView.getScrollX();
                int y = (((int) event.getY()) - textView.getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
                Layout layout = textView.getLayout();
                Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y), x);
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    Intrinsics.checkNotNull(clickableSpanArr);
                    if (clickableSpanArr.length != 0) {
                        ClickableSpan clickableSpan2 = clickableSpanArr[0];
                        if (offsetForHorizontal >= spanned.getSpanStart(clickableSpan2) && offsetForHorizontal <= spanned.getSpanEnd(clickableSpan2) && (clickableSpan = clickableSpanArr[0]) != null) {
                            if (!SearchIterationCodeSettings.LIZIZ("fix_normal_text_touch_listener_span_click")) {
                                if (event.getAction() == 1) {
                                    clickableSpan.onClick(v);
                                }
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.lis2.nor20", "gpre6spa", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (event.getAction() == 1) {
                v.performClick();
            }
            return true;
        }
        return false;
    }
}
