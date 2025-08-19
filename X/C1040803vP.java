package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantExtendRemindIcon;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1040803vP extends LinearLayout {
    public C1040803vP(Context context) throws Throwable {
        super(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06e4, this, true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.crowd_incentive.v.CrowdExtendView", "com_ss_android_ugc_campaign_coin_alienation_crowd_incentive_view_CrowdExtendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(CoinPendantConf bubbleConfData) {
        ImageView imageView;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantExtendRemindIcon remindIcon;
        TextView textView;
        TextView textView2;
        TextView textView3;
        CoinPendantConfText bubbleSubTitle2;
        TextView textView4;
        CoinPendantConfText bubbleTitle;
        Intrinsics.checkNotNullParameter(bubbleConfData, "bubbleConfData");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d28);
        CoinPendantConfText bubbleSubTitle3 = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CoinPendantConfBubble bubble = bubbleConfData.getBubble();
            if (bubble != null) {
                bubbleTitle = bubble.getBubbleTitle();
            } else {
                bubbleTitle = null;
            }
            C1040503vM.LJII(bubbleTitle, textView4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d25);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            CoinPendantConfBubble bubble2 = bubbleConfData.getBubble();
            if (bubble2 != null) {
                bubbleSubTitle2 = bubble2.getBubbleSubTitle();
            } else {
                bubbleSubTitle2 = null;
            }
            C1040503vM.LJII(bubbleSubTitle2, textView3);
        }
        C1040503vM.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d24), bubbleConfData);
        CoinPendantConfBubble bubble3 = bubbleConfData.getBubble();
        if (bubble3 != null && (remindIcon = bubble3.getRemindIcon()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d21);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                C1040503vM.LJFF(remindIcon, textView2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d23);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                C1040503vM.LJFF(remindIcon, textView);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d26);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5) != null) {
            CoinPendantConfBubble bubble4 = bubbleConfData.getBubble();
            if (bubble4 != null) {
                bubbleSubTitle3 = bubble4.getBubbleSubTitle();
            }
            C1040503vM.LJ(bubbleSubTitle3, imageView);
            CoinPendantConfBubble bubble5 = bubbleConfData.getBubble();
            int i = 0;
            if (bubble5 == null || (bubbleSubTitle = bubble5.getBubbleSubTitle()) == null || !Intrinsics.areEqual(bubbleSubTitle.getHasArrow(), Boolean.TRUE)) {
                i = 8;
            }
            UIUtils.setViewVisibility(imageView, i);
        }
    }

    public final void LIZIZ(CoinPendantConf bubbleConfData, boolean z) {
        LinearLayout linearLayout;
        int iIntValue;
        int iIntValue2;
        int i;
        Integer bubbleMarginEnd;
        Integer bubbleMarginStart;
        TextView textView;
        TextView textView2;
        int i2;
        LinearLayout linearLayout2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(bubbleConfData, "bubbleConfData");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d22);
        CoinPendantExtendRemindIcon remindIcon = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LinearLayout) {
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            linearLayout = null;
        }
        int i5 = 19;
        if (linearLayout != null) {
            if (z) {
                i4 = 19;
            } else {
                i4 = 21;
            }
            linearLayout.setGravity(i4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d27);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof LinearLayout) && (linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            if (z) {
                i3 = 19;
            } else {
                i3 = 21;
            }
            linearLayout2.setGravity(i3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d28);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
            if (z) {
                i2 = 19;
            } else {
                i2 = 21;
            }
            textView2.setGravity(i2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d25);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
            if (!z) {
                i5 = 21;
            }
            textView.setGravity(i5);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoinPendantConfBubble bubble = bubbleConfData.getBubble();
        int i6 = 0;
        if (bubble != null && (bubbleMarginStart = bubble.getBubbleMarginStart()) != null) {
            iIntValue = bubbleMarginStart.intValue();
        } else {
            iIntValue = 0;
        }
        float fLIZ = C1040503vM.LIZ(context, iIntValue);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CoinPendantConfBubble bubble2 = bubbleConfData.getBubble();
        if (bubble2 != null && (bubbleMarginEnd = bubble2.getBubbleMarginEnd()) != null) {
            iIntValue2 = bubbleMarginEnd.intValue();
        } else {
            iIntValue2 = 0;
        }
        float fLIZ2 = C1040503vM.LIZ(context2, iIntValue2);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding((int) fLIZ, 0, (int) fLIZ2, 0);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding((int) fLIZ2, 0, (int) fLIZ, 0);
        }
        CoinPendantConfBubble bubble3 = bubbleConfData.getBubble();
        if (bubble3 != null) {
            remindIcon = bubble3.getRemindIcon();
        }
        if (remindIcon != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d21);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof TextView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, i);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d23);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof TextView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                if (!z) {
                    i6 = 8;
                }
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, i6);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d21);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof TextView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d23);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 instanceof TextView) || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 == null) {
            return;
        }
        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 8);
    }
}
