package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824460WFt extends HorizontalScrollView {
    public final C824450WFs a;

    public final String getSelectedValue() {
        return this.a.getSelectValue();
    }

    public final void setPaddingStartAndEnd(int i) {
        this.a.setPaddingStartAndEnd(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C824460WFt(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C824450WFs(context, null);
        setHorizontalScrollBarEnabled(false);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.fi.cus5.PadChannelFilterScrollItem", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_filter_custom_view_PadChannelFilterScrollItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
