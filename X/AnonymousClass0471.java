package X;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0471, reason: invalid class name */
/* loaded from: classes12.dex */
public class AnonymousClass0471 extends DmtTextView {
    public final SpannableStringBuilder a;

    public AnonymousClass0471(Context context) {
        super(context);
        this.a = new SpannableStringBuilder();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int lineEnd;
        CharSequence text = getText();
        if (getLineCount() > getMaxLines() && text.length() > (lineEnd = getLayout().getLineEnd(getMaxLines() - 1))) {
            this.a.append(text.subSequence(0, lineEnd - 3)).append((CharSequence) "...");
            setText(this.a);
        }
        super.onDraw(canvas);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.EnableEndEllipsizeTextView", "com_ss_android_ugc_aweme_notification_general_view_EnableEndEllipsizeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AnonymousClass0471(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new SpannableStringBuilder();
    }
}
