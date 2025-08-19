package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BH7, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BH7 extends FrameLayout {
    public PreviewPromotionSyncData a;

    public void LIZIZ() {
        this.a = null;
    }

    public final PreviewPromotionSyncData getPreviewPromotionSyncData() {
        return this.a;
    }

    public void LIZ(PreviewPromotionSyncData previewPromotionSyncData) {
        this.a = previewPromotionSyncData;
    }

    public final void setPreviewPromotionSyncData(PreviewPromotionSyncData previewPromotionSyncData) {
        this.a = previewPromotionSyncData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BH7(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.act18.AbsPreviewActivitiesView", "com_ss_android_ugc_aweme_feed_activities_AbsPreviewActivitiesView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
