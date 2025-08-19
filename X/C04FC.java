package X;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.clonex.CloneXSmartAvatarView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04FC extends CloneXSmartAvatarView implements InterfaceC2184341AUb {
    public float a;

    @Override // X.InterfaceC2184341AUb
    public int getFakeHeight() {
        return (int) (124 * this.a);
    }

    @Override // X.InterfaceC2184341AUb
    public int getFakeLeft() {
        return (int) (18 * this.a);
    }

    @Override // X.InterfaceC2184341AUb
    public int getFakeTop() {
        return (int) (23 * this.a);
    }

    @Override // X.InterfaceC2184341AUb
    public int getFakeWidth() {
        return (int) (124 * this.a);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public int getFakePivotX() {
        return getFakeLeft() + (getFakeWidth() / 2);
    }

    public int getFakePivotY() {
        return getFakeTop() + (getFakeHeight() / 2);
    }

    @Override // X.InterfaceC2184341AUb
    public Point getCenterPoint() {
        return new Point((getFakeWidth() / 2) + getFakeLeft() + getLeft(), getTop() + (getFakeHeight() / 2) + getFakeTop());
    }

    @Override // com.ss.android.ugc.aweme.clonex.CloneXSmartAvatarView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.CloneXPlaceHolderImageView", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXPlaceHolderImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04FC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1.0f;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = getMeasuredWidth() / 160.0f;
    }
}
