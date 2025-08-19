package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.DetailSlideBackHelper;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.044D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C044D extends FrameLayout {
    public WeakReference<View> a;

    private final View getCloneView() {
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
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

    public final void setPreContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<View> weakReference = this.a;
        if (weakReference == null || weakReference.get() != view) {
            WeakReference<View> weakReference2 = this.a;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            this.a = new WeakReference<>(view);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.DetailSlideBackHelper$PreActViewLayout", "com_ss_android_ugc_aweme_base_utils_DetailSlideBackHelper$PreActViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C044D(DetailSlideBackHelper detailSlideBackHelper, Context context) {
        int i;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = getResources();
        if (detailSlideBackHelper.LIZIZ) {
            i = R.color.transparent;
        } else {
            i = R.color.BGPrimary;
        }
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
    }
}
