package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346640Dbf extends FrameLayout {
    public int a;
    public ChannelVO b;
    public final int c;
    public final int d;
    public final SimpleDraweeView e;
    public final AppCompatTextView f;

    public ChannelVO getChannel() {
        return this.b;
    }

    public int getIndex() {
        return this.a;
    }

    public void setChannel(ChannelVO channelVO) {
        this.b = channelVO;
    }

    public void setIndex(int i) {
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.ite3.ChannelItemProduct", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_itemview_ChannelItemProduct_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C346640Dbf(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619d5);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619df);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.e = simpleDraweeView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, true);
        backgroundDrawable.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e5));
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Double dValueOf = Double.valueOf(0.5d);
        eCDensityUtil.getClass();
        backgroundDrawable.setStrokeWidth(ECDensityUtil.LIZJ(dValueOf, context, true));
        backgroundDrawable.setCornerRadius(ECDensityUtil.LIZJ(100, context, true));
        backgroundDrawable.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        backgroundDrawable.invalidate();
        appCompatTextView.setBackground(backgroundDrawable);
        appCompatTextView.setTextSize(0, ECDensityUtil.LIZJ(10, context, true));
        ViewCompat.setPaddingRelative(appCompatTextView, ECDensityUtil.LIZJ(5, context, true), ECDensityUtil.LIZJ(1, context, true), ECDensityUtil.LIZJ(5, context, true), 0);
        this.f = appCompatTextView;
        addView(simpleDraweeView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ECDensityUtil.LIZJ(15, context, true));
        layoutParams.gravity = 81;
        addView(appCompatTextView, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r9, X.C590830Mze r10, com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r11) {
        /*
            r8 = this;
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "mallContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8.setChannel(r11)
            r8.setIndex(r9)
            if (r9 < 0) goto Lbc
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r0 = r8.getChannel()
            r3 = 0
            if (r0 == 0) goto Ld3
            java.lang.String r4 = r0.getItemImageUrl(r9)
        L1d:
            r2 = 0
            if (r4 == 0) goto L2d
            int r0 = r4.length()
            if (r0 == 0) goto L2d
            com.facebook.drawee.view.SimpleDraweeView r1 = r8.e
            java.lang.String r0 = r10.k
            X.C585190MqY.LIZJ(r1, r4, r0)
        L2d:
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
            r4.<init>()
            int r5 = r8.d
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r0 = r8.getChannel()
            if (r0 == 0) goto Ld0
            boolean r0 = r0.showItemPrice(r9)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        L42:
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r0 = r8.getChannel()
            if (r0 == 0) goto L50
            boolean r0 = r0.showItemTag(r9)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L50:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "¥"
            r4.append(r0)
            int r5 = r8.c
        L5f:
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r0 = r8.getChannel()
            if (r0 == 0) goto Ld6
            java.lang.String r1 = r0.getItemPriceOrTag(r9)
            if (r1 == 0) goto Ld6
            int r0 = r1.length()
            if (r0 == 0) goto Ld6
            r4.append(r1)
            android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
            r1.<init>(r5)
            int r0 = r4.length()
            r5 = 17
            r4.setSpan(r1, r2, r0, r5)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto Lac
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 == 0) goto Lbd
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.service.IECFontService r3 = r0.LIZ()
            if (r3 == 0) goto Lac
            java.lang.String r1 = "DouyinNumberABC"
            r0 = 400(0x190, float:5.6E-43)
            android.graphics.Typeface r0 = r3.getFontSync(r1, r0, r2)
        L9e:
            if (r0 == 0) goto Lac
            android.text.style.TypefaceSpan r1 = new android.text.style.TypefaceSpan
            r1.<init>(r0)
            int r0 = r4.length()
            r4.setSpan(r1, r2, r0, r5)
        Lac:
            int r0 = r4.length()
            if (r0 == 0) goto Ld6
            androidx.appcompat.widget.AppCompatTextView r0 = r8.f
            r0.setText(r4)
            androidx.appcompat.widget.AppCompatTextView r0 = r8.f
            r0.setVisibility(r2)
        Lbc:
            return
        Lbd:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r0 == 0) goto Lac
            java.lang.String r0 = "PingFang SC"
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r0, r2)
            r0 = 600(0x258, float:8.41E-43)
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r1, r0, r2)
            goto L9e
        Ld0:
            r7 = r3
            goto L42
        Ld3:
            r4 = r3
            goto L1d
        Ld6:
            androidx.appcompat.widget.AppCompatTextView r1 = r8.f
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C346640Dbf.LIZ(int, X.0Mze, com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO):void");
    }
}
