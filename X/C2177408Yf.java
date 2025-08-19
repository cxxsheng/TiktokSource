package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.components.DeferredReleaser;
import com.ss.android.ugc.aweme.ab.image.FrescoFeedAttachOpt;
import defpackage.v2;

/* renamed from: X.08Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2177408Yf extends SmartCircleImageView {
    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (FrescoFeedAttachOpt.LIZ()) {
            DeferredReleaser.getInstance().scheduleDeferredRelease(new DeferredReleaser.Releasable() { // from class: X.08Yg
                @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
                public final void release() {
                    C2177408Yf c2177408Yf = this.a;
                    if (!c2177408Yf.isAttachedToWindow()) {
                        c2177408Yf.setController(null);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.lighten.loader.SmartCircleImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AutoRecycleFeedSmartCircleImageView", "com_ss_android_ugc_aweme_feed_ui_AutoRecycleFeedSmartCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2177408Yf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C2177408Yf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
