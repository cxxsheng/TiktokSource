package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import java.util.Stack;
import java.util.Vector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C291100BMj<T> extends LinearLayout {
    public final Stack<TextView> a;

    public final Stack<TextView> getPool() {
        return this.a;
    }

    public final TextView getServiceView() {
        if (this.a.isEmpty()) {
            return new TextView(getContext());
        }
        TextView textViewPop = this.a.pop();
        Intrinsics.checkNotNullExpressionValue(textViewPop, "pop(...)");
        return textViewPop;
    }

    public void LIZ(List<? extends T> list) {
        for (View view : ViewKt.getChildren(this)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
            Vector vector = this.a;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            vector.add(view);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.HorizontalSplitTextViewGroup", "com_bytedance_android_shopping_feed_widget_HorizontalSplitTextViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C291100BMj(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291100BMj(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Stack<>();
        setShowDividers(2);
        setOrientation(0);
    }
}
