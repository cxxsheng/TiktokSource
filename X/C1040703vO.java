package X;

import android.content.Context;
import android.graphics.Typeface;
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
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1040703vO extends LinearLayout {
    public C1040703vO(Context context) throws Throwable {
        super(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06dc, this, true);
    }

    public final void setMainTitleBold(boolean z) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2i);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            if (z) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                textView.setTypeface(Typeface.DEFAULT);
            }
        }
    }

    public final void setSubBold(Typeface typeface) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2g);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            textView.setTypeface(typeface);
        }
    }

    public final void setSubContent(String subTitle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2g);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            textView.setText(subTitle);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.api.coi.v.CoinAlienationCommonView", "com_ss_android_ugc_campaign_api_coin_view_CoinAlienationCommonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(CoinPendantConf bubbleConfData) {
        ImageView imageView;
        CoinPendantConfText bubbleSubTitle;
        TextView textView;
        CoinPendantConfText bubbleSubTitle2;
        TextView textView2;
        CoinPendantConfText bubbleTitle;
        Intrinsics.checkNotNullParameter(bubbleConfData, "bubbleConfData");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2i);
        CoinPendantConfText bubbleSubTitle3 = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CoinPendantConfBubble bubble = bubbleConfData.getBubble();
            if (bubble != null) {
                bubbleTitle = bubble.getBubbleTitle();
            } else {
                bubbleTitle = null;
            }
            C1040503vM.LJII(bubbleTitle, textView2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2g);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            CoinPendantConfBubble bubble2 = bubbleConfData.getBubble();
            if (bubble2 != null) {
                bubbleSubTitle2 = bubble2.getBubbleSubTitle();
            } else {
                bubbleSubTitle2 = null;
            }
            C1040503vM.LJII(bubbleSubTitle2, textView);
        }
        C1040503vM.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2f), bubbleConfData);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2h);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
            CoinPendantConfBubble bubble3 = bubbleConfData.getBubble();
            if (bubble3 != null) {
                bubbleSubTitle3 = bubble3.getBubbleSubTitle();
            }
            C1040503vM.LJ(bubbleSubTitle3, imageView);
            CoinPendantConfBubble bubble4 = bubbleConfData.getBubble();
            int i = 0;
            if (bubble4 == null || (bubbleSubTitle = bubble4.getBubbleSubTitle()) == null || !Intrinsics.areEqual(bubbleSubTitle.getHasArrow(), Boolean.TRUE)) {
                i = 8;
            }
            UIUtils.setViewVisibility(imageView, i);
        }
    }

    public final void LIZIZ(CoinPendantConf bubbleConfData, boolean z) {
        int iIntValue;
        int iIntValue2;
        Integer bubbleMarginEnd;
        Integer bubbleMarginStart;
        TextView textView;
        TextView textView2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(bubbleConfData, "bubbleConfData");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2d);
        LinearLayout linearLayout = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LinearLayout) {
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        int i3 = 19;
        if (linearLayout != null) {
            if (z) {
                i2 = 19;
            } else {
                i2 = 21;
            }
            linearLayout.setGravity(i2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2i);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            if (z) {
                i = 19;
            } else {
                i = 21;
            }
            textView2.setGravity(i);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d2g);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
            if (!z) {
                i3 = 21;
            }
            textView.setGravity(i3);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoinPendantConfBubble bubble = bubbleConfData.getBubble();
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
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding((int) fLIZ2, 0, (int) fLIZ, 0);
        }
    }
}
