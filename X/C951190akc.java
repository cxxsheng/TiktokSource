package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ActivityBadges;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.SDKVersionUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0akc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951190akc extends FrameLayout implements InterfaceC953320ao3<C951220akf> {
    public final ViewGroup a;
    public final TextView b;
    public final HSImageView c;
    public final HSImageView d;
    public final ImageView e;

    @Override // X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(C951220akf c951220akf) {
    }

    private final void setBadgeIcon(IImageModel iImageModel) {
        List<String> urls;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null && (!urls.isEmpty())) {
            int iLIZJ = C1621630sBy.LIZJ(iImageModel.getWidth());
            int iLIZJ2 = C1621630sBy.LIZJ(iImageModel.getHeight());
            HSImageView hSImageView = this.c;
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            layoutParams.width = iLIZJ;
            layoutParams.height = iLIZJ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
            ImageLoader.LJFF(this.c, iImageModel);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileHonourActivityBadgeView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileHonourActivityBadgeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C951190akc(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d406a, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C951220akf c951220akf, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC953320ao3
    public final void LJFF(C951220akf data, ProfileSkin skin) {
        ProfileCustomSkin.HonorWallUI honorWallUI;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null) {
            String str = honorWallUI.titleColor;
            C953670aoc.LJ(this.b, str);
            C953670aoc.LJ(this.e, str);
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZIZ(C951220akf c951220akf, NewProfileUser user) {
        C951220akf data = c951220akf;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        ActivityBadges.NewProfileBadge newProfileBadge = data.LIZLLL;
        this.b.setText(newProfileBadge.name);
        ActivityBadges.GradientColor gradientColor = newProfileBadge.bgColor;
        IImageModel iImageModel = newProfileBadge.rightIcon;
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            TimonTransmit.android_view_View_post(hSImageView, new C0QFL(hSImageView, iImageModel));
        }
        if (gradientColor != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(1);
            gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(4));
            gradientDrawable.setGradientRadius(UtilityKotlinExtentionsKt.LJIIIZ(80));
            gradientDrawable.setGradientCenter(0.0f, 0.0f);
            if (SDKVersionUtil.INSTANCE.isAboveJELLYBEAN() && !TextUtils.isEmpty(gradientColor.from) && !TextUtils.isEmpty(gradientColor.to)) {
                gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(gradientColor.from), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(gradientColor.to)});
                this.a.setBackground(gradientDrawable);
            }
        }
        setBadgeIcon(newProfileBadge.image);
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C951220akf c951220akf, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }
}
