package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.044C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C044C extends FrameLayout {
    public WeakReference<View> a;

    private final View getCloneView() {
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            Intrinsics.checkNotNull(weakReference);
            if (weakReference.get() != null) {
                WeakReference<View> weakReference2 = this.a;
                Intrinsics.checkNotNull(weakReference2);
                return weakReference2.get();
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C044C(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        View cloneView = getCloneView();
        if (cloneView != null) {
            cloneView.draw(canvas);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.SwipeBackHelperV2$MaskViewLayout", "com_ss_android_ugc_aweme_base_utils_SwipeBackHelperV2$MaskViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPreContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            Intrinsics.checkNotNull(weakReference);
            if (weakReference.get() != null) {
                WeakReference<View> weakReference2 = this.a;
                Intrinsics.checkNotNull(weakReference2);
                if (weakReference2.get() == view) {
                    return;
                }
            }
        }
        WeakReference<View> weakReference3 = this.a;
        if (weakReference3 != null) {
            Intrinsics.checkNotNull(weakReference3);
            if (weakReference3.get() != null) {
                WeakReference<View> weakReference4 = this.a;
                Intrinsics.checkNotNull(weakReference4);
                weakReference4.clear();
            }
        }
        this.a = new WeakReference<>(view);
    }
}
