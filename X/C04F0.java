package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04F0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04F0 extends LinearLayout {
    public final SimpleDraweeView a;
    public final C0N59 b;

    public final C0N59 getContentView() {
        return this.b;
    }

    public final SimpleDraweeView getTitleSdView() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.ChannelCardView11Live", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_ChannelCardView11Live_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04F0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.a = simpleDraweeView;
        C0N59 c0n59 = new C0N59(context);
        this.b = c0n59;
        setClipChildren(false);
        ECDensityUtil.INSTANCE.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, ECDensityUtil.LIZJ(94, context, true)));
        setOrientation(1);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        addView(simpleDraweeView, new LinearLayout.LayoutParams(ECDensityUtil.LIZJ(82, context, true), ECDensityUtil.LIZJ(24, context, true)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ECDensityUtil.LIZJ(60, context, true), ECDensityUtil.LIZJ(60, context, true));
        layoutParams.topMargin = ECDensityUtil.LIZJ(2, context, true);
        layoutParams.setMarginStart(ECDensityUtil.LIZJ(15, context, true));
        addView(c0n59, layoutParams);
    }
}
