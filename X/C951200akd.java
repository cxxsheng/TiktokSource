package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HonorWallUi;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.SDKVersionUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0akd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C951200akd extends FrameLayout implements InterfaceC953320ao3<C951210ake> {
    public final ViewGroup a;
    public final TextView b;
    public final FrameLayout c;
    public final HSImageView d;
    public final ImageView e;

    public int getWallBgUiIndex() {
        return 0;
    }

    public final ImageView getArrowIcon() {
        return this.e;
    }

    public final FrameLayout getContainer() {
        return this.c;
    }

    public final HSImageView getImageIcon() {
        return this.d;
    }

    @Override // android.view.View
    public final ViewGroup getRootView() {
        return this.a;
    }

    public final TextView getTitleView() {
        return this.b;
    }

    @Override // X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(C951210ake c951210ake) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfileHonourCardView", "com_bytedance_android_live_profile_ui_component_view_ProfileHonourCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBgUi(HonorWallUi.HonorWallBg honorWallBg) {
        if (honorWallBg != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(1);
            gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(4));
            gradientDrawable.setGradientRadius(UtilityKotlinExtentionsKt.LJIIIZ(80));
            gradientDrawable.setGradientCenter(0.0f, 0.0f);
            if (SDKVersionUtil.INSTANCE.isAboveJELLYBEAN() && !TextUtils.isEmpty(honorWallBg.gradientStart) && !TextUtils.isEmpty(honorWallBg.gradientEnd)) {
                gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(honorWallBg.gradientStart), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(honorWallBg.gradientEnd)});
                this.a.setBackground(gradientDrawable);
            }
            HSImageView hSImageView = this.d;
            IImageModel iImageModel = honorWallBg.icon;
            if (hSImageView != null) {
                TimonTransmit.android_view_View_post(hSImageView, new C0QFL(hSImageView, iImageModel));
            }
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C951210ake c951210ake, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public void LJFF(C951210ake data, ProfileSkin skin) {
        ProfileCustomSkin.HonorWallUI honorWallUI;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null) {
            String str = honorWallUI.titleColor;
            String str2 = honorWallUI.contentColor;
            C953670aoc.LJ(this.b, str);
            C953670aoc.LJ(this.e, str);
            C953670aoc.LJ(this.c, str2);
        }
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C951210ake data, NewProfileUser user) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        HonorWallUi honorWallUi = user.honorWallUi;
        if (honorWallUi != null) {
            Map<Integer, HonorWallUi.HonorWallBg> bgs = honorWallUi.bgs;
            Intrinsics.checkNotNullExpressionValue(bgs, "bgs");
            if (!bgs.isEmpty()) {
                setBgUi(honorWallUi.bgs.get(Integer.valueOf(getWallBgUiIndex())));
            }
        }
        ImageView imageView = this.e;
        if (data.LIZJ) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        this.b.setText(data.LIZIZ);
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C951210ake c951210ake, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C951200akd(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d406b, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
