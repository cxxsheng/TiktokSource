package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hotspot.ui.HotSpotTopNLabelWithOutPadding;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05O4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05O4 extends FrameLayout {
    public HotSpotTopNLabelWithOutPadding a;

    public final HotSpotTopNLabelWithOutPadding getLabel() {
        return this.a;
    }

    public final void setLabel(HotSpotTopNLabelWithOutPadding hotSpotTopNLabelWithOutPadding) {
        Intrinsics.checkNotNullParameter(hotSpotTopNLabelWithOutPadding, "<set-?>");
        this.a = hotSpotTopNLabelWithOutPadding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05O4(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HotSpotTopNLabelWithOutPadding(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ui.HotSpotTopNLabelView", "com_ss_android_ugc_aweme_hotspot_ui_HotSpotTopNLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
