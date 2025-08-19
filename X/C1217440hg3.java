package X;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1217440hg3 extends StyleTextView {
    public AbstractC2298051EqW b;

    @Override // com.ss.android.ugc.tools.view.style.StyleTextView, android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        try {
            return super.createAccessibilityNodeInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.men2.cli9", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GFS.LIZIZ, e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.tools.view.style.StyleTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC2298051EqW abstractC2298051EqW;
        try {
            super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.men2.cli9", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_mention_ClickSpanWorkaroundTextView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GFS.LIZIZ, e);
        }
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (abstractC2298051EqW = this.b) != null) {
                        abstractC2298051EqW.LIZ(false);
                        this.b = null;
                    }
                } else {
                    AbstractC2298051EqW abstractC2298051EqW2 = this.b;
                    if (abstractC2298051EqW2 != null && abstractC2298051EqW2 != LJIJJLI(motionEvent, AbstractC2298051EqW.class)) {
                        this.b.LIZ(false);
                        this.b = null;
                    }
                }
            } else {
                AbstractC2298051EqW abstractC2298051EqW3 = this.b;
                if (abstractC2298051EqW3 != null && abstractC2298051EqW3 == LJIJJLI(motionEvent, AbstractC2298051EqW.class)) {
                    this.b.LIZ(false);
                    this.b = null;
                }
            }
            z = false;
        } else {
            AbstractC2298051EqW abstractC2298051EqW4 = (AbstractC2298051EqW) LJIJJLI(motionEvent, AbstractC2298051EqW.class);
            if (abstractC2298051EqW4 != null) {
                abstractC2298051EqW4.LIZ(true);
                this.b = abstractC2298051EqW4;
            } else if (LJIJJLI(motionEvent, ClickableSpan.class) == null) {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra4.w.men2.cli9", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_mention_ClickSpanWorkaroundTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1217440hg3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final <T extends ClickableSpan> T LJIJJLI(MotionEvent motionEvent, Class<T> cls) {
        if (!(getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) getText();
        int x = (((int) motionEvent.getX()) - getTotalPaddingLeft()) + getScrollX();
        int y = (((int) motionEvent.getY()) - getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        Layout layout = getLayout();
        try {
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y), x);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, cls);
            if (clickableSpanArr.length <= 0) {
                return null;
            }
            ClickableSpan clickableSpan = clickableSpanArr[0];
            if (offsetForHorizontal < spanned.getSpanStart(clickableSpan) || offsetForHorizontal > spanned.getSpanEnd(clickableSpan)) {
                return null;
            }
            return (T) clickableSpanArr[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.men2.cli9", "gpre6spa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
