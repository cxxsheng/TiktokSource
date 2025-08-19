package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321261Fmr extends FrameLayout {
    public String a;
    public final C2321491FnE b;
    public View c;
    public View.OnAttachStateChangeListener d;
    public C2342441Gfv e;

    public final View.OnAttachStateChangeListener getAttachStateListener() {
        return this.d;
    }

    public final C2321491FnE getLynxView() {
        return this.b;
    }

    public final View getNativeLayout() {
        return this.c;
    }

    public final String getUniqueKey() {
        return this.a;
    }

    public final C2342441Gfv getViewHolder() {
        return this.e;
    }

    public final void setAttachStateListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.d = onAttachStateChangeListener;
    }

    public final void setNativeLayout(View view) {
        this.c = view;
    }

    public final void setViewHolder(C2342441Gfv c2342441Gfv) {
        this.e = c2342441Gfv;
    }

    public final void setUniqueKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.LiveLocalLifeShelfCardLynxView", "com_ss_android_ugc_aweme_live_goodsshelves_view_LiveLocalLifeShelfCardLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2321261Fmr(Context context, String uniqueKey) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = uniqueKey;
        C2321491FnE c2321491FnE = new C2321491FnE(6, context, this.a);
        this.b = c2321491FnE;
        c2321491FnE.setMinimumHeight(C1FZO.LIZJ(120));
        addView(c2321491FnE);
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Fms
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                View.OnAttachStateChangeListener attachStateListener = this.a.getAttachStateListener();
                if (attachStateListener != null) {
                    attachStateListener.onViewAttachedToWindow(p0);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                View.OnAttachStateChangeListener attachStateListener = this.a.getAttachStateListener();
                if (attachStateListener != null) {
                    attachStateListener.onViewDetachedFromWindow(p0);
                }
            }
        });
    }
}
