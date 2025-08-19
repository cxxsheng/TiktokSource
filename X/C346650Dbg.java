package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCID;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346650Dbg extends LinearLayout implements C0N54 {
    public int a;
    public ChannelVO b;
    public final SimpleDraweeView c;

    @Override // X.C0N54
    public final View view() {
        return this;
    }

    public ChannelVO getChannel() {
        return this.b;
    }

    @Override // X.C0N54
    public int getIndex() {
        return this.a;
    }

    public void setChannel(ChannelVO channelVO) {
        this.b = channelVO;
    }

    public void setIndex(int i) {
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C346650Dbg(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.c = simpleDraweeView;
        setOrientation(1);
        ECDensityUtil.INSTANCE.getClass();
        addView(simpleDraweeView, new LinearLayout.LayoutParams(ECDensityUtil.LIZJ(46, context, true), ECDensityUtil.LIZJ(46, context, true)));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits31.ChannelItemSubSide", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits31_ChannelItemSubSide_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0N54
    public final void LIZ(int i, C590830Mze mallContext, ChannelVO channel) {
        String itemImageUrl;
        String componentId;
        InterfaceC346660Dbh c346630Dbe;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        setChannel(channel);
        setIndex(i);
        if (getChannel() != null && i >= 0) {
            ChannelVO channel2 = getChannel();
            if (channel2 != null) {
                itemImageUrl = channel2.getItemImageUrl(i);
            } else {
                itemImageUrl = null;
            }
            if (itemImageUrl != null && itemImageUrl.length() != 0) {
                C585190MqY.LIZJ(this.c, itemImageUrl, mallContext.k);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mby);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            ChannelVO channel3 = getChannel();
            if (channel3 != null) {
                componentId = channel3.getComponentId();
            } else {
                componentId = null;
            }
            if (Intrinsics.areEqual(componentId, ChannelCID.BRAND.getValue())) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c346630Dbe = new C346620Dbd(context, null, 0);
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c346630Dbe = new C346630Dbe(context2, null, 0);
            }
            View view = c346630Dbe.view();
            view.setId(R.id.mby);
            SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.shopping.mall.homepage.card.headercard.channel.cardview.legou.pits31.ChannelItemSubSide.bindImageAndTag()");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            Context context3 = getContext();
            eCDensityUtil.getClass();
            layoutParams.topMargin = ECDensityUtil.LIZJ(1, context3, true);
            addView(view, layoutParams);
            c346630Dbe.LJFF(getChannel(), i);
        }
    }
}
