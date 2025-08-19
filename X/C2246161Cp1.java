package X;

import android.animation.ObjectAnimator;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246161Cp1 {
    public final ViewGroup LIZ;
    public ObjectAnimator LIZIZ;

    public final void LIZ() {
        Intrinsics.checkNotNull(this.LIZ.getContext());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "translationY", 0.0f, (-this.LIZ.getMeasuredHeight()) - UIUtils.getStatusBarHeight(r0));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
    }

    public C2246161Cp1(RoundShadowLayout rootView, InterfaceC2246151Cp0 notificationContent) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(notificationContent, "notificationContent");
        this.LIZ = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u9j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u96);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u9i), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        UrlModel avatar = notificationContent.getAvatar();
        String avatarUrl = notificationContent.getAvatarUrl();
        Integer noticeStaticDrawable = notificationContent.getNoticeStaticDrawable();
        if (avatar == null && avatarUrl == null) {
            if (noticeStaticDrawable != null) {
                C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                c555440Ljf.LIZ.LJ = noticeStaticDrawable.intValue();
                c555440Ljf.LIZ("cause_SocialInnerPushReplyNotificationView1");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            } else {
                C555440Ljf c555440Ljf2 = new C555440Ljf(simpleDraweeView);
                c555440Ljf2.LIZ.LJ = R.drawable.__res_0x7f083364;
                c555440Ljf2.LIZ("cause_SocialInnerPushReplyNotificationView2");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            }
        } else {
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setRoundAsCircle(true);
            simpleDraweeView.getHierarchy().setRoundingParams(roundingParams);
            simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
            if (avatar != null) {
                ImFrescoHelper.LIZ(simpleDraweeView, avatar, "SocialInnerPushReplyNotificationView3");
            } else if (avatarUrl != null) {
                ImFrescoHelper.LIZIZ(simpleDraweeView, avatarUrl, "SocialInnerPushReplyNotificationView4");
            }
        }
        String title = notificationContent.getTitle();
        String secondTitle = notificationContent.getSecondTitle();
        textView.setText(title);
        textView2.setText(secondTitle);
        CharSequence firstDescription = notificationContent.getFirstDescription();
        CharSequence description = notificationContent.getDescription();
        int type = notificationContent.getType();
        Integer messageType = notificationContent.getMessageType();
        if (!TextUtils.isEmpty(firstDescription)) {
            SpannableString spannableString = new SpannableString(firstDescription);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
            Intrinsics.checkNotNull(firstDescription);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, firstDescription.length(), 33);
            textView3.append(spannableString);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append((Object) description);
        textView3.append(StringBuilderCache.release(sb));
        if ((messageType != null && (messageType.intValue() == 7 || messageType.intValue() == 83 || messageType.intValue() == 52)) || type == 9 || type == 6 || type == 12 || type == 7) {
            EmojiViewHelper.checkEmoji(textView3);
        }
    }
}
