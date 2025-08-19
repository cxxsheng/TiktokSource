package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04F2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04F2 extends RelativeLayout {
    public final SimpleDraweeView a;
    public final C346640Dbf b;
    public final C346640Dbf c;

    public final C346640Dbf getLeftProductContent() {
        return this.b;
    }

    public final C346640Dbf getRightProductContent() {
        return this.c;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.ChannelCardView21", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_ChannelCardView21_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04F2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDensityUtil.INSTANCE.getClass();
        int iLIZJ = ECDensityUtil.LIZJ(60, context, true);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.a = simpleDraweeView;
        C346640Dbf c346640Dbf = new C346640Dbf(context);
        this.b = c346640Dbf;
        C346640Dbf c346640Dbf2 = new C346640Dbf(context);
        this.c = c346640Dbf2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new RelativeLayout.LayoutParams(-1, ECDensityUtil.LIZJ(94, context, true)));
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        simpleDraweeView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.shopping.mall.homepage.card.headercard.channel.cardview.ChannelCardView21.<init>()");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ECDensityUtil.LIZJ(171, context, true), ECDensityUtil.LIZJ(24, context, true));
        layoutParams.addRule(20);
        layoutParams.addRule(10);
        addView(simpleDraweeView, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams2.addRule(20);
        layoutParams2.addRule(3, simpleDraweeView.getId());
        layoutParams2.setMarginStart(ECDensityUtil.LIZJ(15, context, true));
        layoutParams2.topMargin = ECDensityUtil.LIZJ(2, context, true);
        addView(c346640Dbf, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams3.addRule(21);
        layoutParams3.addRule(3, simpleDraweeView.getId());
        layoutParams3.setMarginEnd(ECDensityUtil.LIZJ(15, context, true));
        layoutParams3.topMargin = ECDensityUtil.LIZJ(2, context, true);
        addView(c346640Dbf2, layoutParams3);
    }
}
