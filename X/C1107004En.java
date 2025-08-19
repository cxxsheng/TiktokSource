package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C1107004En extends ImageView {
    public final Integer a;
    public int b;
    public int c;

    public final Integer getDrawableRes() {
        return this.a;
    }

    public final int getLength() {
        return this.c;
    }

    public final int getPadding() {
        return this.b;
    }

    public final void setLength(int i) {
        this.c = i;
    }

    public final void setPadding(int i) {
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.par2.provided.v.DefaultAvatarBadgeView", "com_ss_android_ugc_aweme_im_picker_params_provided_view_DefaultAvatarBadgeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1107004En(Context context, Integer num, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = num;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (z) {
            this.b = (int) UExKt.LIZ(2.5f);
            int iLIZIZ = UExKt.LIZIZ(10) + (this.b * 2);
            this.c = iLIZIZ;
            layoutParams.width = iLIZIZ;
            layoutParams.height = iLIZIZ;
        } else {
            this.b = (int) UExKt.LIZ(3.0f);
            int iLIZIZ2 = UExKt.LIZIZ(16) + (this.b * 2);
            this.c = iLIZIZ2;
            layoutParams.width = iLIZIZ2;
            layoutParams.height = iLIZIZ2;
        }
        int i = -this.b;
        layoutParams.rightMargin = i;
        layoutParams.bottomMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        ViewExtensionKt.LIZLLL(this, 8388693);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004));
        gradientDrawable.setShape(1);
        setBackground(gradientDrawable);
        int i2 = this.b;
        setPadding(i2, i2, i2, i2);
        if (num != null) {
            setImageResource(num.intValue());
        }
    }
}
