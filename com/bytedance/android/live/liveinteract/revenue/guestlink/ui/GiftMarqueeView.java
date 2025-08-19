package com.bytedance.android.live.liveinteract.revenue.guestlink.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GiftMarqueeView extends FrameLayout {
    public Map<Integer, View> a;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gue4.ui.GiftMarqueeView", "com_bytedance_android_live_liveinteract_revenue_guestlink_ui_GiftMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMarqueeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c3f, this, true);
    }

    public final void LIZIZ(GiftMessage giftMessage, boolean z) {
        String nickName;
        String nickName2;
        ImageModel image;
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        if (z) {
            TextView textView = (TextView) LIZ(R.id._2cd_res_0x7f0ab86a);
            String str = String.format("x%s", Arrays.copyOf(new Object[]{Long.valueOf(giftMessage.getRepeatCount())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            return;
        }
        Gift gift = giftMessage.getGift();
        if (gift != null && (image = gift.getImage()) != null) {
            ImageUtil.LJ((ImageView) LIZ(R.id.j0g), image, 0);
        }
        TextView textView2 = (TextView) LIZ(R.id._2a2_res_0x7f0ab833);
        IBaseUser fromUser = giftMessage.getFromUser();
        String str2 = "";
        if (fromUser == null || (nickName = fromUser.getNickName()) == null) {
            nickName = "";
        }
        textView2.setText(nickName);
        TextView textView3 = (TextView) LIZ(R.id._3ga_res_0x7f0abf56);
        IBaseUser toUser = giftMessage.getToUser();
        if (toUser != null && (nickName2 = toUser.getNickName()) != null) {
            str2 = nickName2;
        }
        textView3.setText(str2);
        TextView textView4 = (TextView) LIZ(R.id._2cd_res_0x7f0ab86a);
        String str3 = String.format("x%s", Arrays.copyOf(new Object[]{Long.valueOf(giftMessage.getRepeatCount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView4.setText(str3);
    }
}
