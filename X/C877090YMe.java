package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.view.ShopInfoLinearLayout;
import com.ss.android.ugc.aweme.discover.model.Color;
import com.ss.android.ugc.aweme.discover.model.ColorConfig;
import com.ss.android.ugc.aweme.discover.model.PicConfig;
import com.ss.android.ugc.aweme.discover.model.PicSize;
import com.ss.android.ugc.aweme.discover.model.PicUrl;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877090YMe implements C0YK6 {
    public final RecommendListener LIZ;
    public final Integer LIZIZ;
    public final Float LIZJ;
    public ProductRecommendInfo LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final LinearLayout LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.C0YK6
    public final View getContainerView() {
        return LJFF();
    }

    public final DmtTextView LIZLLL() {
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final SmartImageView LJ() {
        Object value = this.LJIILJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final View LJFF() {
        Object value = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final DmtTextView LJI() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJII() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final ShopInfoLinearLayout LJIIIIZZ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ShopInfoLinearLayout) value;
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getShopInfo() != null) {
            return true;
        }
        return false;
    }

    public static int LIZJ(String str, int i) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                    return i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.sho79", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("ShopInfoContainerNew", e.toString());
            }
        }
        return i;
    }

    @Override // X.C0YK6
    public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
        String tag;
        String shopName;
        String argbHex;
        Color light;
        String argbHex2;
        Color dark;
        String argbHex3;
        Color light2;
        Color light3;
        String argbHex4;
        Color dark2;
        Color dark3;
        String lightUrl;
        PicUrl picUrl;
        String darkUrl;
        PicUrl picUrl2;
        PicSize picSize;
        ShopInfoLinearLayout shopInfoLinearLayout;
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        this.LIZLLL = recommendInfo;
        LinearLayout linearLayout = this.LJIILIIL;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ShopInfo shopInfo = recommendInfo.getShopInfo();
        if (shopInfo == null || (((tag = shopInfo.getTag()) == null || tag.length() == 0) && ((shopName = shopInfo.getShopName()) == null || shopName.length() == 0))) {
            LJFF().setVisibility(8);
            return;
        }
        String argbHex5 = null;
        LJIIIIZZ().setBackground(null);
        LJIIIIZZ().setPadding(0, 0, 0, 0);
        if (i <= 2 || Intrinsics.areEqual(shopInfo.isBgHidden(), Boolean.TRUE)) {
            LJIIIIZZ().setBackground(null);
        } else {
            ShopInfoLinearLayout shopInfoLinearLayoutLJIIIIZZ = LJIIIIZZ();
            Drawable drawable = ContextCompat.getDrawable(LJFF().getContext(), R.drawable.__res_0x7f085486);
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            gradientDrawable.setColor(LIZJ(shopInfo.getShopNameBackgroundColor(), this.LJI));
            shopInfoLinearLayoutLJIIIIZZ.setBackground(gradientDrawable);
        }
        LJFF().setVisibility(0);
        this.LIZ.LJIIIIZZ(shopInfo);
        View viewLJFF = LJFF();
        if ((viewLJFF instanceof ShopInfoLinearLayout) && (shopInfoLinearLayout = (ShopInfoLinearLayout) viewLJFF) != null) {
            shopInfoLinearLayout.setUiStyle(shopInfo.getUiStyle());
        }
        String tag2 = shopInfo.getTag();
        if (tag2 != null && tag2.length() != 0) {
            LIZLLL().setVisibility(8);
            LJII().setVisibility(0);
            LJII().setText(shopInfo.getTag());
        } else {
            LJII().setVisibility(8);
            LIZLLL().setVisibility(0);
            if (C0Z8X.LIZIZ(LJFF().getContext(), this.LIZIZ)) {
                DmtTextView dmtTextViewLIZLLL = LIZLLL();
                ColorConfig enterShopTextColor = shopInfo.getEnterShopTextColor();
                if (enterShopTextColor != null && (dark = enterShopTextColor.getDark()) != null) {
                    argbHex2 = dark.getArgbHex();
                } else {
                    argbHex2 = null;
                }
                dmtTextViewLIZLLL.setTextColor(LIZJ(argbHex2, this.LJFF));
            } else {
                DmtTextView dmtTextViewLIZLLL2 = LIZLLL();
                ColorConfig enterShopTextColor2 = shopInfo.getEnterShopTextColor();
                if (enterShopTextColor2 != null && (light = enterShopTextColor2.getLight()) != null) {
                    argbHex = light.getArgbHex();
                } else {
                    argbHex = null;
                }
                dmtTextViewLIZLLL2.setTextColor(LIZJ(argbHex, this.LJFF));
            }
        }
        LJI().setText(shopInfo.getShopName());
        DmtTextView dmtTextViewLIZLLL3 = LIZLLL();
        String enterShopText = shopInfo.getEnterShopText();
        if (enterShopText == null) {
            enterShopText = LIZLLL().getContext().getString(R.string.__res_0x7f1178a8);
            Intrinsics.checkNotNullExpressionValue(enterShopText, "getString(...)");
        }
        dmtTextViewLIZLLL3.setText(enterShopText);
        LJI().setTextColor(LIZJ(shopInfo.getShopNameColor(), this.LJ));
        if (shopInfo.getEnterShopLeftIcon() != null) {
            LJ().setVisibility(0);
            PicConfig enterShopLeftIcon = shopInfo.getEnterShopLeftIcon();
            if (enterShopLeftIcon != null && (picSize = enterShopLeftIcon.getPicSize()) != null) {
                ViewGroup.LayoutParams layoutParams = LJ().getLayoutParams();
                Float height = picSize.getHeight();
                if (height != null) {
                    layoutParams.height = (int) UtilsKt.LIZ(height.floatValue());
                }
                Float width = picSize.getWidth();
                if (width != null) {
                    layoutParams.width = (int) UtilsKt.LIZ(width.floatValue());
                }
            }
            if (C0Z8X.LIZIZ(LJFF().getContext(), this.LIZIZ)) {
                SmartImageView smartImageViewLJ = LJ();
                PicConfig enterShopLeftIcon2 = shopInfo.getEnterShopLeftIcon();
                if (enterShopLeftIcon2 != null && (picUrl2 = enterShopLeftIcon2.getPicUrl()) != null) {
                    darkUrl = picUrl2.getDarkUrl();
                } else {
                    darkUrl = null;
                }
                smartImageViewLJ.setImageURI(darkUrl);
            } else {
                SmartImageView smartImageViewLJ2 = LJ();
                PicConfig enterShopLeftIcon3 = shopInfo.getEnterShopLeftIcon();
                if (enterShopLeftIcon3 != null && (picUrl = enterShopLeftIcon3.getPicUrl()) != null) {
                    lightUrl = picUrl.getLightUrl();
                } else {
                    lightUrl = null;
                }
                smartImageViewLJ2.setImageURI(lightUrl);
            }
        } else {
            LJ().setVisibility(8);
        }
        if (C0Z8X.LIZIZ(LJFF().getContext(), this.LIZIZ)) {
            ColorConfig enterShopTextColor3 = shopInfo.getEnterShopTextColor();
            if (enterShopTextColor3 != null && (dark3 = enterShopTextColor3.getDark()) != null) {
                argbHex4 = dark3.getArgbHex();
            } else {
                argbHex4 = null;
            }
            int iLIZJ = LIZJ(argbHex4, this.LJFF);
            LIZLLL().setTextColor(iLIZJ);
            Object value = this.LJIILL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ImageView imageView = (ImageView) value;
            ColorConfig enterShopIconColor = shopInfo.getEnterShopIconColor();
            if (enterShopIconColor != null && (dark2 = enterShopIconColor.getDark()) != null) {
                argbHex5 = dark2.getArgbHex();
            }
            imageView.setColorFilter(LIZJ(argbHex5, iLIZJ));
        } else {
            ColorConfig enterShopTextColor4 = shopInfo.getEnterShopTextColor();
            if (enterShopTextColor4 != null && (light3 = enterShopTextColor4.getLight()) != null) {
                argbHex3 = light3.getArgbHex();
            } else {
                argbHex3 = null;
            }
            int iLIZJ2 = LIZJ(argbHex3, this.LJFF);
            LIZLLL().setTextColor(iLIZJ2);
            Object value2 = this.LJIILL.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ImageView imageView2 = (ImageView) value2;
            ColorConfig enterShopIconColor2 = shopInfo.getEnterShopIconColor();
            if (enterShopIconColor2 != null && (light2 = enterShopIconColor2.getLight()) != null) {
                argbHex5 = light2.getArgbHex();
            }
            imageView2.setColorFilter(LIZJ(argbHex5, iLIZJ2));
        }
        LJI().requestLayout();
        Float f = this.LIZJ;
        if (f != null) {
            float fFloatValue = f.floatValue();
            DmtTextView dmtTextViewLJII = LJII();
            if (dmtTextViewLJII != null) {
                dmtTextViewLJII.setTextSize(this.LJII, fFloatValue);
            }
            DmtTextView dmtTextViewLJI = LJI();
            if (dmtTextViewLJI != null) {
                dmtTextViewLJI.setTextSize(this.LJII, fFloatValue);
            }
            DmtTextView dmtTextViewLIZLLL4 = LIZLLL();
            if (dmtTextViewLIZLLL4 != null) {
                dmtTextViewLIZLLL4.setTextSize(this.LJII, fFloatValue);
            }
        }
    }

    public C877090YMe(ViewGroup container, RecommendListener host, Integer num, Float f) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = num;
        this.LIZJ = f;
        this.LJII = 2;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(container, 278));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 280));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 281));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 279));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 275));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 277));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 276));
        if (num != null) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.LJ = C1184560gp1.LIZIZ(context, R.color.__res_0x7f060198, num.intValue(), false);
            Context context2 = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.LJFF = C1184560gp1.LIZIZ(context2, R.color.TextSecondary, num.intValue(), false);
            Context context3 = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            this.LJI = C1184560gp1.LIZIZ(context3, R.color.__res_0x7f061842, num.intValue(), false);
        } else {
            this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.getContext(), R.color.__res_0x7f060198);
            this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.getContext(), R.color.TextSecondary);
            this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.getContext(), R.color.__res_0x7f061842);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF(), new AbstractViewOnClickListenerC876530YKa() { // from class: X.0YMd
            @Override // X.AbstractViewOnClickListenerC876530YKa
            public final void LIZ() {
                ShopInfo shopInfo;
                ProductRecommendInfo productRecommendInfo = this.b.LIZLLL;
                if (productRecommendInfo != null && (shopInfo = productRecommendInfo.getShopInfo()) != null) {
                    this.b.LIZ.LIZJ(shopInfo);
                }
            }
        });
        this.LJIILIIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF(), R.id.hrt);
    }
}
