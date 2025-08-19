package X;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.PrecomputedText;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1210990hVe extends DmtTextView {
    public AbstractC1218450hhg a;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        try {
            return super.createAccessibilityNodeInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.cli9", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return null;
        }
    }

    public C1210990hVe(Context context) {
        super(context);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC1218450hhg abstractC1218450hhg;
        try {
            super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.cli9", "com_ss_android_ugc_aweme_views_ClickSpanWorkaroundTextView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (abstractC1218450hhg = this.a) != null) {
                        abstractC1218450hhg.LIZIZ(this, motionEvent);
                        this.a = null;
                    }
                } else {
                    AbstractC1218450hhg abstractC1218450hhg2 = this.a;
                    if (abstractC1218450hhg2 != null && abstractC1218450hhg2 != LJJ(motionEvent, AbstractC1218450hhg.class)) {
                        this.a.LIZIZ(this, motionEvent);
                        this.a = null;
                    }
                }
            } else {
                AbstractC1218450hhg abstractC1218450hhg3 = this.a;
                if (abstractC1218450hhg3 != null && abstractC1218450hhg3 == LJJ(motionEvent, AbstractC1218450hhg.class)) {
                    this.a.LIZIZ(this, motionEvent);
                    this.a = null;
                }
            }
            z = false;
        } else {
            AbstractC1218450hhg abstractC1218450hhg4 = (AbstractC1218450hhg) LJJ(motionEvent, AbstractC1218450hhg.class);
            if (abstractC1218450hhg4 != null) {
                abstractC1218450hhg4.LIZIZ(this, motionEvent);
                this.a = abstractC1218450hhg4;
            } else if (LJJ(motionEvent, ClickableSpan.class) == null) {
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
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.cli9", "com_ss_android_ugc_aweme_views_ClickSpanWorkaroundTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1210990hVe(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final <T extends ClickableSpan> T LJJ(MotionEvent motionEvent, Class<T> cls) {
        int offsetForHorizontal;
        if (!(getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) getText();
        int x = (((int) motionEvent.getX()) - getTotalPaddingLeft()) + getScrollX();
        int y = (((int) motionEvent.getY()) - getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        try {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            if (layout.getLineWidth(lineForVertical) < f) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 28 && (layout.getText() instanceof PrecomputedText)) {
                offsetForHorizontal = LJIL(x, lineForVertical, layout);
            } else {
                offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            }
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.cli9", "gpre6spa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C1210990hVe(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final int LJIL(int i, int i2, Layout layout) {
        if (Build.VERSION.SDK_INT >= 28 && (layout.getText() instanceof PrecomputedText)) {
            TextPaint paint = getPaint();
            int lineStart = layout.getLineStart(i2);
            int lineStart2 = layout.getLineStart(i2 + 1);
            int i3 = lineStart + 1;
            while (true) {
                if (i3 > lineStart2) {
                    break;
                }
                if (paint.measureText(layout.getText(), lineStart, i3) >= i) {
                    lineStart = i3;
                    break;
                }
                i3++;
            }
            return lineStart - 1;
        }
        return 0;
    }
}
