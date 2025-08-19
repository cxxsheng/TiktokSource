package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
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
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N57, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N57 extends FrameLayout implements C0N54 {
    public int a;
    public ChannelVO b;
    public final C2268708ny c;
    public final C2268708ny d;
    public final SimpleDraweeView e;
    public final AppCompatTextView f;
    public AnimatorSet g;
    public AnimatorSet h;
    public AnimatorSet i;

    @Override // X.C0N54
    public final View view() {
        return this;
    }

    public final SimpleDraweeView getAvatarSdView() {
        return this.e;
    }

    public ChannelVO getChannel() {
        return this.b;
    }

    @Override // X.C0N54
    public int getIndex() {
        return this.a;
    }

    public final AppCompatTextView getTagView() {
        return this.f;
    }

    public void setChannel(ChannelVO channelVO) {
        this.b = channelVO;
    }

    public void setIndex(int i) {
        this.a = i;
    }

    public static void LIZIZ(AnimatorSet animatorSet) {
        if (animatorSet == null) {
            return;
        }
        boolean zIsStarted = animatorSet.isStarted();
        boolean zIsPaused = animatorSet.isPaused();
        if (zIsStarted && !zIsPaused) {
            animatorSet.pause();
        }
    }

    public static void LIZJ(AnimatorSet animatorSet) {
        if (animatorSet == null) {
            return;
        }
        boolean zIsStarted = animatorSet.isStarted();
        boolean zIsPaused = animatorSet.isPaused();
        if (zIsStarted) {
            if (zIsPaused) {
                animatorSet.resume();
                return;
            }
            return;
        }
        animatorSet.start();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits31.ChannelItemLive", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits31_ChannelItemLive_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N57(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        int iLIZJ = ECDensityUtil.LIZJ(46, context2, true);
        int iLIZJ2 = ECDensityUtil.LIZJ(42, getContext(), true);
        int iLIZJ3 = ECDensityUtil.LIZJ(36, getContext(), true);
        C2268708ny c2268708ny = new C2268708ny(context);
        c2268708ny.setStrokeWidth(ECDensityUtil.LIZJ(1, getContext(), true));
        c2268708ny.setStartColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ea));
        c2268708ny.setEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619d3));
        this.c = c2268708ny;
        C2268708ny c2268708ny2 = new C2268708ny(context);
        c2268708ny2.setStrokeWidth(ECDensityUtil.LIZJ(2, getContext(), true));
        c2268708ny2.setStartColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ea));
        c2268708ny2.setEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619d3));
        this.d = c2268708ny2;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(context.getResources());
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(true);
        genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
        this.e = simpleDraweeView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, true);
        backgroundDrawable.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e5));
        backgroundDrawable.setStrokeWidth(ECDensityUtil.LIZJ(Double.valueOf(0.5d), context, true));
        backgroundDrawable.setCornerRadius(ECDensityUtil.LIZJ(100, context, true));
        backgroundDrawable.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        backgroundDrawable.invalidate();
        appCompatTextView.setBackground(backgroundDrawable);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0161823"));
        ViewCompat.setPaddingRelative(appCompatTextView, ECDensityUtil.LIZJ(5, getContext(), true), ECDensityUtil.LIZJ(1, getContext(), true), ECDensityUtil.LIZJ(5, getContext(), true), 0);
        appCompatTextView.setSingleLine();
        appCompatTextView.setTextSize(0, ECDensityUtil.LIZJ(9, getContext(), true));
        C0N3M.LIZLLL(appCompatTextView);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.f = appCompatTextView;
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams.gravity = 17;
        frameLayout.addView(c2268708ny, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLIZJ2, iLIZJ2);
        layoutParams2.gravity = 17;
        frameLayout.addView(c2268708ny2, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iLIZJ3, iLIZJ3);
        layoutParams3.gravity = 17;
        frameLayout.addView(simpleDraweeView, layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.gravity = 1;
        addView(frameLayout, layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 81;
        addView(appCompatTextView, layoutParams5);
    }

    @Override // X.C0N54
    public final void LIZ(int i, C590830Mze mallContext, ChannelVO channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        String itemImageUrl = channel.getItemImageUrl(i);
        if (itemImageUrl != null && itemImageUrl.length() != 0) {
            C585190MqY.LIZJ(this.e, itemImageUrl, mallContext.k);
            String itemTag = channel.getItemTag(i);
            if (itemTag != null && itemTag.length() != 0) {
                this.f.setText(itemTag);
                this.f.setVisibility(0);
            } else {
                this.f.setVisibility(8);
            }
        }
    }
}
