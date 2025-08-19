package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYH extends LinearLayout {
    public final SimpleDraweeView a;
    public final TextView b;

    public C0DYH() {
        throw null;
    }

    public final TextView getPriceTextView() {
        return this.b;
    }

    public final SimpleDraweeView getProductSDView() {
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.ChannelCardView41$ContentContainer", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_ChannelCardView41$ContentContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DYH(C0DYI c0dyi, Context context) {
        Typeface fontSync;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.a = simpleDraweeView;
        TextView textView = new TextView(context);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e9));
        IECFontService iECFontServiceLIZ = ECHybrid.INSTANCE.LIZ();
        if (iECFontServiceLIZ != null && (fontSync = iECFontServiceLIZ.getFontSync("DouyinNumberABC", 400, false)) != null) {
            textView.setTypeface(fontSync);
        }
        this.b = textView;
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c0dyi.c, c0dyi.d);
        layoutParams.setMarginStart(c0dyi.e);
        addView(simpleDraweeView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        addView(textView, layoutParams2);
    }
}
