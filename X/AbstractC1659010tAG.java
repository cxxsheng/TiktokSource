package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1659010tAG extends HandyViewPager {
    public InterfaceC1661100tDd T1;

    public abstract void setDisableScroll(boolean z);

    public abstract void setScrollInterceptor(ScrollInterceptor scrollInterceptor);

    public final InterfaceC1661100tDd getSwipeOutListener() {
        return this.T1;
    }

    public final void setSwipeOutListener(InterfaceC1661100tDd interfaceC1661100tDd) {
        this.T1 = interfaceC1661100tDd;
    }

    @Override // com.bytedance.android.horizon.view.HandyViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.f.sli.v.BaseStoryHorizontalViewPager", "com_ss_android_ugc_aweme_familiar_feed_slides_view_BaseStoryHorizontalViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1659010tAG(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
