package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.GrayFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC859590Xh4 extends GrayFrameLayout {
    public abstract void LIZ(C859370Xgi c859370Xgi, Long l);

    public abstract void LIZIZ();

    public abstract void setGray(boolean z);

    public abstract void setHeadViewAlpha(float f);

    public abstract void setPlaceHolderVisibility(int i);

    @Override // com.ss.android.ugc.aweme.common.widget.GrayFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.v.HotSearchCommentBaseHeaderView", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_view_HotSearchCommentBaseHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC859590Xh4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
