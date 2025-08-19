package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.042W, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C042W extends FrameLayout implements C06MV {
    public C1631906Kk a;

    @Override // X.C06MV
    public C1631906Kk getContainerData() {
        return this.a;
    }

    @Override // X.C06MV
    public final void release() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @Override // X.C06MV
    public void setContainerData(C1631906Kk c1631906Kk) {
        this.a = c1631906Kk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C042W(Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.dsl1.sl.v.con.NormalContainerView", "com_bytedance_android_livesdk_dslservice_slice_view_container_NormalContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
