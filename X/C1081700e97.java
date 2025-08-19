package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedLppPostscriptAdjustExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081700e97 {
    public static int LIZIZ() {
        LppAdaptLargeFontModeExp.LIZ.getClass();
        int i = 56;
        if (LppAdaptLargeFontModeExp.LIZ()) {
            float fLIZIZ = LppAdaptLargeFontModeExp.LIZIZ();
            if (fLIZIZ == 1.3f) {
                i = 72;
            } else if (fLIZIZ == 1.15f) {
                i = 64;
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LIZLLL() {
        LppAdaptLargeFontModeExp.LIZ.getClass();
        int i = 68;
        if (LppAdaptLargeFontModeExp.LIZ()) {
            float fLIZIZ = LppAdaptLargeFontModeExp.LIZIZ();
            if (fLIZIZ == 1.3f) {
                i = 84;
            } else if (fLIZIZ == 1.15f) {
                i = 76;
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static LongPressPanelIMShareView LIZJ(Context context, LongPressPanelParams longPressPanelParams) {
        boolean zLIZ;
        LongPressPanelParams.Companion.StyleMode styleMode;
        if (longPressPanelParams != null) {
            zLIZ = longPressPanelParams.LIZ();
        } else {
            zLIZ = false;
        }
        if (longPressPanelParams != null) {
            styleMode = longPressPanelParams.H0;
        } else {
            styleMode = null;
        }
        return new LongPressPanelIMShareView(context, styleMode, zLIZ);
    }

    public static void LJFF(LongPressPanelIMShareView view, C1090680eNb c1090680eNb) {
        String str;
        LongPressPanelContext longPressPanelContext;
        SocialIMViewModel socialIMViewModelLJ;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean boolLIZJ = ImSharePanelMoreBtnExp.LIZ().LIZJ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZJ, bool)) {
            view.E1(ImSharePanelMoreBtnExp.LIZ().LIZ());
        } else {
            view.E1("更多朋友");
        }
        Integer numValueOf = null;
        if (c1090680eNb != null && (longPressPanelContext = c1090680eNb.LIZIZ) != null && (socialIMViewModelLJ = longPressPanelContext.LJ()) != null && (mutableLiveData = socialIMViewModelLJ.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), bool) && ImFeedLppPostscriptAdjustExp.LIZ()) {
            str = "#0D161823";
        } else {
            str = "#FFFFFF";
        }
        if (!Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZIZ(), bool)) {
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f08108c);
        }
        IMProxy.get().getShareService().LLFZ(view.getAvatarView(), LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), numValueOf);
    }

    public static void LIZ(AvatarImageView avatarImageView, AvatarImageView avatarImageView2, CircleImageView circleImageView, DuxImageView duxImageView) {
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZLLL() && LppAdaptLargeFontModeExp.LJ() != 1) {
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            longPressPanelUtils.getClass();
            Lazy lazy = LongPressPanelUtils.LJIJJ;
            LongPressPanelUtils.LJIJ(longPressPanelUtils, avatarImageView, Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
            LongPressPanelUtils.LJIJ(longPressPanelUtils, avatarImageView2, Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
            LongPressPanelUtils.LJIJ(longPressPanelUtils, circleImageView, Integer.valueOf(((Number) LongPressPanelUtils.LJJIFFI.getValue()).intValue()), null, null, 12);
            LongPressPanelUtils.LJIJ(longPressPanelUtils, duxImageView, Integer.valueOf(LongPressPanelUtils.LJ()), null, null, 12);
            return;
        }
        LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
        longPressPanelUtils2.getClass();
        Lazy lazy2 = LongPressPanelUtils.LJIJI;
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, avatarImageView, Integer.valueOf(((Number) lazy2.getValue()).intValue()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, avatarImageView2, Integer.valueOf(((Number) lazy2.getValue()).intValue()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, circleImageView, Integer.valueOf(((Number) LongPressPanelUtils.LJIJJLI.getValue()).intValue()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils2, duxImageView, Integer.valueOf(LongPressPanelUtils.LIZLLL()), null, null, 12);
    }

    public static void LJ(AvatarImageView avatarImageView, AvatarImageView avatarImageView2, CircleImageView circleImageView, DuxImageView duxImageView) {
        if (avatarImageView != null) {
            ViewGroup.LayoutParams layoutParams = avatarImageView.getLayoutParams();
            float f = 32;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView, layoutParams);
        }
        if (avatarImageView2 != null) {
            ViewGroup.LayoutParams layoutParams2 = avatarImageView2.getLayoutParams();
            float f2 = 32;
            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView2, layoutParams2);
        }
        if (circleImageView != null) {
            ViewGroup.LayoutParams layoutParams3 = circleImageView.getLayoutParams();
            float f3 = 38;
            layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, layoutParams3);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF3F3F4"));
            gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            gradientDrawable.setShape(1);
            circleImageView.setBackground(gradientDrawable);
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (duxImageView != null) {
            ViewGroup.LayoutParams layoutParams4 = duxImageView.getLayoutParams();
            layoutParams4.width = iRoundToInt;
            layoutParams4.height = iRoundToInt;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams4);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8"));
            gradientDrawable2.setSize(iRoundToInt, iRoundToInt);
            gradientDrawable2.setShape(1);
            duxImageView.setBackground(gradientDrawable2);
        }
    }
}
