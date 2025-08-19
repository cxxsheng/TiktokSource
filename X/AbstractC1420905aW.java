package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1420905aW extends RecyclerView implements InterfaceC999930c1E {
    public C0O9G a;
    public View.OnClickListener b;

    public final View.OnClickListener getClickListener() {
        return this.b;
    }

    public final C0O9G getListener() {
        return this.a;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.b = onClickListener;
    }

    public final void setListener(C0O9G c0o9g) {
        this.a = c0o9g;
    }

    @Override // X.InterfaceC999930c1E
    public void setOnInterceptListener(C0O9G c0o9g) {
        this.a = c0o9g;
    }

    public boolean LJIJJLI(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return isClickable();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!isClickable()) {
            setClickable(true);
        }
        this.b = onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent e) {
        View.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(e, "e");
        boolean z = false;
        if (e.getAction() == 1 && e.getX() >= 0.0f && e.getX() <= getWidth() && e.getY() >= 0.0f && e.getY() <= getHeight() && (onClickListener = this.b) != null) {
            onClickListener.onClick(this);
        }
        if (super.onTouchEvent(e) && LJIJJLI(e)) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.AbsDopLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_AbsDopLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1420905aW(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
